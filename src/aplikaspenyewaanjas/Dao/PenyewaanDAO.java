/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikaspenyewaanjas.Dao;

import aplikaspenyewaanjas.Model.Penyewaan;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.sql.Time;


/**
 *
 * @author iwaya
 */
public class PenyewaanDAO {
    public Penyewaan insertPenyewaan(Penyewaan sewa) throws SQLException {
    String sql = "INSERT INTO tb_transaksi_sewa "
            + "(kode_invoice, id_pelanggan, tanggal_ambil, tanggal_kembali, "
            + "nominal_dp, total_harga, sisa_pelunasan, nominal_deposit, status_transaksi) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    try (Connection conn = DatabaseKoneksi.getKoneksi();
         PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

        stmt.setString(1, sewa.getKodeInvoice());
        stmt.setInt(2, sewa.getPelanggan().getId()); // Sesuaikan jika getter di Pelanggan bernama getIdPelanggan()
        stmt.setTimestamp(3, Timestamp.valueOf(sewa.getTanggalBooking()));
        stmt.setDate(4, Date.valueOf(sewa.getTanggalAmbil()));
        stmt.setDate(5, Date.valueOf(sewa.getTanggalKembali()));
        stmt.setBigDecimal(6, sewa.getDp());
        stmt.setBigDecimal(7, sewa.getTotalHarga());
        stmt.setBigDecimal(8, sewa.getSisaPelunasan());
        stmt.setBigDecimal(9, sewa.getDeposit());
        stmt.setString(10, sewa.getStatus());

        stmt.executeUpdate();

        // Ambil id_transaksi yang baru dibuat MySQL
        try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
            if (generatedKeys.next()) {
                int newId = generatedKeys.getInt(1);

                return new Penyewaan(
                        newId,
                        sewa.getPelanggan(),
                        sewa.getKodeInvoice(),
                        sewa.getTanggalBooking(),
                        sewa.getTanggalAmbil(),
                        sewa.getTanggalKembali(),
                        sewa.getDp(),
                        sewa.getTotalHarga(),
                        sewa.getSisaPelunasan(),
                        sewa.getDeposit(),
                        sewa.getStatus()
                );
            } else {
                throw new SQLException("Insert transaksi berhasil, tetapi gagal mendapatkan id_transaksi baru.");
            }
        }
    }
}
}
