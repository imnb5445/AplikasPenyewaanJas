/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikaspenyewaanjas.Dao;

import aplikaspenyewaanjas.Model.Pelanggan;
import aplikaspenyewaanjas.Model.Penyewaan;
import aplikaspenyewaanjas.Model.StokVarian;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.sql.Time;
import java.sql.Types;
import java.util.List;


/**
 *
 * @author iwaya
 */
public class PenyewaanDAO {
    public Penyewaan simpanTransaksiLengkap(Pelanggan pelanggan, Penyewaan sewa, List<StokVarian> daftarVarian) throws SQLException {
    String sqlPelanggan = "INSERT INTO tb_pellangan "
            + "(id_user, nama_lengkap, alamat, no_telpon, no_kartu_identitas, foto_kartu_identitas, foto_selfie, no_darurat) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    String sqlSewa = "INSERT INTO tb_transaksi_sewa "
            + "(kode_invoice, id_pelanggan, tanggal_booking, tanggal_ambil, tanggal_kembali, "
            + "nominal_dp, total_harga, sisa_pelunasan, nominal_deposit, status_transaksi) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    String sqlDetail = "INSERT INTO tb_detail_transaksi (id_transaksi, id_varian, harga_satuan) VALUES (?, ?, ?)";

    Connection conn = null;
    try {
        conn = DatabaseKoneksi.getKoneksi();
        conn.setAutoCommit(false);

        // --- STEP A: Insert into tb_pellangan & capture id_pelanggan ---
        int idPelangganBaru;
        try (PreparedStatement stmtPelanggan = conn.prepareStatement(sqlPelanggan, Statement.RETURN_GENERATED_KEYS)) {
            if (pelanggan.getId() > 0) {
                stmtPelanggan.setInt(1, pelanggan.getId());
            } else {
                stmtPelanggan.setNull(1, Types.INTEGER); // Handles nullable id_user safely
            }
            stmtPelanggan.setString(2, pelanggan.getNama());
            stmtPelanggan.setString(3, pelanggan.getAlamat());
            stmtPelanggan.setString(4, pelanggan.getTelpon());
            stmtPelanggan.setString(5, pelanggan.getNoKArtuIndentitas());
            stmtPelanggan.setString(6, pelanggan.getFotoKartu());
            stmtPelanggan.setString(7, pelanggan.getFotoSelfie());
            stmtPelanggan.setString(8, pelanggan.getNoDarurat());

            stmtPelanggan.executeUpdate();

            try (ResultSet rs = stmtPelanggan.getGeneratedKeys()) {
                if (rs.next()) {
                    idPelangganBaru = rs.getInt(1);
                } else {
                    throw new SQLException("Gagal mendapatkan id_pelanggan baru.");
                }
            }
        }

        // --- STEP B: Insert into tb_transaksi_sewa & capture id_transaksi ---
        int idTransaksiBaru;
        try (PreparedStatement stmtSewa = conn.prepareStatement(sqlSewa, Statement.RETURN_GENERATED_KEYS)) {
            stmtSewa.setString(1, sewa.getKodeInvoice());
            stmtSewa.setInt(2, idPelangganBaru);
            stmtSewa.setTimestamp(3, Timestamp.valueOf(sewa.getTanggalBooking()));
            stmtSewa.setDate(4, Date.valueOf(sewa.getTanggalAmbil()));
            stmtSewa.setDate(5, Date.valueOf(sewa.getTanggalKembali()));
            stmtSewa.setBigDecimal(6, sewa.getDp());
            stmtSewa.setBigDecimal(7, sewa.getTotalHarga());
            stmtSewa.setBigDecimal(8, sewa.getSisaPelunasan());
            stmtSewa.setBigDecimal(9, sewa.getDeposit());
            stmtSewa.setString(10, sewa.getStatus());

            stmtSewa.executeUpdate();

            try (ResultSet rs = stmtSewa.getGeneratedKeys()) {
                if (rs.next()) {
                    idTransaksiBaru = rs.getInt(1);
                } else {
                    throw new SQLException("Gagal mendapatkan id_transaksi baru.");
                }
            }
        }

        // --- STEP C: Batch Insert into tb_detail_transaksi ---
        try (PreparedStatement stmtDetail = conn.prepareStatement(sqlDetail)) {
            for (StokVarian varian : daftarVarian) {
                BigDecimal hargaSatuan = varian.getJas().getHarga();

                stmtDetail.setInt(1, idTransaksiBaru);
                stmtDetail.setInt(2, varian.getIdStok());
                stmtDetail.setBigDecimal(3, hargaSatuan);
                stmtDetail.addBatch();
            }
            stmtDetail.executeBatch();
        }

        conn.commit();

        Pelanggan savedPelanggan = new Pelanggan(
                idPelangganBaru, pelanggan.getNama(), pelanggan.getAlamat(),
                pelanggan.getTelpon(), pelanggan.getNoKArtuIndentitas(), pelanggan.getFotoKartu(),
                pelanggan.getFotoSelfie(), pelanggan.getNoDarurat()
        );

        return new Penyewaan(
                idTransaksiBaru, savedPelanggan, sewa.getKodeInvoice(), sewa.getTanggalBooking(),
                sewa.getTanggalAmbil(), sewa.getTanggalKembali(), sewa.getDp(), sewa.getTotalHarga(),
                sewa.getSisaPelunasan(), sewa.getDeposit(), sewa.getStatus()
        );

    } catch (SQLException ex) {
        if (conn != null) {
            conn.rollback();
        }
        throw ex;
    } finally {
        if (conn != null) {
            conn.setAutoCommit(true);
            conn.close();
        }
    }
}
}
