package com.unri.pbo;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Rectangle;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.print.PrinterException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Locale;
import java.util.Arrays;
import java.time.format.DateTimeFormatter;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.RowFilter;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicGraphicsUtils;
import java.util.regex.Pattern;

public class POS extends JFrame {
    private static final Color GREEN = new Color(24, 83, 67);
    private static final Color GREEN_LIGHT = new Color(42, 112, 90);
    private static final Color BUTTON_NEUTRAL = new Color(82, 91, 104);
    private static final Color BUTTON_DANGER = new Color(185, 48, 43);
    private static final Color PAGE_GRAY = new Color(214, 217, 223);
    private static final Color CREAM = new Color(250, 245, 234);
    private static final Color YELLOW = new Color(255, 194, 25);
    private static final Color MUTED = new Color(104, 112, 110);
    private static final String ADMIN = "Admin01";

    private final List<Produk> produkList = new ArrayList<Produk>();
    private final List<Pelanggan> pelangganList = new ArrayList<Pelanggan>();
    private final List<Supplier> supplierList = new ArrayList<Supplier>();
    private final List<Penjualan> semuaPenjualan = new ArrayList<Penjualan>();
    private final List<Penjualan> transaksiSelesai = new ArrayList<Penjualan>();
    private final List<Pembelian> semuaPembelian = new ArrayList<Pembelian>();
    private final List<Pembelian> pembelianSelesai = new ArrayList<Pembelian>();
    private final NumberFormat rupiah = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));
    private final Map<String, JButton> navigationButtons = new LinkedHashMap<String, JButton>();

    private JPanel pageContainer;
    private CardLayout pageLayout;
    private JTextField idPelangganField;
    private JTextField namaPelangganField;
    private JTextField teleponField;
    private JTextField alamatField;
    private JComboBox<String> jenisPelangganCombo;
    private JComboBox<Produk> produkCombo;
    private JLabel hargaLabel;
    private JLabel stokLabel;
    private JSpinner jumlahSpinner;
    private JTextField catatanField;
    private JLabel nomorPesananLabel;
    private JLabel totalLabel;
    private JButton tambahButton;
    private JButton ubahButton;
    private JButton hapusButton;
    private JButton simpanButton;
    private JTable pesananTable;
    private DefaultTableModel tableModel;

    private Penjualan transaksiAktif;
    private Penjualan transaksiTerakhir;
    private Pembelian pembelianAktif;
    private boolean transaksiFinal;
    private int nomorPesanan = 1;
    private int nomorPembelian = 1;

    private DefaultTableModel produkModel;
    private DefaultTableModel pelangganModel;
    private DefaultTableModel supplierModel;
    private DefaultTableModel pembelianModel;
    private DefaultTableModel riwayatModel;
    private DefaultTableModel detailPenjualanModel;
    private DefaultTableModel daftarPenjualanModel;
    private JTable produkTable;
    private JTable pelangganTable;
    private JTable supplierTable;
    private JTable pembelianTable;
    private JTable riwayatTable;
    private JTable daftarPenjualanTable;
    private JTable detailPenjualanTable;
    private JTextField produkIdForm;
    private JTextField produkNamaForm;
    private JTextField produkHargaBeliForm;
    private JTextField produkHargaJualForm;
    private JTextField produkStokForm;
    private JTextField produkCariField;
    private JTextField pelangganIdForm;
    private JTextField pelangganNamaForm;
    private JTextField pelangganTeleponForm;
    private JTextField pelangganAlamatForm;
    private JComboBox<String> pelangganJenisForm;
    private JTextField pelangganCariField;
    private JTextField supplierIdForm;
    private JTextField supplierNamaForm;
    private JTextField supplierTeleponForm;
    private JTextField supplierAlamatForm;
    private JTextField supplierPerusahaanForm;
    private JTextField supplierCariField;
    private JComboBox<String> riwayatJenisCombo;
    private JTextField riwayatIdField;
    private JComboBox<String> penjualanStatusCombo;
    private JTextField penjualanCariField;
    private Penjualan penjualanTerpilih;
    private final Map<String, Pelanggan> dataPelangganPenjualan =
            new LinkedHashMap<String, Pelanggan>();
    private final Map<String, LocalDate> tanggalPenjualan =
            new LinkedHashMap<String, LocalDate>();
    private final Map<String, Integer> riwayatPenjualanTersimpan =
            new LinkedHashMap<String, Integer>();
    private final Map<String, Integer> riwayatPembelianTersimpan =
            new LinkedHashMap<String, Integer>();
    private final Map<String, Supplier> supplierPembelian =
            new LinkedHashMap<String, Supplier>();
    private final Map<String, LocalDate> tanggalPembelian =
            new LinkedHashMap<String, LocalDate>();
    private final List<Penjualan> penjualanDibatalkan = new ArrayList<Penjualan>();
    private JComboBox<Supplier> pembelianSupplierCombo;
    private JComboBox<Produk> pembelianProdukCombo;
    private JSpinner pembelianJumlahSpinner;
    private JTextField pembelianCatatanField;
    private JLabel pembelianTotalLabel;
    private JLabel dashboardProdukLabel;
    private JLabel dashboardStokLabel;
    private JLabel dashboardPelangganLabel;
    private JLabel dashboardTransaksiLabel;
    private JButton pembelianTambahButton;
    private JButton pembelianUbahButton;
    private JButton pembelianHapusButton;
    private JButton pembelianSimpanButton;
    private final PosDatabase database;

    public POS(PosDatabase database) throws SQLException {
        super("KhasKita - Point of Sale");
        this.database = database;
        produkList.addAll(database.loadProducts());
        pelangganList.addAll(database.loadCustomers());
        supplierList.addAll(database.loadSuppliers());
        nomorPesanan = database.nextNumber("penjualan", "id_penjualan", "PJ");
        nomorPembelian = database.nextNumber("pembelian", "id_pembelian", "PB");
        rupiah.setMaximumFractionDigits(0);
        rupiah.setMinimumFractionDigits(0);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1080, 720));
        setSize(1440, 880);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        pageLayout = new CardLayout();
        pageContainer = new JPanel(pageLayout);
        pageContainer.add(createDashboardPage(), "Dashboard");
        pageContainer.add(createProductsPage(), "Produk");
        pageContainer.add(createCustomersPage(), "Pelanggan");
        pageContainer.add(createSuppliersPage(), "Supplier");
        pageContainer.add(createPurchasesPage(), "Pembelian");
        pageContainer.add(createMainPanel(), "Penjualan");
        pageContainer.add(createSalesListPage(), "Daftar Penjualan");
        pageContainer.add(createHistoryPage(), "Riwayat Transaksi");
        add(createSidebar(), BorderLayout.WEST);
        add(pageContainer, BorderLayout.CENTER);
        showPage("Dashboard");
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setBackground(GREEN);
        sidebar.setPreferredSize(new Dimension(250, 0));

        JPanel brand = new JPanel();
        brand.setLayout(new javax.swing.BoxLayout(brand, javax.swing.BoxLayout.Y_AXIS));
        brand.setBackground(GREEN);
        brand.setBorder(BorderFactory.createEmptyBorder(24, 20, 24, 16));
        JLabel name = new JLabel("KhasKita");
        name.setForeground(Color.WHITE);
        name.setFont(new Font("SansSerif", Font.BOLD, 24));
        JLabel subtitle = new JLabel("Pusat Oleh Oleh Khas Riau");
        subtitle.setForeground(new Color(201, 220, 211));
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 11));
        subtitle.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
        brand.add(name);
        brand.add(subtitle);
        sidebar.add(brand, BorderLayout.NORTH);

        JPanel menu = new JPanel();
        menu.setLayout(new javax.swing.BoxLayout(menu, javax.swing.BoxLayout.Y_AXIS));
        menu.setBackground(GREEN);
        menu.setBorder(BorderFactory.createEmptyBorder(0, 16, 0, 16));
        addMenuItem(menu, "Dashboard");
        addMenuItem(menu, "Produk");
        addMenuItem(menu, "Pelanggan");
        addMenuItem(menu, "Supplier");
        addMenuItem(menu, "Pembelian");
        addMenuItem(menu, "Penjualan");
        addMenuItem(menu, "Riwayat Transaksi");
        sidebar.add(menu, BorderLayout.CENTER);

        JPanel user = new JPanel();
        user.setLayout(new javax.swing.BoxLayout(user, javax.swing.BoxLayout.Y_AXIS));
        user.setBackground(GREEN);
        user.setBorder(BorderFactory.createEmptyBorder(18, 20, 22, 16));
        JLabel admin = new JLabel(ADMIN);
        admin.setForeground(Color.WHITE);
        admin.setFont(new Font("SansSerif", Font.BOLD, 13));
        JLabel role = new JLabel("Administrator");
        role.setForeground(new Color(201, 220, 211));
        role.setFont(new Font("SansSerif", Font.PLAIN, 11));
        role.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
        user.add(admin);
        user.add(role);
        sidebar.add(user, BorderLayout.SOUTH);
        return sidebar;
    }

    private void addMenuItem(JPanel menu, final String text) {
        JButton button = new JButton(text);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        button.setPreferredSize(new Dimension(180, 48));
        button.setFont(new Font("SansSerif", Font.PLAIN, 14));
        applyButtonColors(button, GREEN_LIGHT, Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(0, 18, 0, 10));
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                showPage(text);
            }
        });
        navigationButtons.put(text, button);
        menu.add(button);
        menu.add(javax.swing.Box.createVerticalStrut(28));
    }

    private JPanel createDashboardPage() {
        JPanel page = createModulePage("Dashboard", "Ringkasan operasional KhasKita");
        JPanel cards = new JPanel(new java.awt.GridLayout(2, 2, 16, 16));
        cards.setOpaque(false);
        dashboardProdukLabel = new JLabel();
        dashboardStokLabel = new JLabel();
        dashboardPelangganLabel = new JLabel();
        dashboardTransaksiLabel = new JLabel();
        cards.add(createSummaryCard("Jenis Produk", dashboardProdukLabel));
        cards.add(createSummaryCard("Total Stok", dashboardStokLabel));
        cards.add(createSummaryCard("Pelanggan", dashboardPelangganLabel));
        cards.add(createSummaryCard("Transaksi Selesai", dashboardTransaksiLabel));

        JPanel content = new JPanel(new BorderLayout(0, 20));
        content.setOpaque(false);
        content.add(cards, BorderLayout.NORTH);
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        actions.setOpaque(false);
        actions.add(pageShortcut("Kelola Produk", "Produk"));
        actions.add(pageShortcut("Buat Pembelian", "Pembelian"));
        actions.add(pageShortcut("Buat Penjualan", "Penjualan"));
        actions.add(pageShortcut("Lihat Riwayat", "Riwayat Transaksi"));
        content.add(actions, BorderLayout.CENTER);
        page.add(content, BorderLayout.CENTER);
        perbaruiDashboard();
        return page;
    }

    private JPanel createSummaryCard(String caption, JLabel value) {
        JPanel card = new JPanel(new BorderLayout(0, 10));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 225, 225)),
                BorderFactory.createEmptyBorder(22, 24, 22, 24)));
        JLabel label = new JLabel(caption);
        label.setForeground(MUTED);
        label.setFont(new Font("SansSerif", Font.PLAIN, 15));
        value.setForeground(GREEN);
        value.setFont(new Font("SansSerif", Font.BOLD, 30));
        card.add(label, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);
        return card;
    }

    private JButton pageShortcut(String text, final String destination) {
        JButton button = createButton(text, YELLOW, GREEN);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                showPage(destination);
            }
        });
        return button;
    }

    private JPanel createProductsPage() {
        JPanel page = createModulePage("Data Produk Oleh-Oleh", "");
        produkModel = createTableModel("No", "ID Produk", "Nama Produk", "Harga Beli",
                "Harga Jual", "Stok");
        produkTable = createStyledTable(produkModel);
        produkIdForm = new JTextField();
        produkNamaForm = new JTextField();
        produkHargaBeliForm = new JTextField();
        produkHargaJualForm = new JTextField();
        produkStokForm = new JTextField();
        JPanel fields = new JPanel(new GridBagLayout());
        fields.setBackground(Color.WHITE);
        fields.setBorder(BorderFactory.createEmptyBorder(8, 12, 12, 12));
        addFormField(fields, "ID Produk", produkIdForm, 0, 0, 1, 1);
        addFormField(fields, "Nama Produk", produkNamaForm, 1, 0, 2, 1);
        addFormField(fields, "Harga Beli", produkHargaBeliForm, 3, 0, 1, 1);
        addFormField(fields, "Harga Jual", produkHargaJualForm, 4, 0, 1, 1);
        addFormField(fields, "Stok", produkStokForm, 5, 0, 1, 1);
        JPanel formActions = createActionBar();
        addActionButton(formActions, "Simpan", GREEN_LIGHT, Color.WHITE, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                simpanProdukDariForm();
            }
        });
        addActionButton(formActions, "Ubah", BUTTON_NEUTRAL, Color.WHITE,
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent event) {
                        ubahProdukDariForm();
                    }
                });
        addActionButton(formActions, "Hapus", BUTTON_DANGER, Color.WHITE,
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent event) {
                        hapusProdukDariForm();
                    }
                });
        addActionButton(formActions, "Bersihkan", YELLOW, GREEN, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                bersihkanFormProduk();
            }
        });
        JPanel content = createManagementContent(createEntityFormCard("Form Produk", fields,
                formActions), "Cari Nama Produk", produkTable, new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent event) {
                        filterTable(produkTable, produkCariField);
                    }
                });
        page.add(content, BorderLayout.CENTER);
        perbaruiProdukTable();
        return page;
    }

    private JPanel createCustomersPage() {
        JPanel page = createModulePage("Data Pelanggan", "");
        pelangganModel = createTableModel("No", "ID Pelanggan", "Nama", "Alamat",
                "No Telepon", "Jenis");
        pelangganTable = createStyledTable(pelangganModel);
        pelangganIdForm = new JTextField();
        pelangganNamaForm = new JTextField();
        pelangganTeleponForm = new JTextField();
        pelangganAlamatForm = new JTextField();
        pelangganJenisForm = new JComboBox<String>(new String[] {"Umum", "Member"});
        JPanel fields = new JPanel(new GridBagLayout());
        fields.setBackground(Color.WHITE);
        fields.setBorder(BorderFactory.createEmptyBorder(8, 12, 12, 12));
        addFormField(fields, "ID Pelanggan", pelangganIdForm, 0, 0, 1, 1);
        addFormField(fields, "Nama", pelangganNamaForm, 1, 0, 2, 1);
        addFormField(fields, "No Telepon", pelangganTeleponForm, 3, 0, 1, 1);
        addFormField(fields, "Alamat", pelangganAlamatForm, 0, 1, 3, 1);
        addFormField(fields, "Jenis Pelanggan", pelangganJenisForm, 3, 1, 1, 1);
        JPanel formActions = createActionBar();
        addActionButton(formActions, "Simpan", GREEN_LIGHT, Color.WHITE, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                simpanPelangganDariForm();
            }
        });
        addActionButton(formActions, "Ubah", BUTTON_NEUTRAL, Color.WHITE,
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent event) {
                        ubahPelangganDariForm();
                    }
                });
        addActionButton(formActions, "Hapus", BUTTON_DANGER, Color.WHITE,
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent event) {
                        hapusPelangganDariForm();
                    }
                });
        addActionButton(formActions, "Bersihkan", YELLOW, GREEN, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                bersihkanFormPelanggan();
            }
        });
        JPanel content = createManagementContent(createEntityFormCard("Form Pelanggan", fields,
                formActions), "Cari Nama Pelanggan", pelangganTable, new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent event) {
                        filterTable(pelangganTable, pelangganCariField);
                    }
                });
        page.add(content, BorderLayout.CENTER);
        perbaruiPelangganTable();
        return page;
    }

    private JPanel createSuppliersPage() {
        JPanel page = createModulePage("Data Supplier", "");
        supplierModel = createTableModel("No", "ID Supplier", "Nama", "Alamat",
                "No Telepon", "Perusahaan");
        supplierTable = createStyledTable(supplierModel);
        supplierIdForm = new JTextField();
        supplierNamaForm = new JTextField();
        supplierTeleponForm = new JTextField();
        supplierAlamatForm = new JTextField();
        supplierPerusahaanForm = new JTextField();
        JPanel fields = new JPanel(new GridBagLayout());
        fields.setBackground(Color.WHITE);
        fields.setBorder(BorderFactory.createEmptyBorder(8, 12, 12, 12));
        addFormField(fields, "ID Supplier", supplierIdForm, 0, 0, 1, 1);
        addFormField(fields, "Nama", supplierNamaForm, 1, 0, 2, 1);
        addFormField(fields, "No Telepon", supplierTeleponForm, 3, 0, 1, 1);
        addFormField(fields, "Alamat", supplierAlamatForm, 0, 1, 3, 1);
        addFormField(fields, "Nama Perusahaan", supplierPerusahaanForm, 3, 1, 1, 1);
        JPanel formActions = createActionBar();
        addActionButton(formActions, "Simpan", GREEN_LIGHT, Color.WHITE, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                simpanSupplierDariForm();
            }
        });
        addActionButton(formActions, "Ubah", BUTTON_NEUTRAL, Color.WHITE,
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent event) {
                        ubahSupplierDariForm();
                    }
                });
        addActionButton(formActions, "Hapus", BUTTON_DANGER, Color.WHITE,
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent event) {
                        hapusSupplierDariForm();
                    }
                });
        addActionButton(formActions, "Bersihkan", YELLOW, GREEN, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                bersihkanFormSupplier();
            }
        });
        JPanel content = createManagementContent(createEntityFormCard("Form Supplier", fields,
                formActions), "Cari Nama Supplier", supplierTable, new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent event) {
                        filterTable(supplierTable, supplierCariField);
                    }
                });
        page.add(content, BorderLayout.CENTER);
        perbaruiSupplierTable();
        return page;
    }

    private JPanel createEntityFormCard(String title, JPanel fields, JPanel actions) {
        JPanel contents = new JPanel(new BorderLayout(0, 8));
        contents.setBackground(Color.WHITE);
        contents.add(fields, BorderLayout.CENTER);
        contents.add(actions, BorderLayout.SOUTH);
        return createCard(title, contents);
    }

    private JPanel createManagementContent(JPanel form, String searchLabel, JTable table,
            ActionListener searchAction) {
        JPanel content = new JPanel(new BorderLayout(0, 20));
        content.setOpaque(false);
        content.add(form, BorderLayout.NORTH);
        JPanel results = new JPanel(new BorderLayout(0, 18));
        results.setOpaque(false);
        JTextField searchField = new JTextField();
        JPanel search = createSearchPanel(searchLabel, searchField, searchAction);
        if (table == produkTable) {
            produkCariField = searchField;
        } else if (table == pelangganTable) {
            pelangganCariField = searchField;
        } else if (table == supplierTable) {
            supplierCariField = searchField;
        }
        results.add(search, BorderLayout.NORTH);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(166, 171, 179)));
        scroll.getViewport().setBackground(Color.WHITE);
        results.add(scroll, BorderLayout.CENTER);
        content.add(results, BorderLayout.CENTER);
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                isiFormDariBaris(table);
            }
        });
        return content;
    }

    private JPanel createSearchPanel(String labelText, JTextField field, ActionListener action) {
        JPanel panel = new JPanel(new BorderLayout(12, 0));
        panel.setOpaque(false);
        JPanel input = new JPanel(new BorderLayout(0, 3));
        input.setBackground(Color.WHITE);
        input.setBorder(BorderFactory.createEmptyBorder(0, 8, 4, 8));
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        input.add(label, BorderLayout.NORTH);
        field.setPreferredSize(new Dimension(200, 36));
        input.add(field, BorderLayout.CENTER);
        panel.add(input, BorderLayout.CENTER);
        JButton searchButton = createButton("Cari", YELLOW, GREEN);
        searchButton.addActionListener(action);
        panel.add(searchButton, BorderLayout.EAST);
        return panel;
    }

    private void filterTable(JTable table, JTextField field) {
        TableRowSorter<?> sorter = (TableRowSorter<?>) table.getRowSorter();
        if (sorter == null) {
            TableRowSorter<DefaultTableModel> newSorter =
                    new TableRowSorter<DefaultTableModel>((DefaultTableModel) table.getModel());
            table.setRowSorter(newSorter);
            sorter = newSorter;
        }
        String query = field.getText().trim();
        if (query.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(query)));
        }
    }

    private void isiFormDariBaris(JTable table) {
        int selected = table.getSelectedRow();
        if (selected < 0) {
            return;
        }
        int row = table.convertRowIndexToModel(selected);
        if (table == produkTable) {
            Produk produk = produkList.get(row);
            produkIdForm.setText(produk.getIdProduk());
            produkNamaForm.setText(produk.getNamaProduk());
            produkHargaBeliForm.setText(produk.getHargaBeli().toPlainString());
            produkHargaJualForm.setText(produk.getHargaJual().toPlainString());
            produkStokForm.setText(String.valueOf(produk.getStok()));
        } else if (table == pelangganTable) {
            Pelanggan pelanggan = pelangganList.get(row);
            pelangganIdForm.setText(pelanggan.getId());
            pelangganNamaForm.setText(pelanggan.getNama());
            pelangganTeleponForm.setText(pelanggan.getNoTelepon());
            pelangganAlamatForm.setText(pelanggan.getAlamat());
            pelangganJenisForm.setSelectedItem(pelanggan.getJenisPelanggan());
        } else if (table == supplierTable) {
            Supplier supplier = supplierList.get(row);
            supplierIdForm.setText(supplier.getId());
            supplierNamaForm.setText(supplier.getNama());
            supplierTeleponForm.setText(supplier.getNoTelepon());
            supplierAlamatForm.setText(supplier.getAlamat());
            supplierPerusahaanForm.setText(supplier.getNamaPerusahaan());
        }
    }

    private Produk produkDariForm() {
        String id = produkIdForm.getText().trim();
        for (Produk produk : produkList) {
            if (produk.getIdProduk().equals(id)) {
                return produk;
            }
        }
        return null;
    }

    private void simpanProdukDariForm() {
        if (transaksiAktif != null || pembelianAktif != null) {
            tampilkanError("Selesaikan atau batalkan draft transaksi sebelum mengubah data produk.");
            return;
        }
        try {
            String id = produkIdForm.getText().trim();
            String nama = produkNamaForm.getText().trim();
            if (id.isEmpty() || nama.isEmpty()) {
                throw new IllegalArgumentException("ID dan nama produk wajib diisi.");
            }
            if (produkDariForm() != null) {
                throw new IllegalArgumentException("ID produk sudah digunakan.");
            }
            BigDecimal hargaBeli = new BigDecimal(produkHargaBeliForm.getText().trim());
            BigDecimal hargaJual = new BigDecimal(produkHargaJualForm.getText().trim());
            int stok = Integer.parseInt(produkStokForm.getText().trim());
            if (stok < 0) {
                throw new IllegalArgumentException("Stok tidak boleh negatif.");
            }
            produkList.add(new Produk(id, nama, hargaBeli, hargaJual, stok));
            perbaruiSemuaDataProduk();
            bersihkanFormProduk();
        } catch (NumberFormatException exception) {
            tampilkanError("Harga harus berupa angka dan stok harus berupa bilangan bulat.");
        } catch (IllegalArgumentException exception) {
            tampilkanError(exception.getMessage());
        }
    }

    private void ubahProdukDariForm() {
        if (transaksiAktif != null || pembelianAktif != null) {
            tampilkanError("Selesaikan atau batalkan draft transaksi sebelum mengubah data produk.");
            return;
        }
        Produk produk = produkDariForm();
        if (produk == null) {
            tampilkanError("Pilih produk pada tabel terlebih dahulu.");
            return;
        }
        try {
            String nama = produkNamaForm.getText().trim();
            if (nama.isEmpty()) {
                throw new IllegalArgumentException("Nama produk wajib diisi.");
            }
            BigDecimal hargaBeli = new BigDecimal(produkHargaBeliForm.getText().trim());
            BigDecimal hargaJual = new BigDecimal(produkHargaJualForm.getText().trim());
            int stok = Integer.parseInt(produkStokForm.getText().trim());
            if (stok < 0) {
                throw new IllegalArgumentException("Stok tidak boleh negatif.");
            }
            produk.setNamaProduk(nama);
            produk.setHargaBeli(hargaBeli);
            produk.setHargaJual(hargaJual);
            int perubahanStok = stok - produk.getStok();
            if (perubahanStok > 0) {
                produk.tambahStok(perubahanStok);
            } else if (perubahanStok < 0) {
                produk.kurangiStok(-perubahanStok);
            }
            perbaruiSemuaDataProduk();
            bersihkanFormProduk();
        } catch (NumberFormatException exception) {
            tampilkanError("Harga harus berupa angka dan stok harus berupa bilangan bulat.");
        } catch (IllegalArgumentException exception) {
            tampilkanError(exception.getMessage());
        }
    }

    private void hapusProdukDariForm() {
        Produk produk = produkDariForm();
        if (produk == null) {
            tampilkanError("Pilih produk pada tabel terlebih dahulu.");
            return;
        }
        if (produkDipakaiDalamTransaksi(produk)) {
            tampilkanError("Produk sudah digunakan dalam transaksi dan tidak dapat dihapus.");
            return;
        }
        int result = JOptionPane.showConfirmDialog(this, "Hapus produk "
                + produk.getNamaProduk() + "?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (result == JOptionPane.YES_OPTION) {
            produkList.remove(produk);
            perbaruiSemuaDataProduk();
            bersihkanFormProduk();
        }
    }

    private void bersihkanFormProduk() {
        produkIdForm.setText("");
        produkNamaForm.setText("");
        produkHargaBeliForm.setText("");
        produkHargaJualForm.setText("");
        produkStokForm.setText("");
    }

    private Pelanggan pelangganDariForm() {
        return cariPelanggan(pelangganIdForm.getText().trim());
    }

    private void simpanPelangganDariForm() {
        String id = pelangganIdForm.getText().trim();
        String nama = pelangganNamaForm.getText().trim();
        if (id.isEmpty() || nama.isEmpty()) {
            tampilkanError("ID dan nama pelanggan wajib diisi.");
            return;
        }
        if (pelangganDariForm() != null) {
            tampilkanError("ID pelanggan sudah digunakan.");
            return;
        }
        Pelanggan created = new Pelanggan(id, nama, pelangganAlamatForm.getText().trim(),
                pelangganTeleponForm.getText().trim(),
                String.valueOf(pelangganJenisForm.getSelectedItem()));
        try {
            database.saveCustomer(created);
            pelangganList.add(created);
            perbaruiPelangganTable();
            perbaruiDashboard();
            bersihkanFormPelanggan();
        } catch (SQLException exception) {
            tampilkanKesalahanDatabase(exception);
        }
    }

    private void ubahPelangganDariForm() {
        Pelanggan pelanggan = pelangganDariForm();
        if (pelanggan == null) {
            tampilkanError("Pilih pelanggan pada tabel terlebih dahulu.");
            return;
        }
        if (pelangganNamaForm.getText().trim().isEmpty()) {
            tampilkanError("Nama pelanggan wajib diisi.");
            return;
        }
        Pelanggan updated = new Pelanggan(pelanggan.getId(), pelangganNamaForm.getText().trim(),
                pelangganAlamatForm.getText().trim(), pelangganTeleponForm.getText().trim(),
                String.valueOf(pelangganJenisForm.getSelectedItem()));
        try {
            database.saveCustomer(updated);
            pelanggan.setNama(updated.getNama());
            pelanggan.setNoTelepon(updated.getNoTelepon());
            pelanggan.setAlamat(updated.getAlamat());
            pelanggan.setJenisPelanggan(updated.getJenisPelanggan());
            perbaruiPelangganTable();
            perbaruiDashboard();
            bersihkanFormPelanggan();
        } catch (SQLException exception) {
            tampilkanKesalahanDatabase(exception);
        }
    }

    private void hapusPelangganDariForm() {
        Pelanggan pelanggan = pelangganDariForm();
        if (pelanggan == null) {
            tampilkanError("Pilih pelanggan pada tabel terlebih dahulu.");
            return;
        }
        int result = JOptionPane.showConfirmDialog(this, "Hapus pelanggan "
                + pelanggan.getNama() + " dari daftar?", "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION);
        if (result == JOptionPane.YES_OPTION) {
            try {
                database.deleteCustomer(pelanggan.getId());
                pelangganList.remove(pelanggan);
                perbaruiPelangganTable();
                perbaruiDashboard();
                bersihkanFormPelanggan();
            } catch (SQLException exception) {
                tampilkanKesalahanDatabase(exception);
            }
        }
    }

    private void bersihkanFormPelanggan() {
        pelangganIdForm.setText("");
        pelangganNamaForm.setText("");
        pelangganTeleponForm.setText("");
        pelangganAlamatForm.setText("");
        pelangganJenisForm.setSelectedIndex(0);
    }

    private Supplier supplierDariForm() {
        return cariSupplier(supplierIdForm.getText().trim());
    }

    private void simpanSupplierDariForm() {
        String id = supplierIdForm.getText().trim();
        String nama = supplierNamaForm.getText().trim();
        String perusahaan = supplierPerusahaanForm.getText().trim();
        if (id.isEmpty() || nama.isEmpty() || perusahaan.isEmpty()) {
            tampilkanError("ID, nama kontak, dan perusahaan wajib diisi.");
            return;
        }
        if (supplierDariForm() != null) {
            tampilkanError("ID supplier sudah digunakan.");
            return;
        }
        supplierList.add(new Supplier(id, nama, supplierAlamatForm.getText().trim(),
                supplierTeleponForm.getText().trim(), perusahaan));
        perbaruiSupplierTable();
        bersihkanFormSupplier();
    }

    private void ubahSupplierDariForm() {
        Supplier supplier = supplierDariForm();
        if (supplier == null) {
            tampilkanError("Pilih supplier pada tabel terlebih dahulu.");
            return;
        }
        if (supplierNamaForm.getText().trim().isEmpty()
                || supplierPerusahaanForm.getText().trim().isEmpty()) {
            tampilkanError("Nama kontak dan perusahaan wajib diisi.");
            return;
        }
        supplier.setNama(supplierNamaForm.getText().trim());
        supplier.setNamaPerusahaan(supplierPerusahaanForm.getText().trim());
        supplier.setNoTelepon(supplierTeleponForm.getText().trim());
        supplier.setAlamat(supplierAlamatForm.getText().trim());
        perbaruiSupplierTable();
        bersihkanFormSupplier();
    }

    private void hapusSupplierDariForm() {
        Supplier supplier = supplierDariForm();
        if (supplier == null) {
            tampilkanError("Pilih supplier pada tabel terlebih dahulu.");
            return;
        }
        if (pembelianAktif != null) {
            tampilkanError("Selesaikan atau batalkan draft pembelian sebelum menghapus supplier.");
            return;
        }
        int result = JOptionPane.showConfirmDialog(this, "Hapus supplier "
                + supplier.getNamaPerusahaan() + " dari daftar?", "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION);
        if (result == JOptionPane.YES_OPTION) {
            supplierList.remove(supplier);
            perbaruiSupplierTable();
            bersihkanFormSupplier();
        }
    }

    private void bersihkanFormSupplier() {
        supplierIdForm.setText("");
        supplierNamaForm.setText("");
        supplierTeleponForm.setText("");
        supplierAlamatForm.setText("");
        supplierPerusahaanForm.setText("");
    }

    private JPanel createPurchasesPage() {
        JPanel page = createModulePage("Transaksi Pembelian",
                "Catat barang masuk dari supplier dan perbarui stok.");
        JPanel inputs = new JPanel(new GridBagLayout());
        inputs.setBackground(Color.WHITE);
        inputs.setBorder(BorderFactory.createEmptyBorder(8, 12, 12, 12));
        pembelianSupplierCombo = new JComboBox<Supplier>();
        pembelianProdukCombo = new JComboBox<Produk>();
        pembelianJumlahSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 9999, 1));
        pembelianCatatanField = new JTextField();
        pembelianSupplierCombo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean selected, boolean focus) {
                super.getListCellRendererComponent(list, value, index, selected, focus);
                if (value instanceof Supplier) {
                    Supplier supplier = (Supplier) value;
                    setText(supplier.getNamaPerusahaan() + " - " + supplier.getNama());
                }
                return this;
            }
        });
        pasangRendererProduk(pembelianProdukCombo);
        for (Produk produk : produkList) {
            pembelianProdukCombo.addItem(produk);
        }
        for (Supplier supplier : supplierList) {
            pembelianSupplierCombo.addItem(supplier);
        }
        addFormField(inputs, "Supplier", pembelianSupplierCombo, 0, 0, 2, 1);
        addFormField(inputs, "Produk", pembelianProdukCombo, 2, 0, 2, 1);
        addFormField(inputs, "Jumlah", pembelianJumlahSpinner, 0, 1, 1, 1);
        addFormField(inputs, "Catatan", pembelianCatatanField, 1, 1, 2, 1);

        JPanel inputCard = createCard("Data Pembelian", inputs);
        JPanel itemButtons = createActionBar();
        pembelianTambahButton = createButton("+ Tambah Produk", YELLOW, GREEN);
        pembelianUbahButton = createButton("Ubah Jumlah", BUTTON_NEUTRAL, Color.WHITE);
        pembelianHapusButton = createButton("Hapus Detail", BUTTON_DANGER, Color.WHITE);
        pembelianTambahButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                tambahDetailPembelian();
            }
        });
        pembelianUbahButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                ubahJumlahPembelian();
            }
        });
        pembelianHapusButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                hapusDetailPembelian();
            }
        });
        itemButtons.add(pembelianTambahButton);
        itemButtons.add(pembelianUbahButton);
        itemButtons.add(pembelianHapusButton);

        pembelianModel = createTableModel("No", "ID Detail", "Produk",
                "Harga Beli", "Jumlah", "Subtotal");
        pembelianTable = createStyledTable(pembelianModel);
        JPanel detailCard = new JPanel(new BorderLayout(0, 12));
        detailCard.setBackground(Color.WHITE);
        detailCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(222, 222, 222)),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        detailCard.add(itemButtons, BorderLayout.NORTH);
        detailCard.add(new JScrollPane(pembelianTable), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        pembelianTotalLabel = new JLabel(formatRupiah(BigDecimal.ZERO));
        pembelianTotalLabel.setForeground(GREEN);
        pembelianTotalLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        JPanel total = new JPanel();
        total.setOpaque(false);
        total.setLayout(new javax.swing.BoxLayout(total, javax.swing.BoxLayout.Y_AXIS));
        JLabel caption = new JLabel("Total Pembelian");
        caption.setFont(new Font("SansSerif", Font.BOLD, 12));
        total.add(caption);
        total.add(pembelianTotalLabel);
        bottom.add(total, BorderLayout.WEST);

        JPanel finalButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        finalButtons.setOpaque(false);
        JButton cancel = createButton("Batalkan Draft", BUTTON_NEUTRAL, Color.WHITE);
        pembelianSimpanButton = createButton("Simpan Pembelian", GREEN_LIGHT, Color.WHITE);
        cancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                batalkanDraftPembelian();
            }
        });
        pembelianSimpanButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                simpanPembelian();
            }
        });
        finalButtons.add(cancel);
        finalButtons.add(pembelianSimpanButton);
        bottom.add(finalButtons, BorderLayout.EAST);
        JPanel detailPanel = new JPanel(new BorderLayout(0, 10));
        detailPanel.setOpaque(false);
        detailPanel.add(detailCard, BorderLayout.CENTER);
        detailPanel.add(bottom, BorderLayout.SOUTH);

        JPanel content = new JPanel(new BorderLayout(0, 14));
        content.setOpaque(false);
        content.add(inputCard, BorderLayout.NORTH);
        content.add(detailPanel, BorderLayout.CENTER);
        page.add(content, BorderLayout.CENTER);
        perbaruiPembelianTable();
        return page;
    }

    private JPanel createHistoryPage() {
        JPanel page = createModulePage("Riwayat Transaksi", "");
        riwayatModel = createTableModel("No", "Jenis", "ID Transaksi", "Aksi",
                "Produk", "Lama", "Baru", "Admin", "Alasan");
        riwayatTable = createStyledTable(riwayatModel);
        JPanel filters = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 0));
        filters.setOpaque(false);
        riwayatJenisCombo = new JComboBox<String>(
                new String[] {"Semua", "Penjualan", "Pembelian"});
        riwayatJenisCombo.setPreferredSize(new Dimension(220, 38));
        riwayatIdField = new JTextField();
        riwayatIdField.setPreferredSize(new Dimension(400, 38));
        filters.add(riwayatJenisCombo);
        JPanel idFilter = new JPanel(new BorderLayout(0, 3));
        idFilter.setBackground(Color.WHITE);
        idFilter.add(new JLabel("ID Transaksi"), BorderLayout.NORTH);
        idFilter.add(riwayatIdField, BorderLayout.CENTER);
        filters.add(idFilter);
        addActionButton(filters, "Tampilkan", YELLOW, GREEN, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                perbaruiRiwayatTable();
            }
        });
        JPanel content = new JPanel(new BorderLayout(0, 18));
        content.setOpaque(false);
        content.add(filters, BorderLayout.NORTH);
        JScrollPane scroll = new JScrollPane(riwayatTable);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(166, 171, 179)));
        content.add(scroll, BorderLayout.CENTER);
        page.add(content, BorderLayout.CENTER);
        perbaruiRiwayatTable();
        return page;
    }

    private JPanel createSalesListPage() {
        JPanel page = createModulePage("Daftar Penjualan", "");
        penjualanStatusCombo = new JComboBox<String>(
                new String[] {"Semua", "Selesai", "Draft", "Dibatalkan"});
        penjualanStatusCombo.setPreferredSize(new Dimension(220, 38));
        penjualanCariField = new JTextField();
        penjualanCariField.setPreferredSize(new Dimension(400, 38));
        JPanel filters = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 0));
        filters.setOpaque(false);
        filters.add(penjualanStatusCombo);
        JPanel search = new JPanel(new BorderLayout(0, 3));
        search.setBackground(Color.WHITE);
        search.add(new JLabel("Cari ID / Nama Pelanggan"), BorderLayout.NORTH);
        search.add(penjualanCariField, BorderLayout.CENTER);
        filters.add(search);
        addActionButton(filters, "Cari", YELLOW, GREEN, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                perbaruiDaftarPenjualan();
            }
        });

        daftarPenjualanModel = createTableModel("No", "ID Penjualan", "Tanggal",
                "Pelanggan", "Total (Rp)", "Status");
        daftarPenjualanTable = createStyledTable(daftarPenjualanModel);
        detailPenjualanModel = createTableModel("ID Produk", "Produk", "Harga (Rp)",
                "Jumlah", "Subtotal (Rp)");
        detailPenjualanTable = createStyledTable(detailPenjualanModel);
        daftarPenjualanTable.getSelectionModel().addListSelectionListener(
                new javax.swing.event.ListSelectionListener() {
                    @Override
                    public void valueChanged(javax.swing.event.ListSelectionEvent event) {
                        if (!event.getValueIsAdjusting()) {
                            tampilkanDetailPenjualanTerpilih();
                        }
                    }
                });

        JPanel listing = new JPanel(new BorderLayout(0, 12));
        listing.setOpaque(false);
        listing.add(filters, BorderLayout.NORTH);
        JScrollPane salesScroll = new JScrollPane(daftarPenjualanTable);
        salesScroll.setBorder(BorderFactory.createLineBorder(new Color(166, 171, 179)));
        salesScroll.setPreferredSize(new Dimension(0, 250));
        listing.add(salesScroll, BorderLayout.CENTER);
        JPanel detailContents = new JPanel(new BorderLayout());
        detailContents.setBackground(Color.WHITE);
        JScrollPane detailScroll = new JScrollPane(detailPenjualanTable);
        detailScroll.setBorder(BorderFactory.createLineBorder(new Color(166, 171, 179)));
        detailContents.setBorder(BorderFactory.createEmptyBorder(8, 10, 10, 10));
        detailContents.add(detailScroll, BorderLayout.CENTER);
        JPanel detailCard = createCard("Detail Penjualan", detailContents);

        JPanel actions = createActionBar();
        addActionButton(actions, "Pesanan Baru", GREEN_LIGHT, Color.WHITE, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                showPage("Penjualan");
            }
        });
        addActionButton(actions, "Cetak Nota", YELLOW, GREEN, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                cetakNotaTerpilih();
            }
        });
        addActionButton(actions, "Batalkan Transaksi", BUTTON_DANGER,
                Color.WHITE, new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent event) {
                        batalkanPenjualanTerpilih();
                    }
                });
        JPanel content = new JPanel(new BorderLayout(0, 18));
        content.setOpaque(false);
        content.add(listing, BorderLayout.NORTH);
        content.add(detailCard, BorderLayout.CENTER);
        content.add(actions, BorderLayout.SOUTH);
        page.add(content, BorderLayout.CENTER);
        perbaruiDaftarPenjualan();
        return page;
    }

    private JPanel createModulePage(String title, String subtitle) {
        JPanel page = new JPanel(new BorderLayout(0, 18));
        page.setBackground(PAGE_GRAY);
        page.setBorder(BorderFactory.createEmptyBorder(50, 44, 30, 40));
        JPanel header = new JPanel();
        header.setLayout(new javax.swing.BoxLayout(header, javax.swing.BoxLayout.Y_AXIS));
        header.setOpaque(false);
        JLabel heading = new JLabel(title);
        heading.setForeground(GREEN);
        heading.setFont(new Font("SansSerif", Font.BOLD, 25));
        header.add(heading);
        page.add(header, BorderLayout.NORTH);
        return page;
    }

    private JPanel createActionBar() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        bar.setOpaque(false);
        return bar;
    }

    private void addActionButton(JPanel panel, String text, Color background,
            Color foreground, ActionListener action) {
        JButton button = createButton(text, background, foreground);
        button.addActionListener(action);
        panel.add(button);
    }

    private DefaultTableModel createTableModel(String... columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private JTable createStyledTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setRowHeight(30);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setFillsViewportHeight(true);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        table.getTableHeader().setBackground(new Color(239, 241, 245));
        return table;
    }

    private void showPage(String page) {
        pageLayout.show(pageContainer, page);
        for (Map.Entry<String, JButton> entry : navigationButtons.entrySet()) {
            boolean selected = entry.getKey().equals(page)
                    || ("Daftar Penjualan".equals(page) && "Penjualan".equals(entry.getKey()));
            entry.getValue().setBackground(selected ? YELLOW : GREEN_LIGHT);
            entry.getValue().setForeground(selected ? GREEN : Color.WHITE);
            entry.getValue().setBorder(selected
                    ? BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(new Color(238, 170, 0), 2),
                            BorderFactory.createEmptyBorder(0, 16, 0, 8))
                    : BorderFactory.createEmptyBorder(0, 18, 0, 10));
        }
        if ("Dashboard".equals(page)) {
            perbaruiDashboard();
        } else if ("Produk".equals(page)) {
            perbaruiProdukTable();
        } else if ("Pelanggan".equals(page)) {
            perbaruiPelangganTable();
        } else if ("Supplier".equals(page)) {
            perbaruiSupplierTable();
        } else if ("Pembelian".equals(page)) {
            perbaruiPembelianTable();
        } else if ("Riwayat Transaksi".equals(page)) {
            perbaruiRiwayatTable();
        } else if ("Daftar Penjualan".equals(page)) {
            perbaruiDaftarPenjualan();
        }
    }

    private void perbaruiDashboard() {
        if (dashboardProdukLabel == null) {
            return;
        }
        try {
            int[] counts = database.loadDashboardCounts();
            dashboardProdukLabel.setText(String.valueOf(counts[0]));
            dashboardStokLabel.setText(String.valueOf(counts[1]));
            dashboardPelangganLabel.setText(String.valueOf(counts[2]));
            dashboardTransaksiLabel.setText(String.valueOf(counts[3] + counts[4]));
        } catch (SQLException exception) {
            tampilkanKesalahanDatabase(exception);
        }
    }

    private void perbaruiProdukTable() {
        if (produkModel == null) {
            return;
        }
        produkModel.setRowCount(0);
        int nomor = 1;
        for (Produk produk : produkList) {
            produkModel.addRow(new Object[] {nomor++, produk.getIdProduk(), produk.getNamaProduk(),
                formatRupiah(produk.getHargaBeli()), formatRupiah(produk.getHargaJual()),
                produk.getStok()});
        }
    }

    private void perbaruiPelangganTable() {
        if (pelangganModel == null) {
            return;
        }
        pelangganModel.setRowCount(0);
        int nomor = 1;
        for (Pelanggan pelanggan : pelangganList) {
            pelangganModel.addRow(new Object[] {nomor++, pelanggan.getId(), pelanggan.getNama(),
                pelanggan.getAlamat(), pelanggan.getNoTelepon(), pelanggan.getJenisPelanggan()});
        }
    }

    private void perbaruiSupplierTable() {
        if (supplierModel == null) {
            return;
        }
        supplierModel.setRowCount(0);
        int nomor = 1;
        for (Supplier supplier : supplierList) {
            supplierModel.addRow(new Object[] {nomor++, supplier.getId(), supplier.getNama(),
                supplier.getAlamat(), supplier.getNoTelepon(), supplier.getNamaPerusahaan()});
        }
        refreshSupplierCombo();
    }

    private void perbaruiRiwayatTable() {
        if (riwayatModel == null) {
            return;
        }
        riwayatModel.setRowCount(0);
        String jenisFilter = riwayatJenisCombo == null
                ? "Semua" : String.valueOf(riwayatJenisCombo.getSelectedItem());
        String idFilter = riwayatIdField == null ? "" : riwayatIdField.getText().trim();
        try {
            int nomor = 1;
            for (Object[] row : database.loadHistory(jenisFilter, idFilter)) {
                riwayatModel.addRow(new Object[] {nomor++, row[1], row[2], row[3], row[4],
                    row[5] == null ? "-" : row[5], row[6] == null ? "-" : row[6],
                    row[7], row[8]});
            }
            if (transaksiAktif != null && !transaksiFinal) {
                for (RiwayatTransaksi item : transaksiAktif.getDaftarRiwayat()) {
                    if (sesuaiFilterRiwayat(item, jenisFilter, idFilter)) {
                        tambahBarisRiwayat(item);
                    }
                }
            }
            if (pembelianAktif != null) {
                for (RiwayatTransaksi item : pembelianAktif.getDaftarRiwayat()) {
                    if (sesuaiFilterRiwayat(item, jenisFilter, idFilter)) {
                        tambahBarisRiwayat(item);
                    }
                }
            }
        } catch (SQLException exception) {
            tampilkanKesalahanDatabase(exception);
        }
    }

    private boolean sesuaiFilterRiwayat(RiwayatTransaksi item, String jenisFilter,
            String idFilter) {
        return ("Semua".equals(jenisFilter) || jenisFilter.equalsIgnoreCase(
                item.getJenisTransaksi()))
                && (idFilter.isEmpty() || item.getIdTransaksi().toLowerCase(Locale.ROOT)
                        .contains(idFilter.toLowerCase(Locale.ROOT)));
    }

    private void tambahBarisRiwayat(RiwayatTransaksi item) {
        riwayatModel.addRow(new Object[] {riwayatModel.getRowCount() + 1,
            item.getJenisTransaksi(), item.getIdTransaksi(), item.getAktivitas(),
            item.getDetailAktivitas(),
            item.getJumlahLama() == null ? "-" : item.getJumlahLama(),
            item.getJumlahBaru() == null ? "-" : item.getJumlahBaru(),
            item.getPengguna(), item.getAlasan()});
    }

    private LocalDateTime tanggalDariDatabase(Object value) {
        if (value instanceof LocalDateTime) {
            return (LocalDateTime) value;
        }
        if (value instanceof java.sql.Timestamp) {
            return ((java.sql.Timestamp) value).toLocalDateTime();
        }
        throw new IllegalStateException("Tipe tanggal penjualan tidak didukung: "
                + (value == null ? "null" : value.getClass().getName()));
    }

    private void perbaruiDaftarPenjualan() {
        if (daftarPenjualanModel == null) {
            return;
        }
        daftarPenjualanModel.setRowCount(0);
        String statusFilter = penjualanStatusCombo == null
                ? "Semua" : String.valueOf(penjualanStatusCombo.getSelectedItem());
        String query = penjualanCariField == null ? ""
                : penjualanCariField.getText().trim().toLowerCase(Locale.ROOT);
        int nomor = 1;
        try {
            for (Object[] row : database.loadSalesRows()) {
                String id = String.valueOf(row[0]);
                String nama = String.valueOf(row[2]);
                BigDecimal total = (BigDecimal) row[3];
                String status = String.valueOf(row[4]);
                if (!"Semua".equals(statusFilter) && !statusFilter.equals(status)) {
                    continue;
                }
                if (!query.isEmpty()
                        && !id.toLowerCase(Locale.ROOT).contains(query)
                        && !nama.toLowerCase(Locale.ROOT).contains(query)) {
                    continue;
                }
                LocalDateTime tanggal = tanggalDariDatabase(row[1]);
                daftarPenjualanModel.addRow(new Object[] {nomor++, id,
                    tanggal.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                    nama, formatRupiah(total), status});
            }
        } catch (SQLException exception) {
            tampilkanKesalahanDatabase(exception);
        }
        penjualanTerpilih = null;
        if (detailPenjualanModel != null) {
            detailPenjualanModel.setRowCount(0);
        }
    }

    private String statusPenjualan(Penjualan penjualan) {
        if (penjualanDibatalkan.contains(penjualan)) {
            return "Dibatalkan";
        }
        return transaksiSelesai.contains(penjualan) ? "Selesai" : "Draft";
    }

    private void tampilkanDetailPenjualanTerpilih() {
        int selected = daftarPenjualanTable.getSelectedRow();
        detailPenjualanModel.setRowCount(0);
        if (selected < 0) {
            penjualanTerpilih = null;
            return;
        }
        String id = String.valueOf(daftarPenjualanModel.getValueAt(selected, 1));
        penjualanTerpilih = null;
        for (Penjualan penjualan : semuaPenjualan) {
            if (penjualan.getIdPenjualan().equals(id)) {
                penjualanTerpilih = penjualan;
                break;
            }
        }
        try {
            for (Object[] detail : database.loadSaleDetails(id)) {
                detailPenjualanModel.addRow(new Object[] {detail[0], detail[1],
                    formatRupiah((BigDecimal) detail[2]), detail[3],
                    formatRupiah((BigDecimal) detail[4])});
            }
        } catch (SQLException exception) {
            tampilkanKesalahanDatabase(exception);
        }
    }

    private void cetakNotaTerpilih() {
        int selected = daftarPenjualanTable.getSelectedRow();
        if (selected < 0) {
            tampilkanError("Pilih transaksi yang ingin dicetak.");
            return;
        }
        String id = String.valueOf(daftarPenjualanModel.getValueAt(selected, 1));
        String namaPelanggan = String.valueOf(daftarPenjualanModel.getValueAt(selected, 3));
        String total = String.valueOf(daftarPenjualanModel.getValueAt(selected, 4));
        JTextArea receipt = new JTextArea(18, 42);
        receipt.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        StringBuilder text = new StringBuilder();
        text.append("             KHASKITA\n");
        text.append("       Pusat Oleh-Oleh Khas Riau\n");
        text.append("------------------------------------------\n");
        text.append("No. Pesanan : ").append(id).append('\n');
        text.append("Pelanggan   : ").append(namaPelanggan).append('\n');
        text.append("------------------------------------------\n");
        try {
            for (Object[] detail : database.loadSaleDetails(id)) {
                text.append(detail[1]).append('\n');
                text.append("  ").append(detail[3]).append(" x ")
                        .append(formatRupiah((BigDecimal) detail[2])).append(" = ")
                        .append(formatRupiah((BigDecimal) detail[4])).append('\n');
            }
        } catch (SQLException exception) {
            tampilkanKesalahanDatabase(exception);
            return;
        }
        text.append("------------------------------------------\n");
        text.append("TOTAL: ").append(total).append('\n');
        text.append("\nTerima kasih telah berbelanja.");
        receipt.setText(text.toString());
        receipt.setCaretPosition(0);
        try {
            receipt.print();
        } catch (PrinterException exception) {
            tampilkanError("Nota tidak dapat dicetak: " + exception.getMessage());
        }
    }

    private void batalkanPenjualanTerpilih() {
        if (penjualanTerpilih == null) {
            tampilkanError("Pilih transaksi yang ingin dibatalkan.");
            return;
        }
        if (penjualanTerpilih != transaksiAktif || transaksiFinal) {
            tampilkanError("Hanya draft penjualan yang sedang aktif yang dapat dibatalkan.");
            return;
        }
        resetForm();
        perbaruiDaftarPenjualan();
    }

    private String[] inputData(String title, String[] labels, String[] initialValues) {
        JPanel form = new JPanel(new java.awt.GridLayout(labels.length, 2, 8, 8));
        JTextField[] fields = new JTextField[labels.length];
        for (int i = 0; i < labels.length; i++) {
            form.add(new JLabel(labels[i]));
            fields[i] = new JTextField(initialValues == null ? "" : initialValues[i], 20);
            form.add(fields[i]);
        }
        int result = JOptionPane.showConfirmDialog(this, form, title,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result != JOptionPane.OK_OPTION) {
            return null;
        }
        String[] values = new String[fields.length];
        for (int i = 0; i < fields.length; i++) {
            values[i] = fields[i].getText().trim();
        }
        return values;
    }

    private Produk produkTerpilih() {
        int row = produkTable.getSelectedRow();
        if (row < 0) {
            tampilkanError("Pilih produk pada tabel terlebih dahulu.");
            return null;
        }
        String id = String.valueOf(produkModel.getValueAt(
                produkTable.convertRowIndexToModel(row), 1));
        for (Produk produk : produkList) {
            if (produk.getIdProduk().equals(id)) {
                return produk;
            }
        }
        return null;
    }

    private void editProduk(Produk produk) {
        if (transaksiAktif != null || pembelianAktif != null) {
            tampilkanError("Selesaikan atau batalkan draft transaksi sebelum mengubah data produk.");
            return;
        }
        String[] labels = {"ID Produk", "Nama Produk", "Harga Beli", "Harga Jual", "Stok"};
        String[] initial = produk == null ? null : new String[] {
            produk.getIdProduk(), produk.getNamaProduk(), produk.getHargaBeli().toPlainString(),
            produk.getHargaJual().toPlainString(), String.valueOf(produk.getStok())
        };
        String[] values = inputData(produk == null ? "Tambah Produk" : "Ubah Produk",
                labels, initial);
        if (values == null) {
            return;
        }
        try {
            if (values[0].isEmpty() || values[1].isEmpty()) {
                throw new IllegalArgumentException("ID dan nama produk wajib diisi.");
            }
            BigDecimal hargaBeli = new BigDecimal(values[2]);
            BigDecimal hargaJual = new BigDecimal(values[3]);
            int stok = Integer.parseInt(values[4]);
            if (stok < 0) {
                throw new IllegalArgumentException("Stok tidak boleh negatif.");
            }
            if (produk == null) {
                for (Produk current : produkList) {
                    if (current.getIdProduk().equalsIgnoreCase(values[0])) {
                        throw new IllegalArgumentException("ID produk sudah digunakan.");
                    }
                }
                Produk created = new Produk(values[0], values[1], hargaBeli, hargaJual, stok);
                database.saveProduct(created);
                produkList.add(created);
            } else {
                if (!produk.getIdProduk().equals(values[0])) {
                    throw new IllegalArgumentException("ID produk tidak dapat diubah.");
                }
                Produk updated = new Produk(values[0], values[1], hargaBeli, hargaJual, stok);
                database.saveProduct(updated);
                produk.setNamaProduk(values[1]);
                produk.setHargaBeli(hargaBeli);
                produk.setHargaJual(hargaJual);
                int deltaStok = stok - produk.getStok();
                if (deltaStok > 0) {
                    produk.tambahStok(deltaStok);
                } else if (deltaStok < 0) {
                    produk.kurangiStok(-deltaStok);
                }
            }
            perbaruiSemuaDataProduk();
        } catch (SQLException exception) {
            tampilkanKesalahanDatabase(exception);
        } catch (NumberFormatException exception) {
            tampilkanError("Harga harus berupa angka dan stok harus berupa bilangan bulat.");
        } catch (IllegalArgumentException exception) {
            tampilkanError(exception.getMessage());
        }
    }

    private void hapusProdukKatalog() {
        Produk produk = produkTerpilih();
        if (produk == null) {
            return;
        }
        if (produkDipakaiDalamTransaksi(produk)) {
            tampilkanError("Produk sudah digunakan dalam transaksi dan tidak dapat dihapus.");
            return;
        }
        int result = JOptionPane.showConfirmDialog(this,
                "Hapus produk " + produk.getNamaProduk() + "?", "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION);
        if (result == JOptionPane.YES_OPTION) {
            try {
                database.deleteProduct(produk.getIdProduk());
                produkList.remove(produk);
                perbaruiSemuaDataProduk();
            } catch (SQLException exception) {
                tampilkanKesalahanDatabase(exception);
            }
        }
    }

    private boolean produkDipakaiDalamTransaksi(Produk produk) {
        if (transaksiAktif != null) {
            for (DetailPenjualan detail : transaksiAktif.getDaftarDetail()) {
                if (detail.getProduk() == produk) {
                    return true;
                }
            }
        }
        for (Penjualan transaksi : transaksiSelesai) {
            for (DetailPenjualan detail : transaksi.getDaftarDetail()) {
                if (detail.getProduk() == produk) {
                    return true;
                }
            }
        }
        if (pembelianAktif != null) {
            for (DetailPembelian detail : pembelianAktif.getDaftarDetail()) {
                if (detail.getProduk() == produk) {
                    return true;
                }
            }
        }
        for (Pembelian transaksi : pembelianSelesai) {
            for (DetailPembelian detail : transaksi.getDaftarDetail()) {
                if (detail.getProduk() == produk) {
                    return true;
                }
            }
        }
        return false;
    }

    private void perbaruiSemuaDataProduk() {
        perbaruiProdukTable();
        refreshProductCombos();
        perbaruiInfoProduk();
        perbaruiDashboard();
        perbaruiRiwayatTable();
    }

    private void refreshProductCombos() {
        if (produkCombo != null) {
            Produk selected = (Produk) produkCombo.getSelectedItem();
            produkCombo.removeAllItems();
            for (Produk produk : produkList) {
                produkCombo.addItem(produk);
            }
            if (selected != null && produkList.contains(selected)) {
                produkCombo.setSelectedItem(selected);
            }
        }
        if (pembelianProdukCombo != null) {
            Produk selected = (Produk) pembelianProdukCombo.getSelectedItem();
            pembelianProdukCombo.removeAllItems();
            for (Produk produk : produkList) {
                pembelianProdukCombo.addItem(produk);
            }
            if (selected != null && produkList.contains(selected)) {
                pembelianProdukCombo.setSelectedItem(selected);
            }
        }
    }

    private Pelanggan pelangganTerpilih() {
        int row = pelangganTable.getSelectedRow();
        if (row < 0) {
            tampilkanError("Pilih pelanggan pada tabel terlebih dahulu.");
            return null;
        }
        String id = String.valueOf(pelangganModel.getValueAt(
                pelangganTable.convertRowIndexToModel(row), 1));
        return cariPelanggan(id);
    }

    private Pelanggan cariPelanggan(String id) {
        for (Pelanggan pelanggan : pelangganList) {
            if (pelanggan.getId().equals(id)) {
                return pelanggan;
            }
        }
        return null;
    }

    private void editPelanggan(Pelanggan pelanggan) {
        String[] values = inputData(pelanggan == null ? "Tambah Pelanggan" : "Ubah Pelanggan",
                new String[] {"ID Pelanggan", "Nama", "No. Telepon", "Alamat", "Jenis"},
                pelanggan == null ? null : new String[] {pelanggan.getId(), pelanggan.getNama(),
                    pelanggan.getNoTelepon(), pelanggan.getAlamat(), pelanggan.getJenisPelanggan()});
        if (values == null) {
            return;
        }
        try {
            if (values[0].isEmpty() || values[1].isEmpty()) {
                throw new IllegalArgumentException("ID dan nama pelanggan wajib diisi.");
            }
            if (pelanggan == null) {
                if (cariPelanggan(values[0]) != null) {
                    throw new IllegalArgumentException("ID pelanggan sudah digunakan.");
                }
                Pelanggan created = new Pelanggan(values[0], values[1], values[3],
                        values[2], values[4].isEmpty() ? "Umum" : values[4]);
                database.saveCustomer(created);
                pelangganList.add(created);
            } else {
                if (!pelanggan.getId().equals(values[0])) {
                    throw new IllegalArgumentException("ID pelanggan tidak dapat diubah.");
                }
                Pelanggan updated = new Pelanggan(values[0], values[1], values[3],
                        values[2], values[4].isEmpty() ? "Umum" : values[4]);
                database.saveCustomer(updated);
                pelanggan.setNama(values[1]);
                pelanggan.setNoTelepon(values[2]);
                pelanggan.setAlamat(values[3]);
                pelanggan.setJenisPelanggan(values[4].isEmpty() ? "Umum" : values[4]);
            }
            perbaruiPelangganTable();
            perbaruiDashboard();
        } catch (SQLException exception) {
            tampilkanKesalahanDatabase(exception);
        } catch (IllegalArgumentException exception) {
            tampilkanError(exception.getMessage());
        }
    }

    private void hapusPelanggan() {
        Pelanggan pelanggan = pelangganTerpilih();
        if (pelanggan == null) {
            return;
        }
        int result = JOptionPane.showConfirmDialog(this,
                "Hapus pelanggan " + pelanggan.getNama() + " dari daftar?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (result == JOptionPane.YES_OPTION) {
            try {
                database.deleteCustomer(pelanggan.getId());
                pelangganList.remove(pelanggan);
                perbaruiPelangganTable();
                perbaruiDashboard();
            } catch (SQLException exception) {
                tampilkanKesalahanDatabase(exception);
            }
        }
    }

    private Supplier supplierTerpilih() {
        int row = supplierTable.getSelectedRow();
        if (row < 0) {
            tampilkanError("Pilih supplier pada tabel terlebih dahulu.");
            return null;
        }
        String id = String.valueOf(supplierModel.getValueAt(
                supplierTable.convertRowIndexToModel(row), 1));
        return cariSupplier(id);
    }

    private Supplier cariSupplier(String id) {
        for (Supplier supplier : supplierList) {
            if (supplier.getId().equals(id)) {
                return supplier;
            }
        }
        return null;
    }

    private void editSupplier(Supplier supplier) {
        String[] values = inputData(supplier == null ? "Tambah Supplier" : "Ubah Supplier",
                new String[] {"ID Supplier", "Nama Kontak", "Perusahaan", "No. Telepon", "Alamat"},
                supplier == null ? null : new String[] {supplier.getId(), supplier.getNama(),
                    supplier.getNamaPerusahaan(), supplier.getNoTelepon(), supplier.getAlamat()});
        if (values == null) {
            return;
        }
        try {
            if (values[0].isEmpty() || values[1].isEmpty() || values[2].isEmpty()) {
                throw new IllegalArgumentException("ID, nama kontak, dan perusahaan wajib diisi.");
            }
            if (supplier == null) {
                if (cariSupplier(values[0]) != null) {
                    throw new IllegalArgumentException("ID supplier sudah digunakan.");
                }
                Supplier created = new Supplier(values[0], values[1], values[4],
                        values[3], values[2]);
                database.saveSupplier(created);
                supplierList.add(created);
            } else {
                if (!supplier.getId().equals(values[0])) {
                    throw new IllegalArgumentException("ID supplier tidak dapat diubah.");
                }
                Supplier updated = new Supplier(values[0], values[1], values[4],
                        values[3], values[2]);
                updated.setNamaPerusahaan(values[2]);
                database.saveSupplier(updated);
                supplier.setNama(values[1]);
                supplier.setNamaPerusahaan(values[2]);
                supplier.setNoTelepon(values[3]);
                supplier.setAlamat(values[4]);
            }
            perbaruiSupplierTable();
        } catch (SQLException exception) {
            tampilkanKesalahanDatabase(exception);
        } catch (IllegalArgumentException exception) {
            tampilkanError(exception.getMessage());
        }
    }

    private void hapusSupplier() {
        Supplier supplier = supplierTerpilih();
        if (supplier == null) {
            return;
        }
        if (pembelianAktif != null) {
            tampilkanError("Selesaikan atau batalkan draft pembelian sebelum menghapus supplier.");
            return;
        }
        int result = JOptionPane.showConfirmDialog(this,
                "Hapus supplier " + supplier.getNamaPerusahaan() + " dari daftar?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (result == JOptionPane.YES_OPTION) {
            try {
                database.deleteSupplier(supplier.getId());
                supplierList.remove(supplier);
                perbaruiSupplierTable();
            } catch (SQLException exception) {
                tampilkanKesalahanDatabase(exception);
            }
        }
    }

    private void refreshSupplierCombo() {
        if (pembelianSupplierCombo == null) {
            return;
        }
        Supplier selected = (Supplier) pembelianSupplierCombo.getSelectedItem();
        pembelianSupplierCombo.removeAllItems();
        for (Supplier supplier : supplierList) {
            pembelianSupplierCombo.addItem(supplier);
        }
        if (selected != null && supplierList.contains(selected)) {
            pembelianSupplierCombo.setSelectedItem(selected);
        }
        pembelianSupplierCombo.setEnabled(pembelianAktif == null);
    }

    private void simpanPerubahanPenjualan(String status) throws SQLException {
        String id = transaksiAktif.getIdPenjualan();
        Pelanggan customer = dataPelangganPenjualan.get(id);
        LocalDate date = tanggalPenjualan.get(id);
        int historyCount = riwayatPenjualanTersimpan.containsKey(id)
                ? riwayatPenjualanTersimpan.get(id) : 0;
        database.saveSale(transaksiAktif, customer, date, status, produkList, historyCount);
        riwayatPenjualanTersimpan.put(id, transaksiAktif.getDaftarRiwayat().size());
    }

    private void simpanPerubahanPembelian(String status) throws SQLException {
        String id = pembelianAktif.getIdPembelian();
        Supplier supplier = supplierPembelian.get(id);
        LocalDate date = tanggalPembelian.get(id);
        int historyCount = riwayatPembelianTersimpan.containsKey(id)
                ? riwayatPembelianTersimpan.get(id) : 0;
        database.savePurchase(pembelianAktif, supplier, date, status, produkList, historyCount);
        riwayatPembelianTersimpan.put(id, pembelianAktif.getDaftarRiwayat().size());
    }

    private void tampilkanKesalahanDatabase(SQLException exception) {
        if (exception.getErrorCode() == 1451) {
            JOptionPane.showMessageDialog(this,
                    "Data tidak dapat dihapus karena masih digunakan oleh transaksi.",
                    "Data Masih Digunakan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(this,
                "Perubahan tidak berhasil disimpan ke database.\n"
                        + exception.getMessage()
                        + "\nPeriksa koneksi, lalu mulai ulang aplikasi untuk memuat ulang data.",
                "Kesalahan Database", JOptionPane.ERROR_MESSAGE);
        disableDatabaseControls(pageContainer);
        for (JButton button : navigationButtons.values()) {
            button.setEnabled(false);
        }
    }

    private void disableDatabaseControls(Container container) {
        for (Component component : container.getComponents()) {
            if (component instanceof JButton) {
                component.setEnabled(false);
            } else if (component instanceof Container) {
                disableDatabaseControls((Container) component);
            }
        }
    }

    private void pasangRendererProduk(JComboBox<Produk> combo) {
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean selected, boolean focus) {
                super.getListCellRendererComponent(list, value, index, selected, focus);
                if (value instanceof Produk) {
                    setText(((Produk) value).getNamaProduk());
                }
                return this;
            }
        });
    }

    private void tambahDetailPembelian() {
        if (transaksiAktif != null) {
            tampilkanError("Selesaikan atau batalkan draft penjualan sebelum memulai pembelian.");
            return;
        }
        Supplier supplier = (Supplier) pembelianSupplierCombo.getSelectedItem();
        Produk produk = (Produk) pembelianProdukCombo.getSelectedItem();
        if (supplier == null || produk == null) {
            tampilkanError("Pilih supplier dan produk terlebih dahulu.");
            return;
        }
        boolean transaksiBaru = pembelianAktif == null;
        if (transaksiBaru) {
            pembelianAktif = new Pembelian(String.format("PB%03d", nomorPembelian), supplier);
            semuaPembelian.add(pembelianAktif);
            supplierPembelian.put(pembelianAktif.getIdPembelian(), supplier);
            tanggalPembelian.put(pembelianAktif.getIdPembelian(), LocalDate.now());
        }
        int jumlah = ((Number) pembelianJumlahSpinner.getValue()).intValue();
        String catatan = pembelianCatatanField.getText().trim();
        if (catatan.isEmpty()) {
            catatan = "Restock melalui aplikasi POS";
        }
        try {
            pembelianAktif.tambahPembelian(produk, jumlah, ADMIN, catatan);
            pembelianCatatanField.setText("");
            pembelianJumlahSpinner.setValue(1);
            perbaruiPembelianTable();
            perbaruiSemuaDataProduk();
        } catch (IllegalArgumentException | IllegalStateException exception) {
            if (transaksiBaru) {
                semuaPembelian.remove(pembelianAktif);
                supplierPembelian.remove(pembelianAktif.getIdPembelian());
                tanggalPembelian.remove(pembelianAktif.getIdPembelian());
                pembelianAktif = null;
            }
            tampilkanError(exception.getMessage());
        }
    }

    private DetailPembelian detailPembelianTerpilih() {
        int row = pembelianTable.getSelectedRow();
        if (row < 0 || pembelianAktif == null) {
            return null;
        }
        int modelRow = pembelianTable.convertRowIndexToModel(row);
        if (modelRow >= pembelianAktif.getDaftarDetail().size()) {
            return null;
        }
        return pembelianAktif.getDaftarDetail().get(modelRow);
    }

    private void ubahJumlahPembelian() {
        DetailPembelian detail = detailPembelianTerpilih();
        if (detail == null) {
            tampilkanError("Pilih detail pembelian yang ingin diubah.");
            return;
        }
        String input = JOptionPane.showInputDialog(this, "Jumlah baru:",
                String.valueOf(detail.getJumlah()));
        if (input == null) {
            return;
        }
        try {
            int jumlah = Integer.parseInt(input.trim());
            pembelianAktif.ubahDetail(detail.getIdDetailPembelian(), jumlah, ADMIN,
                    "Perubahan jumlah melalui aplikasi POS");
            perbaruiPembelianTable();
            perbaruiSemuaDataProduk();
        } catch (NumberFormatException exception) {
            tampilkanError("Jumlah harus berupa angka bulat.");
        } catch (IllegalArgumentException | IllegalStateException exception) {
            tampilkanError(exception.getMessage());
        }
    }

    private void hapusDetailPembelian() {
        DetailPembelian detail = detailPembelianTerpilih();
        if (detail == null) {
            tampilkanError("Pilih detail pembelian yang ingin dihapus.");
            return;
        }
        int result = JOptionPane.showConfirmDialog(this,
                "Hapus " + detail.getProduk().getNamaProduk() + " dari pembelian?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (result != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            pembelianAktif.hapusDetail(detail.getIdDetailPembelian(), ADMIN,
                    "Dihapus melalui aplikasi POS");
            perbaruiPembelianTable();
            perbaruiSemuaDataProduk();
        } catch (IllegalArgumentException | IllegalStateException exception) {
            tampilkanError(exception.getMessage());
        }
    }

    private void simpanPembelian() {
        if (pembelianAktif == null || pembelianAktif.getDaftarDetail().isEmpty()) {
            tampilkanError("Tambahkan minimal satu produk sebelum menyimpan pembelian.");
            return;
        }
        try {
            pembelianAktif.finalisasiTransaksi(ADMIN);
            simpanPerubahanPembelian("Selesai");
            pembelianSelesai.add(pembelianAktif);
            pembelianAktif = null;
            nomorPembelian++;
            perbaruiPembelianTable();
            perbaruiSemuaDataProduk();
            perbaruiRiwayatTable();
            perbaruiDashboard();
            JOptionPane.showMessageDialog(this, "Transaksi pembelian berhasil disimpan.",
                    "Pembelian Tersimpan", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException exception) {
            tampilkanKesalahanDatabase(exception);
        } catch (IllegalArgumentException | IllegalStateException exception) {
            tampilkanError(exception.getMessage());
        }
    }

    private void batalkanDraftPembelian() {
        if (pembelianAktif == null) {
            return;
        }
        int result = JOptionPane.showConfirmDialog(this,
                "Batalkan draft pembelian? Stok yang sudah ditambahkan akan dikembalikan.",
                "Konfirmasi Pembatalan", JOptionPane.YES_NO_OPTION);
        if (result != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            pembelianAktif.batalkanTransaksi(ADMIN, "Draft dibatalkan melalui aplikasi POS");
            pembelianAktif = null;
            perbaruiPembelianTable();
            perbaruiSemuaDataProduk();
            perbaruiRiwayatTable();
        } catch (IllegalArgumentException | IllegalStateException exception) {
            tampilkanError(exception.getMessage());
        }
    }

    private void perbaruiPembelianTable() {
        if (pembelianModel == null) {
            return;
        }
        pembelianModel.setRowCount(0);
        BigDecimal total = BigDecimal.ZERO;
        if (pembelianAktif != null) {
            int nomor = 1;
            for (DetailPembelian detail : pembelianAktif.getDaftarDetail()) {
                pembelianModel.addRow(new Object[] {nomor++, detail.getIdDetailPembelian(),
                    detail.getProduk().getNamaProduk(), formatRupiah(detail.getHargaBeli()),
                    detail.getJumlah(), formatRupiah(detail.getSubtotal())});
            }
            total = pembelianAktif.hitungTotal();
        }
        pembelianTotalLabel.setText(formatRupiah(total));
        if (pembelianTambahButton != null) {
            pembelianTambahButton.setEnabled(!supplierList.isEmpty());
            pembelianUbahButton.setEnabled(pembelianAktif != null
                    && !pembelianAktif.getDaftarDetail().isEmpty());
            pembelianHapusButton.setEnabled(pembelianAktif != null
                    && !pembelianAktif.getDaftarDetail().isEmpty());
            pembelianSimpanButton.setEnabled(pembelianAktif != null
                    && !pembelianAktif.getDaftarDetail().isEmpty());
            pembelianSupplierCombo.setEnabled(pembelianAktif == null);
        }
    }

    private JPanel createMainPanel() {
        JPanel main = new JPanel(new BorderLayout(0, 14));
        main.setBackground(CREAM);
        main.setBorder(BorderFactory.createEmptyBorder(22, 40, 18, 40));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = new JLabel("Form Pembelian Oleh-Oleh");
        title.setForeground(GREEN);
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        JPanel titleTools = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 0));
        titleTools.setOpaque(false);
        titleTools.add(title);
        JButton daftarPenjualanButton = createButton("Daftar Penjualan", YELLOW, GREEN);
        daftarPenjualanButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                showPage("Daftar Penjualan");
            }
        });
        titleTools.add(daftarPenjualanButton);
        nomorPesananLabel = new JLabel(nomorPesananText());
        nomorPesananLabel.setForeground(MUTED);
        nomorPesananLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        header.add(titleTools, BorderLayout.WEST);
        header.add(nomorPesananLabel, BorderLayout.EAST);

        JPanel body = new JPanel(new BorderLayout(0, 14));
        body.setOpaque(false);
        JPanel formPanels = new JPanel(new java.awt.GridLayout(1, 2, 18, 0));
        formPanels.setOpaque(false);
        formPanels.add(createCustomerCard());
        formPanels.add(createProductCard());
        formPanels.setPreferredSize(new Dimension(0, 320));
        body.add(formPanels, BorderLayout.NORTH);
        body.add(createOrderCard(), BorderLayout.CENTER);

        main.add(header, BorderLayout.NORTH);
        main.add(body, BorderLayout.CENTER);
        main.add(createFooter(), BorderLayout.SOUTH);
        perbaruiStatusTombol();
        return main;
    }

    private JPanel createCustomerCard() {
        JPanel fields = new JPanel(new GridBagLayout());
        fields.setBackground(Color.WHITE);
        fields.setBorder(BorderFactory.createEmptyBorder(8, 12, 12, 12));

        idPelangganField = new JTextField();
        namaPelangganField = new JTextField();
        teleponField = new JTextField();
        alamatField = new JTextField();
        jenisPelangganCombo = new JComboBox<String>(new String[] {"Umum", "Member"});

        addFormField(fields, "ID Pelanggan", idPelangganField, 0, 0, 1, 1);
        addFormField(fields, "Jenis Pelanggan", jenisPelangganCombo, 2, 0, 1, 1);
        addFormField(fields, "Nama Pelanggan", namaPelangganField, 0, 1, 3, 1);
        addFormField(fields, "No. Telepon", teleponField, 0, 2, 1, 1);
        addFormField(fields, "Alamat", alamatField, 2, 2, 1, 1);
        return createCard("Data Pelanggan", fields);
    }

    private JPanel createProductCard() {
        JPanel fields = new JPanel(new GridBagLayout());
        fields.setBackground(Color.WHITE);
        fields.setBorder(BorderFactory.createEmptyBorder(8, 12, 12, 12));

        produkCombo = new JComboBox<Produk>();
        for (Produk produk : produkList) {
            produkCombo.addItem(produk);
        }
        produkCombo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                    boolean selected, boolean focus) {
                super.getListCellRendererComponent(list, value, index, selected, focus);
                if (value instanceof Produk) {
                    setText(((Produk) value).getNamaProduk());
                }
                return this;
            }
        });
        hargaLabel = new JLabel();
        stokLabel = new JLabel();
        hargaLabel.setOpaque(true);
        hargaLabel.setBackground(new Color(238, 238, 238));
        hargaLabel.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
        stokLabel.setOpaque(true);
        stokLabel.setBackground(new Color(238, 238, 238));
        stokLabel.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
        jumlahSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 9999, 1));
        catatanField = new JTextField();
        tambahButton = createButton("+ Tambah", YELLOW, GREEN);
        tambahButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                tambahProduk();
            }
        });
        produkCombo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                perbaruiInfoProduk();
            }
        });

        addFormField(fields, "Produk", produkCombo, 0, 0, 4, 1);
        addFormField(fields, "Harga Satuan", hargaLabel, 0, 1, 1, 1);
        addFormField(fields, "Stok", stokLabel, 1, 1, 1, 1);
        addFormField(fields, "Jumlah", jumlahSpinner, 2, 1, 1, 1);
        addFormField(fields, "Catatan", catatanField, 0, 2, 3, 1);
        GridBagConstraints buttonConstraints = new GridBagConstraints();
        buttonConstraints.gridx = 3;
        buttonConstraints.gridy = 2;
        buttonConstraints.weightx = 0.2;
        buttonConstraints.fill = GridBagConstraints.HORIZONTAL;
        buttonConstraints.anchor = GridBagConstraints.SOUTH;
        buttonConstraints.insets = new Insets(16, 8, 5, 0);
        fields.add(tambahButton, buttonConstraints);
        perbaruiInfoProduk();
        return createCard("Pilih Oleh-oleh", fields);
    }

    private JPanel createOrderCard() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(222, 222, 222)),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)));

        tableModel = new DefaultTableModel(
                new Object[] {"No", "ID Detail", "Produk", "Harga (Rp)", "Jumlah", "Subtotal (Rp)"},
                0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        pesananTable = new JTable(tableModel);
        pesananTable.setRowHeight(28);
        pesananTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        pesananTable.setFillsViewportHeight(true);
        pesananTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
        JTableHeader tableHeader = pesananTable.getTableHeader();
        tableHeader.setFont(new Font("SansSerif", Font.BOLD, 12));
        tableHeader.setBackground(new Color(239, 241, 245));
        JScrollPane scroll = new JScrollPane(pesananTable);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(210, 213, 218)));
        panel.add(scroll, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        JPanel editButtons = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        editButtons.setOpaque(false);
        ubahButton = createButton("Ubah Jumlah", BUTTON_NEUTRAL, Color.WHITE);
        hapusButton = createButton("Hapus Pemesanan", BUTTON_DANGER, Color.WHITE);
        ubahButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                ubahJumlah();
            }
        });
        hapusButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                hapusProduk();
            }
        });
        editButtons.add(ubahButton);
        editButtons.add(hapusButton);
        bottom.add(editButtons, BorderLayout.WEST);

        JPanel totalPanel = new JPanel();
        totalPanel.setLayout(new javax.swing.BoxLayout(totalPanel, javax.swing.BoxLayout.Y_AXIS));
        totalPanel.setOpaque(false);
        JLabel totalCaption = new JLabel("Total Harga");
        totalCaption.setFont(new Font("SansSerif", Font.BOLD, 12));
        totalLabel = new JLabel(formatRupiah(BigDecimal.ZERO));
        totalLabel.setForeground(GREEN);
        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        totalPanel.add(totalCaption);
        totalPanel.add(totalLabel);
        bottom.add(totalPanel, BorderLayout.EAST);
        panel.add(bottom, BorderLayout.SOUTH);
        return createCard("Daftar Pesanan", panel);
    }

    private JPanel createFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        footer.setOpaque(false);
        JButton resetButton = createButton("Reset Form", BUTTON_NEUTRAL, Color.WHITE);
        JButton cetakButton = createButton("Cetak Nota", YELLOW, GREEN);
        simpanButton = createButton("Simpan Pemesanan", GREEN_LIGHT, Color.WHITE);
        resetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                resetForm();
            }
        });
        cetakButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                cetakNota();
            }
        });
        simpanButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                simpanPesanan();
            }
        });
        footer.add(resetButton);
        footer.add(cetakButton);
        footer.add(simpanButton);
        return footer;
    }

    private JPanel createCard(String title, JPanel contents) {
        JPanel card = new JPanel(new BorderLayout(0, 6));
        card.setOpaque(false);
        JLabel heading = new JLabel(title);
        heading.setFont(new Font("SansSerif", Font.BOLD, 14));
        heading.setForeground(new Color(45, 54, 51));
        card.add(heading, BorderLayout.NORTH);
        contents.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(222, 222, 222)),
                contents.getBorder()));
        card.add(contents, BorderLayout.CENTER);
        return card;
    }

    private void addFormField(JPanel panel, String labelText, Component field,
            int x, int y, int width, int height) {
        GridBagConstraints labelConstraints = new GridBagConstraints();
        labelConstraints.gridx = x;
        labelConstraints.gridy = y * 2;
        labelConstraints.gridwidth = width;
        labelConstraints.weightx = 1;
        labelConstraints.fill = GridBagConstraints.HORIZONTAL;
        labelConstraints.anchor = GridBagConstraints.WEST;
        labelConstraints.insets = new Insets(7, 7, 3, 7);
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        panel.add(label, labelConstraints);

        GridBagConstraints fieldConstraints = new GridBagConstraints();
        fieldConstraints.gridx = x;
        fieldConstraints.gridy = y * 2 + 1;
        fieldConstraints.gridwidth = width;
        fieldConstraints.gridheight = height;
        fieldConstraints.weightx = 1;
        fieldConstraints.fill = GridBagConstraints.HORIZONTAL;
        fieldConstraints.anchor = GridBagConstraints.NORTH;
        fieldConstraints.insets = new Insets(0, 7, 4, 7);
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setPreferredSize(new Dimension(100, 34));
        panel.add(field, fieldConstraints);
    }

    private JButton createButton(String text, Color background, Color foreground) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        applyButtonColors(button, background, foreground);
        button.setBorder(BorderFactory.createEmptyBorder(10, 17, 10, 17));
        return button;
    }

    private void applyButtonColors(JButton button, Color background, Color foreground) {
        button.setUI(new PosButtonUI());
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(true);
        button.setFocusPainted(false);
        button.setRolloverEnabled(false);
        button.setBackground(background);
        button.setForeground(foreground);
    }

    private static final class PosButtonUI extends BasicButtonUI {
        @Override
        protected void paintText(Graphics graphics, javax.swing.AbstractButton button,
                Rectangle textRect, String text) {
            Graphics textGraphics = graphics.create();
            try {
                textGraphics.setColor(button.getForeground());
                BasicGraphicsUtils.drawStringUnderlineCharAt(textGraphics, text,
                        button.getDisplayedMnemonicIndex(), textRect.x,
                        textRect.y + textGraphics.getFontMetrics().getAscent());
            } finally {
                textGraphics.dispose();
            }
        }
    }

    private void perbaruiInfoProduk() {
        Produk produk = (Produk) produkCombo.getSelectedItem();
        if (produk != null) {
            hargaLabel.setText(formatRupiah(produk.getHargaJual()));
            stokLabel.setText(String.valueOf(produk.getStok()));
        } else {
            hargaLabel.setText("-");
            stokLabel.setText("-");
        }
    }

    private void tambahProduk() {
        if (pembelianAktif != null) {
            tampilkanError("Selesaikan atau batalkan draft pembelian sebelum memulai penjualan.");
            return;
        }
        Produk produk = (Produk) produkCombo.getSelectedItem();
        if (produk == null) {
            tampilkanError("Pilih produk terlebih dahulu.");
            return;
        }
        if (idPelangganField.getText().trim().isEmpty()
                || namaPelangganField.getText().trim().isEmpty()) {
            tampilkanError("ID dan nama pelanggan wajib diisi.");
            return;
        }

        int jumlah = ((Number) jumlahSpinner.getValue()).intValue();
        if (jumlah > produk.getStok()) {
            tampilkanError("Stok " + produk.getNamaProduk() + " tidak mencukupi.");
            return;
        }

        if (transaksiFinal) {
            tampilkanError("Pesanan ini sudah disimpan. Tekan Reset Form untuk membuat pesanan baru.");
            return;
        }

        boolean transaksiBaru = transaksiAktif == null;
        if (transaksiBaru) {
            Pelanggan pelanggan = new Pelanggan(
                    idPelangganField.getText().trim(),
                    namaPelangganField.getText().trim(),
                    alamatField.getText().trim(),
                    teleponField.getText().trim(),
                    String.valueOf(jenisPelangganCombo.getSelectedItem()));
            transaksiAktif = new Penjualan(idPesanan(), pelanggan);
            semuaPenjualan.add(transaksiAktif);
            dataPelangganPenjualan.put(transaksiAktif.getIdPenjualan(), pelanggan);
            tanggalPenjualan.put(transaksiAktif.getIdPenjualan(), LocalDate.now());
        }

        String catatan = catatanField.getText().trim();
        if (catatan.isEmpty()) {
            catatan = "Penjualan melalui aplikasi POS";
        }
        try {
            transaksiAktif.tambahPenjualan(produk, jumlah, ADMIN, catatan);
            if (cariPelanggan(idPelangganField.getText().trim()) == null) {
                pelangganList.add(new Pelanggan(idPelangganField.getText().trim(),
                        namaPelangganField.getText().trim(), alamatField.getText().trim(),
                        teleponField.getText().trim(),
                        String.valueOf(jenisPelangganCombo.getSelectedItem())));
                perbaruiPelangganTable();
            }
            kunciDataPelanggan(true);
            catatanField.setText("");
            jumlahSpinner.setValue(1);
            perbaruiTabel();
            perbaruiInfoProduk();
            perbaruiRiwayatTable();
            perbaruiDashboard();
        } catch (IllegalArgumentException | IllegalStateException exception) {
            if (transaksiBaru) {
                semuaPenjualan.remove(transaksiAktif);
                transaksiAktif = null;
            }
            tampilkanError(exception.getMessage());
        }
    }

    private void ubahJumlah() {
        DetailPenjualan detail = detailTerpilih();
        if (detail == null || transaksiAktif == null || transaksiFinal) {
            tampilkanError("Pilih detail pesanan yang ingin diubah.");
            return;
        }
        String input = JOptionPane.showInputDialog(this, "Jumlah baru:",
                String.valueOf(detail.getJumlah()));
        if (input == null) {
            return;
        }
        try {
            int jumlah = Integer.parseInt(input.trim());
            transaksiAktif.ubahDetail(detail.getIdDetailPenjualan(), jumlah, ADMIN,
                    "Perubahan jumlah melalui aplikasi POS");
            perbaruiTabel();
            perbaruiInfoProduk();
            perbaruiRiwayatTable();
            perbaruiDashboard();
        } catch (NumberFormatException exception) {
            tampilkanError("Jumlah harus berupa angka bulat.");
        } catch (IllegalArgumentException | IllegalStateException exception) {
            tampilkanError(exception.getMessage());
        }
    }

    private void hapusProduk() {
        DetailPenjualan detail = detailTerpilih();
        if (detail == null || transaksiAktif == null || transaksiFinal) {
            tampilkanError("Pilih detail pesanan yang ingin dihapus.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
                "Hapus " + detail.getProduk().getNamaProduk() + " dari pesanan?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            transaksiAktif.hapusDetail(detail.getIdDetailPenjualan(), ADMIN,
                    "Dihapus melalui aplikasi POS");
            perbaruiTabel();
            perbaruiInfoProduk();
            perbaruiRiwayatTable();
            perbaruiDashboard();
        } catch (IllegalArgumentException | IllegalStateException exception) {
            tampilkanError(exception.getMessage());
        }
    }

    private DetailPenjualan detailTerpilih() {
        int selectedRow = pesananTable.getSelectedRow();
        if (selectedRow < 0 || transaksiAktif == null) {
            return null;
        }
        int modelRow = pesananTable.convertRowIndexToModel(selectedRow);
        if (modelRow >= transaksiAktif.getDaftarDetail().size()) {
            return null;
        }
        return transaksiAktif.getDaftarDetail().get(modelRow);
    }

    private void simpanPesanan() {
        if (transaksiAktif == null || transaksiAktif.getDaftarDetail().isEmpty()) {
            tampilkanError("Tambahkan minimal satu produk sebelum menyimpan pesanan.");
            return;
        }
        if (transaksiFinal) {
            tampilkanError("Pesanan ini sudah disimpan.");
            return;
        }
        try {
            transaksiAktif.finalisasiTransaksi(ADMIN);
            simpanPerubahanPenjualan("Selesai");
            transaksiFinal = true;
            transaksiTerakhir = transaksiAktif;
            transaksiSelesai.add(transaksiAktif);
            perbaruiStatusTombol();
            perbaruiRiwayatTable();
            perbaruiDashboard();
            JOptionPane.showMessageDialog(this,
                    "Pesanan " + transaksiAktif.getIdPenjualan() + " berhasil disimpan.\nTotal: "
                            + formatRupiah(transaksiAktif.hitungTotal()),
                    "Pesanan Tersimpan", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException exception) {
            tampilkanKesalahanDatabase(exception);
        } catch (IllegalArgumentException | IllegalStateException exception) {
            tampilkanError(exception.getMessage());
        }
    }

    private void resetForm() {
        if (transaksiAktif != null && !transaksiFinal && !transaksiAktif.getDaftarDetail().isEmpty()) {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Pesanan belum disimpan. Reset akan membatalkan pesanan dan mengembalikan stok.",
                    "Konfirmasi Reset", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }
            try {
                transaksiAktif.batalkanTransaksi(ADMIN, "Pesanan direset melalui aplikasi POS");
                if (!penjualanDibatalkan.contains(transaksiAktif)) {
                    penjualanDibatalkan.add(transaksiAktif);
                }
            } catch (IllegalArgumentException | IllegalStateException exception) {
                tampilkanError(exception.getMessage());
                return;
            }
        }

        transaksiAktif = null;
        transaksiFinal = false;
        nomorPesanan++;
        idPelangganField.setText("");
        namaPelangganField.setText("");
        teleponField.setText("");
        alamatField.setText("");
        jenisPelangganCombo.setSelectedIndex(0);
        catatanField.setText("");
        jumlahSpinner.setValue(1);
        kunciDataPelanggan(false);
        nomorPesananLabel.setText(nomorPesananText());
        perbaruiTabel();
        perbaruiInfoProduk();
        perbaruiRiwayatTable();
        perbaruiDashboard();
    }

    private void cetakNota() {
        Penjualan transaksi = transaksiAktif != null
                && !transaksiAktif.getDaftarDetail().isEmpty()
                ? transaksiAktif : transaksiTerakhir;
        if (transaksi == null || transaksi.getDaftarDetail().isEmpty()) {
            tampilkanError("Belum ada pesanan untuk dicetak.");
            return;
        }

        JTextArea receipt = new JTextArea(18, 42);
        receipt.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        receipt.setText(teksNota(transaksi));
        receipt.setCaretPosition(0);
        try {
            receipt.print();
        } catch (PrinterException exception) {
            tampilkanError("Nota tidak dapat dicetak: " + exception.getMessage());
        }
    }

    private String teksNota(Penjualan transaksi) {
        StringBuilder text = new StringBuilder();
        text.append("             KHASKITA\n");
        text.append("       Pusat Oleh-Oleh Khas Riau\n");
        text.append("------------------------------------------\n");
        text.append("No. Pesanan : ").append(transaksi.getIdPenjualan()).append('\n');
        text.append("------------------------------------------\n");
        for (DetailPenjualan detail : transaksi.getDaftarDetail()) {
            text.append(detail.getProduk().getNamaProduk()).append('\n');
            text.append("  ").append(detail.getJumlah()).append(" x ")
                    .append(formatRupiah(detail.getHargaJual())).append(" = ")
                    .append(formatRupiah(detail.getSubtotal())).append('\n');
        }
        text.append("------------------------------------------\n");
        text.append("TOTAL: ").append(formatRupiah(transaksi.hitungTotal())).append('\n');
        text.append("\nTerima kasih telah berbelanja.");
        return text.toString();
    }

    private void tampilkanRiwayat() {
        String[] columns = {"No. Pesanan", "Jumlah Produk", "Total", "Status"};
        DefaultTableModel historyModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (Penjualan transaksi : transaksiSelesai) {
            historyModel.addRow(new Object[] {transaksi.getIdPenjualan(),
                transaksi.getDaftarDetail().size(), formatRupiah(transaksi.hitungTotal()), "Selesai"});
        }
        if (transaksiAktif != null && !transaksiFinal
                && !transaksiAktif.getDaftarDetail().isEmpty()) {
            historyModel.addRow(new Object[] {transaksiAktif.getIdPenjualan(),
                transaksiAktif.getDaftarDetail().size(), formatRupiah(transaksiAktif.hitungTotal()),
                "Draft"});
        }
        JTable historyTable = new JTable(historyModel);
        historyTable.setRowHeight(26);
        JOptionPane.showMessageDialog(this, new JScrollPane(historyTable),
                "Riwayat Transaksi", JOptionPane.INFORMATION_MESSAGE);
    }

    private void perbaruiTabel() {
        tableModel.setRowCount(0);
        BigDecimal total = BigDecimal.ZERO;
        if (transaksiAktif != null) {
            int index = 1;
            for (DetailPenjualan detail : transaksiAktif.getDaftarDetail()) {
                tableModel.addRow(new Object[] {
                    index++,
                    detail.getIdDetailPenjualan(),
                    detail.getProduk().getNamaProduk(),
                    formatRupiah(detail.getHargaJual()),
                    detail.getJumlah(),
                    formatRupiah(detail.getSubtotal())
                });
            }
            total = transaksiAktif.hitungTotal();
        }
        totalLabel.setText(formatRupiah(total));
        perbaruiStatusTombol();
    }

    private void perbaruiStatusTombol() {
        boolean adaDetail = transaksiAktif != null
                && !transaksiAktif.getDaftarDetail().isEmpty();
        ubahButton.setEnabled(adaDetail && !transaksiFinal);
        hapusButton.setEnabled(adaDetail && !transaksiFinal);
        tambahButton.setEnabled(!transaksiFinal);
        simpanButton.setEnabled(adaDetail && !transaksiFinal);
    }

    private void kunciDataPelanggan(boolean locked) {
        idPelangganField.setEditable(!locked);
        namaPelangganField.setEditable(!locked);
        teleponField.setEditable(!locked);
        alamatField.setEditable(!locked);
        jenisPelangganCombo.setEnabled(!locked);
    }

    private String nomorPesananText() {
        return "No. Pesanan: " + idPesanan();
    }

    private String idPesanan() {
        return String.format("PJ%03d", nomorPesanan);
    }

    private String formatRupiah(BigDecimal amount) {
        return rupiah.format(amount);
    }

    private void tampilkanError(String message) {
        JOptionPane.showMessageDialog(this, message, "Tidak dapat memproses",
                JOptionPane.ERROR_MESSAGE);
    }

    private static String pengaturanDatabase(String variable, String defaultValue) {
        String value = System.getenv(variable);
        return value == null || value.trim().isEmpty() ? defaultValue : value.trim();
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception exception) {
            System.err.println("Tema sistem tidak dapat digunakan: " + exception.getMessage());
        }
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                String host = pengaturanDatabase("POS_DB_HOST", "127.0.0.1");
                String portText = pengaturanDatabase("POS_DB_PORT", "8111");
                String databaseName = pengaturanDatabase("POS_DB_NAME", "aplikasi_pos");
                String username = pengaturanDatabase("POS_DB_USER", "root");
                String environmentPassword = System.getenv("POS_DB_PASSWORD");
                char[] password = environmentPassword == null
                        ? new char[0]
                        : environmentPassword.toCharArray();

                PosDatabase database = null;
                try {
                    int port = Integer.parseInt(portText);
                    database = new PosDatabase(host, port, databaseName, username, password);
                    POS application = new POS(database);
                    application.setVisible(true);
                } catch (NumberFormatException exception) {
                    JOptionPane.showMessageDialog(null,
                            "POS_DB_PORT harus berupa angka.", "Konfigurasi Database",
                            JOptionPane.ERROR_MESSAGE);
                    if (database != null) {
                        try {
                            database.close();
                        } catch (SQLException closeException) {
                            System.err.println("Gagal menutup koneksi database: "
                                    + closeException.getMessage());
                        }
                    }
                } catch (SQLException | ClassNotFoundException exception) {
                    JOptionPane.showMessageDialog(null,
                            "Tidak dapat membuka database " + databaseName + " di "
                                    + host + ":" + portText + ".\n"
                                    + exception.getMessage()
                                    + "\nPastikan MySQL aktif, skema aplikasi_pos.sql sudah "
                                    + "diimpor, dan kredensial benar.",
                            "Koneksi Database Gagal", JOptionPane.ERROR_MESSAGE);
                    if (database != null) {
                        try {
                            database.close();
                        } catch (SQLException closeException) {
                            System.err.println("Gagal menutup koneksi database: "
                                    + closeException.getMessage());
                        }
                    }
                } finally {
                    Arrays.fill(password, '\0');
                }
            }
        });
    }
}
