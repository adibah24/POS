-- =====================================================
--  DATABASE KHASKITA (aplikasi_pos)
--  Cara pakai: phpMyAdmin > pilih database aplikasi_pos
--  > tab SQL > tempel semua isi file ini > klik Go
-- =====================================================

CREATE DATABASE IF NOT EXISTS aplikasi_pos
  CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE aplikasi_pos;

-- ---------- DATA MASTER ----------

CREATE TABLE IF NOT EXISTS produk (
  id_produk    VARCHAR(10)   NOT NULL,
  nama_produk  VARCHAR(100)  NOT NULL,
  harga_beli   DECIMAL(15,2) NOT NULL,
  harga_jual   DECIMAL(15,2) NOT NULL,
  stok         INT           NOT NULL DEFAULT 0,
  PRIMARY KEY (id_produk)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS pelanggan (
  id_pelanggan     VARCHAR(10)  NOT NULL,
  nama             VARCHAR(100) NOT NULL,
  alamat           VARCHAR(200) NOT NULL DEFAULT '',
  no_telepon       VARCHAR(20)  NOT NULL DEFAULT '',
  jenis_pelanggan  VARCHAR(20)  NOT NULL DEFAULT 'Umum',
  PRIMARY KEY (id_pelanggan)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS supplier (
  id_supplier      VARCHAR(10)  NOT NULL,
  nama             VARCHAR(100) NOT NULL,
  alamat           VARCHAR(200) NOT NULL DEFAULT '',
  no_telepon       VARCHAR(20)  NOT NULL DEFAULT '',
  nama_perusahaan  VARCHAR(100) NOT NULL DEFAULT '',
  PRIMARY KEY (id_supplier)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ---------- TRANSAKSI PENJUALAN ----------

CREATE TABLE IF NOT EXISTS penjualan (
  id_penjualan  VARCHAR(10)   NOT NULL,
  tanggal       DATETIME      NOT NULL,
  id_pelanggan  VARCHAR(10)   NOT NULL,
  total         DECIMAL(15,2) NOT NULL DEFAULT 0,
  status        VARCHAR(15)   NOT NULL DEFAULT 'Selesai',
  PRIMARY KEY (id_penjualan),
  CONSTRAINT fk_penjualan_pelanggan FOREIGN KEY (id_pelanggan)
    REFERENCES pelanggan (id_pelanggan)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS detail_penjualan (
  id_detail     VARCHAR(20)   NOT NULL,
  id_penjualan  VARCHAR(10)   NOT NULL,
  id_produk     VARCHAR(10)   NOT NULL,
  harga_jual    DECIMAL(15,2) NOT NULL,
  jumlah        INT           NOT NULL,
  subtotal      DECIMAL(15,2) NOT NULL,
  PRIMARY KEY (id_detail),
  CONSTRAINT fk_detjual_penjualan FOREIGN KEY (id_penjualan)
    REFERENCES penjualan (id_penjualan) ON DELETE CASCADE,
  CONSTRAINT fk_detjual_produk FOREIGN KEY (id_produk)
    REFERENCES produk (id_produk)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ---------- TRANSAKSI PEMBELIAN ----------

CREATE TABLE IF NOT EXISTS pembelian (
  id_pembelian  VARCHAR(10)   NOT NULL,
  tanggal       DATETIME      NOT NULL,
  id_supplier   VARCHAR(10)   NOT NULL,
  total         DECIMAL(15,2) NOT NULL DEFAULT 0,
  status        VARCHAR(15)   NOT NULL DEFAULT 'Selesai',
  PRIMARY KEY (id_pembelian),
  CONSTRAINT fk_pembelian_supplier FOREIGN KEY (id_supplier)
    REFERENCES supplier (id_supplier)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS detail_pembelian (
  id_detail     VARCHAR(20)   NOT NULL,
  id_pembelian  VARCHAR(10)   NOT NULL,
  id_produk     VARCHAR(10)   NOT NULL,
  harga_beli    DECIMAL(15,2) NOT NULL,
  jumlah        INT           NOT NULL,
  subtotal      DECIMAL(15,2) NOT NULL,
  PRIMARY KEY (id_detail),
  CONSTRAINT fk_detbeli_pembelian FOREIGN KEY (id_pembelian)
    REFERENCES pembelian (id_pembelian) ON DELETE CASCADE,
  CONSTRAINT fk_detbeli_produk FOREIGN KEY (id_produk)
    REFERENCES produk (id_produk)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ---------- RIWAYAT TRANSAKSI ----------

CREATE TABLE IF NOT EXISTS riwayat_transaksi (
  id_riwayat        INT           NOT NULL AUTO_INCREMENT,
  waktu             DATETIME      NOT NULL,
  jenis_transaksi   VARCHAR(20)   NOT NULL,
  id_transaksi      VARCHAR(20)   NOT NULL,
  aktivitas         VARCHAR(40)   NOT NULL,
  detail_aktivitas  VARCHAR(255)  NULL,
  jumlah_lama       INT           NULL,
  jumlah_baru       INT           NULL,
  total_lama        DECIMAL(15,2) NULL,
  total_baru        DECIMAL(15,2) NULL,
  pengguna          VARCHAR(50)   NOT NULL,
  alasan            VARCHAR(255)  NULL,
  PRIMARY KEY (id_riwayat)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ---------- DATA CONTOH (boleh dihapus kalau tidak perlu) ----------

INSERT IGNORE INTO produk (id_produk, nama_produk, harga_beli, harga_jual, stok) VALUES
('BRG001', 'Bolu Kemojo',         30000,  45000, 20),
('BRG002', 'Lempuk Durian',       18000,  30000, 15),
('BRG003', 'Keripik Nenas',       15000,  25000, 30),
('BRG004', 'Kerupuk Ikan Selais', 22000,  35000, 25),
('BRG005', 'Selai Nenas',         16000,  28000, 18),
('BRG006', 'Kain Songket Siak',  300000, 450000,  5);

INSERT IGNORE INTO pelanggan (id_pelanggan, nama, alamat, no_telepon, jenis_pelanggan) VALUES
('P001', 'Andi', 'Pekanbaru', '08123456789', 'Member'),
('P002', 'Siti', 'Dumai',     '08561234567', 'Umum'),
('P003', 'Rudi', 'Siak',      '08229876543', 'Member');

INSERT IGNORE INTO supplier (id_supplier, nama, alamat, no_telepon, nama_perusahaan) VALUES
('S001', 'Budi',  'Jakarta',   '08234567890', 'PT Sumber Makmur'),
('S002', 'Ratna', 'Pekanbaru', '08527654321', 'CV Riau Rasa'),
('S003', 'Joko',  'Kampar',    '08131122334', 'UD Nenas Kampar');
