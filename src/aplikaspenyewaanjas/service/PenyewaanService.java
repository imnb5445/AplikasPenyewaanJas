/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikaspenyewaanjas.service;

import aplikaspenyewaanjas.Dao.PenyewaanDAO;
import aplikaspenyewaanjas.Model.Pelanggan;
import aplikaspenyewaanjas.Model.Penyewaan;
import aplikaspenyewaanjas.Model.StokVarian;
import java.util.List;

/**
 *
 * @author iwaya
 */
public class PenyewaanService {
    private PenyewaanDAO dao = new PenyewaanDAO();

    public Penyewaan buatTransaksiBaru(Pelanggan pelanggan, Penyewaan sewa, List<StokVarian> daftarVarian) throws Exception {
        if (pelanggan == null || pelanggan.getNama() == null || pelanggan.getNama().trim().isEmpty()) {
            throw new IllegalArgumentException("Nama pelanggan wajib diisi!");
        }
        if (daftarVarian == null || daftarVarian.isEmpty()) {
            throw new IllegalArgumentException("Minimal harus ada 1 varian jas yang disewa!");
        }
        if (sewa.getTanggalKembali().isBefore(sewa.getTanggalAmbil())) {
            throw new IllegalArgumentException("Tanggal kembali tidak boleh lebih awal dari tanggal ambil!");
        }

        return dao.simpanTransaksiLengkap(pelanggan, sewa, daftarVarian);
    }
}
