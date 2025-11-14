package com.perusahaan.main;

import com.perusahaan.db.KaryawanDAO;
import com.perusahaan.model.KaryawanKontrak;
import com.perusahaan.model.KaryawanTetap;

public class Main {

    public static void main(String[] args) {
        KaryawanDAO dao = new KaryawanDAO();

        
        System.out.println("--- Uji Coba CREATE (Tetap) ---");
        KaryawanTetap luthfi = new KaryawanTetap("Luthfi Maulana", "Jl. Kuin 12", 7500000);
        dao.simpanKaryawanTetap(luthfi);
        int idLuthfi = luthfi.getId(); 
        System.out.println("ID Luthfi di database adalah: " + idLuthfi);
        System.out.println("-------------------------");

        System.out.println("--- Uji Coba CREATE (Kontrak) ---");
        KaryawanKontrak anisa = new KaryawanKontrak("Anisa Putri", "Jl. Sudirman 50", 150000, 12);
        dao.simpanKaryawanKontrak(anisa); 
        int idAnisa = anisa.getId(); 
        System.out.println("ID Anisa di database adalah: " + idAnisa);
        System.out.println("-------------------------");


       
        System.out.println("--- Uji Coba READ (Tetap) ---");
        KaryawanTetap dataLuthfi = dao.getKaryawanTetap(idLuthfi);
        if (dataLuthfi != null) {
            System.out.println("Data ditemukan: " + dataLuthfi.getNama());
            System.out.println("Status: " + dataLuthfi.getStatusKerja());
            System.out.println("Gaji: " + dataLuthfi.getGajiBulanan());
        } else {
            System.out.println("Data Luthfi tidak ditemukan.");
        }
        System.out.println("-------------------------");

        System.out.println("--- Uji Coba READ (Kontrak) ---");
        KaryawanKontrak dataAnisa = dao.getKaryawanKontrak(idAnisa);
        if (dataAnisa != null) {
            System.out.println("Data ditemukan: " + dataAnisa.getNama());
            System.out.println("Status: " + dataAnisa.getStatusKerja());
            System.out.println("Upah/Jam: " + dataAnisa.getUpahPerJam());
        } else {
            System.out.println("Data Anisa tidak ditemukan.");
        }
        System.out.println("-------------------------");

        
        
        System.out.println("--- Uji Coba UPDATE (Tetap) ---");
        if (dataLuthfi != null) {
            dataLuthfi.setNama("Luthfi Maulana Updated"); 
            dataLuthfi.setAlamat("Jl. Kuin 15 (Baru)"); 
            dao.updateKaryawanTetap(dataLuthfi); 
        } else {
            System.out.println("Tidak bisa update, data Luthfi tidak ditemukan.");
        }
        System.out.println("-------------------------");


       // System.out.println("--- Uji Coba DELETE ---");
        
        
        //dao.deleteKaryawan(idLuthfi);
        //dao.deleteKaryawan(idAnisa); 
        
        
        //KaryawanTetap dataLuthfiSetelahHapus = dao.getKaryawanTetap(idLuthfi);
        //if (dataLuthfiSetelahHapus == null) {
          // System.out.println("Data Luthfi sudah tidak ada.");
        //} else {
          // System.out.println("Data Luthfi masih ada (Error).");
        //}

        
        //KaryawanKontrak dataAnisaSetelahHapus = dao.getKaryawanKontrak(idAnisa);
         //if (dataAnisaSetelahHapus == null) {
           //System.out.println("Data Anisa sudah tidak ada.");
        //}
        
        //System.out.println("-------------------------");
    }
}