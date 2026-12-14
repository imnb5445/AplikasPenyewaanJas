/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplikaspenyewaanjas.Model;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 *
 * @author iwaya
 */
public class Penyewaan {
    private int id;
    private Pelanggan pelanggan;
    private String kode_invoice;
    private LocalDateTime tanggal_booking;
    private LocalDate tanggal_ambil;
    private LocalDate tanggal_kembali;
    private BigDecimal dp;
    private BigDecimal total_harga;
    private BigDecimal sisa_pelunasan;
    private BigDecimal deposit;
    private String status;
    
    public Penyewaan(Pelanggan pelanggan, String kode_invoice, LocalDateTime tanggal_booking,
                     LocalDate tanggal_ambil, LocalDate tanggal_kembali, BigDecimal dp,
                     BigDecimal total_harga, BigDecimal sisa_pelunasan, BigDecimal deposit, String status) {
        this.pelanggan = pelanggan;
        this.kode_invoice = kode_invoice;
        this.tanggal_booking = tanggal_booking;
        this.tanggal_ambil = tanggal_ambil;
        this.tanggal_kembali = tanggal_kembali;
        this.dp = dp;
        this.total_harga = total_harga;
        this.sisa_pelunasan = sisa_pelunasan;
        this.deposit = deposit;
        this.status = status;
    }

    // Constructor 2: Dengan ID (digunakan saat membaca data dari MySQL)
    public Penyewaan(int id, Pelanggan pelanggan, String kode_invoice, LocalDateTime tanggal_booking,
                     LocalDate tanggal_ambil, LocalDate tanggal_kembali, BigDecimal dp,
                     BigDecimal total_harga, BigDecimal sisa_pelunasan, BigDecimal deposit, String status) {
        this.id = id;
        this.pelanggan = pelanggan;
        this.kode_invoice = kode_invoice;
        this.tanggal_booking = tanggal_booking;
        this.tanggal_ambil = tanggal_ambil;
        this.tanggal_kembali = tanggal_kembali;
        this.dp = dp;
        this.total_harga = total_harga;
        this.sisa_pelunasan = sisa_pelunasan;
        this.deposit = deposit;
        this.status = status;
    }

    // --- GETTERS ---
    public int getId() {
        return id;
    }

    public Pelanggan getPelanggan() {
        return pelanggan;
    }

    public String getKodeInvoice() {
        return kode_invoice;
    }

    public LocalDateTime getTanggalBooking() {
        return tanggal_booking;
    }

    public LocalDate getTanggalAmbil() {
        return tanggal_ambil;
    }

    public LocalDate getTanggalKembali() {
        return tanggal_kembali;
    }

    public BigDecimal getDp() {
        return dp;
    }

    public BigDecimal getTotalHarga() {
        return total_harga;
    }

    public BigDecimal getSisaPelunasan() {
        return sisa_pelunasan;
    }

    public BigDecimal getDeposit() {
        return deposit;
    }

    public String getStatus() {
        return status;
    }
}

