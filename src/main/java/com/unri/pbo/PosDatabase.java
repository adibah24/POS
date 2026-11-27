package com.unri.pbo;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

final class PosDatabase implements AutoCloseable {
    private final Connection connection;

    PosDatabase(String host, int port, String database, String username, char[] password)
            throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        String url = "jdbc:mysql://" + host + ":" + port + "/" + database
                + "?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Jakarta";
        java.util.Properties properties = new java.util.Properties();
        properties.setProperty("user", username);
        properties.setProperty("password", new String(password));
        properties.setProperty("connectTimeout", "5000");
        properties.setProperty("socketTimeout", "10000");
        connection = DriverManager.getConnection(url, properties);
    }

    List<Produk> loadProducts() throws SQLException {
        List<Produk> result = new ArrayList<Produk>();
        try (PreparedStatement statement = connection.prepareStatement(
                "SELECT id_produk, nama_produk, harga_beli, harga_jual, stok FROM produk ORDER BY id_produk");
                ResultSet rows = statement.executeQuery()) {
            while (rows.next()) {
                result.add(new Produk(rows.getString("id_produk"), rows.getString("nama_produk"),
                        rows.getBigDecimal("harga_beli"), rows.getBigDecimal("harga_jual"),
                        rows.getInt("stok")));
            }
        }
        return result;
    }

    List<Pelanggan> loadCustomers() throws SQLException {
        List<Pelanggan> result = new ArrayList<Pelanggan>();
        try (PreparedStatement statement = connection.prepareStatement(
                "SELECT id_pelanggan, nama, alamat, no_telepon, jenis_pelanggan "
                        + "FROM pelanggan ORDER BY id_pelanggan");
                ResultSet rows = statement.executeQuery()) {
            while (rows.next()) {
                result.add(new Pelanggan(rows.getString("id_pelanggan"), rows.getString("nama"),
                        rows.getString("alamat"), rows.getString("no_telepon"),
                        rows.getString("jenis_pelanggan")));
            }
        }
        return result;
    }

    List<Supplier> loadSuppliers() throws SQLException {
        List<Supplier> result = new ArrayList<Supplier>();
        try (PreparedStatement statement = connection.prepareStatement(
                "SELECT id_supplier, nama, alamat, no_telepon, nama_perusahaan "
                        + "FROM supplier ORDER BY id_supplier");
                ResultSet rows = statement.executeQuery()) {
            while (rows.next()) {
                result.add(new Supplier(rows.getString("id_supplier"), rows.getString("nama"),
                        rows.getString("alamat"), rows.getString("no_telepon"),
                        rows.getString("nama_perusahaan")));
            }
        }
        return result;
    }

    int nextNumber(String table, String column, String prefix) throws SQLException {
        String sql = "SELECT " + column + " FROM " + table + " WHERE " + column + " LIKE ?";
        int max = 0;
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, prefix + "%");
            try (ResultSet rows = statement.executeQuery()) {
                while (rows.next()) {
                    String id = rows.getString(1);
                    try {
                        max = Math.max(max, Integer.parseInt(id.substring(prefix.length())));
                    } catch (NumberFormatException exception) {
                        throw new SQLException("Format ID transaksi tidak valid: " + id, exception);
                    }
                }
            }
        }
        return max + 1;
    }

    void saveProduct(Produk product) throws SQLException {
        execute("INSERT INTO produk (id_produk, nama_produk, harga_beli, harga_jual, stok) "
                + "VALUES (?, ?, ?, ?, ?) ON DUPLICATE KEY UPDATE nama_produk=VALUES(nama_produk), "
                + "harga_beli=VALUES(harga_beli), harga_jual=VALUES(harga_jual), stok=VALUES(stok)",
                product.getIdProduk(), product.getNamaProduk(), product.getHargaBeli(),
                product.getHargaJual(), product.getStok());
    }

    void deleteProduct(String id) throws SQLException {
        execute("DELETE FROM produk WHERE id_produk=?", id);
    }

    void saveCustomer(Pelanggan customer) throws SQLException {
        execute("INSERT INTO pelanggan (id_pelanggan, nama, alamat, no_telepon, jenis_pelanggan) "
                + "VALUES (?, ?, ?, ?, ?) ON DUPLICATE KEY UPDATE nama=VALUES(nama), "
                + "alamat=VALUES(alamat), no_telepon=VALUES(no_telepon), "
                + "jenis_pelanggan=VALUES(jenis_pelanggan)", customer.getId(), customer.getNama(),
                customer.getAlamat(), customer.getNoTelepon(), customer.getJenisPelanggan());
    }

    void deleteCustomer(String id) throws SQLException {
        execute("DELETE FROM pelanggan WHERE id_pelanggan=?", id);
    }

    void saveSupplier(Supplier supplier) throws SQLException {
        execute("INSERT INTO supplier (id_supplier, nama, alamat, no_telepon, nama_perusahaan) "
                + "VALUES (?, ?, ?, ?, ?) ON DUPLICATE KEY UPDATE nama=VALUES(nama), "
                + "alamat=VALUES(alamat), no_telepon=VALUES(no_telepon), "
                + "nama_perusahaan=VALUES(nama_perusahaan)", supplier.getId(), supplier.getNama(),
                supplier.getAlamat(), supplier.getNoTelepon(), supplier.getNamaPerusahaan());
    }

    void deleteSupplier(String id) throws SQLException {
        execute("DELETE FROM supplier WHERE id_supplier=?", id);
    }

    void saveSale(Penjualan sale, Pelanggan customer, LocalDate date, String status,
            List<Produk> products, int savedHistoryCount) throws SQLException {
        if (customer == null || date == null) {
            throw new SQLException("Data pelanggan atau tanggal penjualan tidak tersedia.");
        }
        inTransaction(new SqlWork() {
            @Override
            public void run() throws SQLException {
                saveCustomer(customer);
                execute("INSERT INTO penjualan (id_penjualan, tanggal, id_pelanggan, total, status) "
                        + "VALUES (?, ?, ?, ?, ?) ON DUPLICATE KEY UPDATE tanggal=VALUES(tanggal), "
                        + "id_pelanggan=VALUES(id_pelanggan), total=VALUES(total), status=VALUES(status)",
                        sale.getIdPenjualan(), Timestamp.valueOf(date.atStartOfDay()),
                        customer.getId(), sale.hitungTotal(), status);
                execute("DELETE FROM detail_penjualan WHERE id_penjualan=?", sale.getIdPenjualan());
                for (DetailPenjualan detail : sale.getDaftarDetail()) {
                    execute("INSERT INTO detail_penjualan (id_detail, id_penjualan, id_produk, "
                            + "harga_jual, jumlah, subtotal) VALUES (?, ?, ?, ?, ?, ?)",
                            detail.getIdDetailPenjualan(), sale.getIdPenjualan(),
                            detail.getProduk().getIdProduk(), detail.getHargaJual(),
                            detail.getJumlah(), detail.getSubtotal());
                }
                saveStock(products);
                saveHistory(sale.getDaftarRiwayat(), savedHistoryCount);
            }
        });
    }

    void savePurchase(Pembelian purchase, Supplier supplier, LocalDate date, String status,
            List<Produk> products, int savedHistoryCount) throws SQLException {
        if (supplier == null || date == null) {
            throw new SQLException("Data supplier atau tanggal pembelian tidak tersedia.");
        }
        inTransaction(new SqlWork() {
            @Override
            public void run() throws SQLException {
                execute("INSERT INTO supplier (id_supplier, nama, alamat, no_telepon, nama_perusahaan) "
                        + "VALUES (?, ?, ?, ?, ?) ON DUPLICATE KEY UPDATE nama=VALUES(nama), "
                        + "alamat=VALUES(alamat), no_telepon=VALUES(no_telepon), "
                        + "nama_perusahaan=VALUES(nama_perusahaan)", supplier.getId(),
                        supplier.getNama(), supplier.getAlamat(), supplier.getNoTelepon(),
                        supplier.getNamaPerusahaan());
                execute("INSERT INTO pembelian (id_pembelian, tanggal, id_supplier, total, status) "
                        + "VALUES (?, ?, ?, ?, ?) ON DUPLICATE KEY UPDATE tanggal=VALUES(tanggal), "
                        + "id_supplier=VALUES(id_supplier), total=VALUES(total), status=VALUES(status)",
                        purchase.getIdPembelian(), Timestamp.valueOf(date.atStartOfDay()),
                        supplier.getId(), purchase.hitungTotal(), status);
                execute("DELETE FROM detail_pembelian WHERE id_pembelian=?",
                        purchase.getIdPembelian());
                for (DetailPembelian detail : purchase.getDaftarDetail()) {
                    execute("INSERT INTO detail_pembelian (id_detail, id_pembelian, id_produk, "
                            + "harga_beli, jumlah, subtotal) VALUES (?, ?, ?, ?, ?, ?)",
                            detail.getIdDetailPembelian(), purchase.getIdPembelian(),
                            detail.getProduk().getIdProduk(), detail.getHargaBeli(),
                            detail.getJumlah(), detail.getSubtotal());
                }
                saveStock(products);
                saveHistory(purchase.getDaftarRiwayat(), savedHistoryCount);
            }
        });
    }

    List<Object[]> loadSalesRows() throws SQLException {
        return query("SELECT s.id_penjualan, s.tanggal, c.nama, s.total, s.status "
                + "FROM penjualan s JOIN pelanggan c ON c.id_pelanggan=s.id_pelanggan "
                + "ORDER BY s.tanggal DESC, s.id_penjualan DESC");
    }

    int[] loadDashboardCounts() throws SQLException {
        int[] counts = new int[5];
        counts[0] = count("produk");
        counts[1] = totalStock();
        counts[2] = count("pelanggan");
        counts[3] = countCompleted("penjualan");
        counts[4] = countCompleted("pembelian");
        return counts;
    }

    List<Object[]> loadSaleDetails(String saleId) throws SQLException {
        return query("SELECT d.id_produk, p.nama_produk, d.harga_jual, d.jumlah, d.subtotal "
                + "FROM detail_penjualan d JOIN produk p ON p.id_produk=d.id_produk "
                + "WHERE d.id_penjualan=? ORDER BY d.id_detail", saleId);
    }

    List<Object[]> loadHistory(String type, String transactionId) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT id_riwayat, jenis_transaksi, id_transaksi, "
                + "aktivitas, detail_aktivitas, jumlah_lama, jumlah_baru, pengguna, alasan "
                + "FROM riwayat_transaksi WHERE 1=1");
        List<Object> parameters = new ArrayList<Object>();
        if (type != null && !"Semua".equals(type)) {
            sql.append(" AND jenis_transaksi=?");
            parameters.add(type);
        }
        if (transactionId != null && !transactionId.trim().isEmpty()) {
            sql.append(" AND id_transaksi LIKE ?");
            parameters.add("%" + transactionId.trim() + "%");
        }
        sql.append(" ORDER BY waktu DESC, id_riwayat DESC");
        return query(sql.toString(), parameters.toArray());
    }

    private void saveStock(List<Produk> products) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(
                "UPDATE produk SET stok=? WHERE id_produk=?")) {
            for (Produk product : products) {
                statement.setInt(1, product.getStok());
                statement.setString(2, product.getIdProduk());
                statement.addBatch();
            }
            statement.executeBatch();
        }
    }

    private void saveHistory(List<RiwayatTransaksi> history, int fromIndex) throws SQLException {
        String sql = "INSERT INTO riwayat_transaksi (waktu, jenis_transaksi, id_transaksi, "
                + "aktivitas, detail_aktivitas, jumlah_lama, jumlah_baru, total_lama, total_baru, "
                + "pengguna, alasan) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            for (int i = fromIndex; i < history.size(); i++) {
                RiwayatTransaksi item = history.get(i);
                statement.setTimestamp(1, Timestamp.valueOf(item.getWaktu()));
                statement.setString(2, item.getJenisTransaksi());
                statement.setString(3, item.getIdTransaksi());
                statement.setString(4, item.getAktivitas());
                statement.setString(5, item.getDetailAktivitas());
                setNullableInt(statement, 6, item.getJumlahLama());
                setNullableInt(statement, 7, item.getJumlahBaru());
                statement.setBigDecimal(8, item.getTotalLama());
                statement.setBigDecimal(9, item.getTotalBaru());
                statement.setString(10, item.getPengguna());
                statement.setString(11, item.getAlasan());
                statement.addBatch();
            }
            if (history.size() > fromIndex) {
                statement.executeBatch();
            }
        }
    }

    private void setNullableInt(PreparedStatement statement, int index, Integer value)
            throws SQLException {
        if (value == null) {
            statement.setNull(index, java.sql.Types.INTEGER);
        } else {
            statement.setInt(index, value);
        }
    }

    private List<Object[]> query(String sql, Object... parameters) throws SQLException {
        List<Object[]> rows = new ArrayList<Object[]>();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            bind(statement, parameters);
            try (ResultSet result = statement.executeQuery()) {
                int columns = result.getMetaData().getColumnCount();
                while (result.next()) {
                    Object[] row = new Object[columns];
                    for (int i = 0; i < columns; i++) {
                        row[i] = result.getObject(i + 1);
                    }
                    rows.add(row);
                }
            }
        }
        return rows;
    }

    private void execute(String sql, Object... parameters) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            bind(statement, parameters);
            statement.executeUpdate();
        }
    }

    private int count(String table) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(
                "SELECT COUNT(*) FROM " + table);
                ResultSet result = statement.executeQuery()) {
            result.next();
            return result.getInt(1);
        }
    }

    private int totalStock() throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(
                "SELECT COALESCE(SUM(stok), 0) FROM produk");
                ResultSet result = statement.executeQuery()) {
            result.next();
            return result.getInt(1);
        }
    }

    private int countCompleted(String table) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(
                "SELECT COUNT(*) FROM " + table + " WHERE status='Selesai'");
                ResultSet result = statement.executeQuery()) {
            result.next();
            return result.getInt(1);
        }
    }

    private void bind(PreparedStatement statement, Object[] parameters) throws SQLException {
        for (int i = 0; i < parameters.length; i++) {
            statement.setObject(i + 1, parameters[i]);
        }
    }

    private void inTransaction(SqlWork work) throws SQLException {
        boolean previousAutoCommit = connection.getAutoCommit();
        connection.setAutoCommit(false);
        try {
            work.run();
            connection.commit();
        } catch (SQLException exception) {
            try {
                connection.rollback();
            } catch (SQLException rollbackException) {
                exception.addSuppressed(rollbackException);
            }
            throw exception;
        } finally {
            connection.setAutoCommit(previousAutoCommit);
        }
    }

    @Override
    public void close() throws SQLException {
        connection.close();
    }

    private interface SqlWork {
        void run() throws SQLException;
    }
}
