/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikaspenyewaanjas.Model;

import java.math.BigDecimal;

/**
 *
 * @author iwaya
 */
public class DetailPenyewaan {
    private int id;
    private Penyewaan penyewaan;
    private StokVarian varian;
    private BigDecimal harga_satuan;
    
    public DetailPenyewaan(Penyewaan penyewaan, StokVarian varian, BigDecimal harga_satuan) {
        this.penyewaan = penyewaan;
        this.varian = varian;
        this.harga_satuan = harga_satuan;
    }

    // Constructor 2: With ID (used when loading from MySQL)
    public DetailPenyewaan(int id, Penyewaan penyewaan, StokVarian varian, BigDecimal harga_satuan) {
        this.id = id;
        this.penyewaan = penyewaan;
        this.varian = varian;
        this.harga_satuan = harga_satuan;
    }

    // --- GETTERS ---
    public int getId() {
        return id;
    }

    public Penyewaan getPenyewaan() {
        return penyewaan;
    }

    public StokVarian getVarian() {
        return varian;
    }

    public BigDecimal getHargaSatuan() {
        return harga_satuan;
    }
    
}
