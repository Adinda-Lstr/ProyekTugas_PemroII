package com.perusahaan.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import com.perusahaan.model.*;


public class KaryawanDAO {

   
    public void simpanKaryawanTetap(KaryawanTetap karyawan) {
        String sqlKaryawan = "INSERT INTO Karyawan (nama, alamat) VALUES (?, ?)";
        String sqlKaryawanTetap = "INSERT INTO KaryawanTetap (id, gaji_bulanan) VALUES (?, ?)";

        Connection conn = null;

        try {
            conn = KoneksiDatabase.getConnection();
            conn.setAutoCommit(false); 

            
            try (PreparedStatement pstmtKaryawan = conn.prepareStatement(sqlKaryawan, Statement.RETURN_GENERATED_KEYS)) {
                pstmtKaryawan.setString(1, karyawan.getNama());
                pstmtKaryawan.setString(2, karyawan.getAlamat());
                pstmtKaryawan.executeUpdate();

                
                try (ResultSet rs = pstmtKaryawan.getGeneratedKeys()) {
                    if (rs.next()) {
                        karyawan.setId(rs.getInt(1));
                    }
                }
            }

            
            try (PreparedStatement pstmtTetap = conn.prepareStatement(sqlKaryawanTetap)) {
                pstmtTetap.setInt(1, karyawan.getId());
                pstmtTetap.setDouble(2, karyawan.getGajiBulanan());
                pstmtTetap.executeUpdate();
            }

            conn.commit(); 
            System.out.println("BERHASIL: Karyawan " + karyawan.getNama() + " berhasil disimpan.");

        } catch (SQLException e) {
            System.err.println("GAGAL: Transaksi dibatalkan. " + e.getMessage());
            try {
                if (conn != null) conn.rollback(); 
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true); 
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
   
    public KaryawanTetap getKaryawanTetap(int id) {
        String sql = "SELECT k.id, k.nama, k.alamat, kt.gaji_bulanan " +
                     "FROM Karyawan k " +
                     "JOIN KaryawanTetap kt ON k.id = kt.id " +
                     "WHERE k.id = ?";
        
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id); 
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    KaryawanTetap kt = new KaryawanTetap(
                        rs.getString("nama"),
                        rs.getString("alamat"),
                        rs.getDouble("gaji_bulanan")
                    );
                    kt.setId(rs.getInt("id"));
                    return kt;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }


   
    public void updateKaryawanTetap(KaryawanTetap karyawan) {
        String sqlKaryawan = "UPDATE Karyawan SET nama = ?, alamat = ? WHERE id = ?";
        String sqlKaryawanTetap = "UPDATE KaryawanTetap SET gaji_bulanan = ? WHERE id = ?";

        Connection conn = null;
        try {
            conn = KoneksiDatabase.getConnection();
            conn.setAutoCommit(false); 

            
            try (PreparedStatement pstmt = conn.prepareStatement(sqlKaryawan)) {
                pstmt.setString(1, karyawan.getNama());
                pstmt.setString(2, karyawan.getAlamat());
                pstmt.setInt(3, karyawan.getId());
                pstmt.executeUpdate();
            }

           
            try (PreparedStatement pstmt = conn.prepareStatement(sqlKaryawanTetap)) {
                pstmt.setDouble(1, karyawan.getGajiBulanan());
                pstmt.setInt(2, karyawan.getId());
                pstmt.executeUpdate();
            }

            conn.commit(); 
            System.out.println("BERHASIL: Data Karyawan ID " + karyawan.getId() + " telah di-update.");

        } catch (SQLException e) {
            System.err.println("GAGAL: Update dibatalkan. " + e.getMessage());
            try {
                if (conn != null) conn.rollback(); 
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    
    public void simpanKaryawanKontrak(KaryawanKontrak karyawan) {
        String sqlKaryawan = "INSERT INTO Karyawan (nama, alamat) VALUES (?, ?)";
        String sqlKaryawanKontrak = "INSERT INTO KaryawanKontrak (id, upah_per_jam, durasi_kontrak_bulan) VALUES (?, ?, ?)";
        
        Connection conn = null;

        try {
            conn = KoneksiDatabase.getConnection();
            conn.setAutoCommit(false); 

            
            try (PreparedStatement pstmtKaryawan = conn.prepareStatement(sqlKaryawan, Statement.RETURN_GENERATED_KEYS)) {
                pstmtKaryawan.setString(1, karyawan.getNama());
                pstmtKaryawan.setString(2, karyawan.getAlamat());
                pstmtKaryawan.executeUpdate();

               
                try (ResultSet rs = pstmtKaryawan.getGeneratedKeys()) {
                    if (rs.next()) {
                        karyawan.setId(rs.getInt(1)); 
                    }
                }
            }

            
            try (PreparedStatement pstmtKontrak = conn.prepareStatement(sqlKaryawanKontrak)) {
                pstmtKontrak.setInt(1, karyawan.getId());
                pstmtKontrak.setDouble(2, karyawan.getUpahPerJam());
                pstmtKontrak.setInt(3, karyawan.getDurasiKontrakBulan());
                pstmtKontrak.executeUpdate();
            }

            conn.commit(); 
            System.out.println("BERHASIL: Karyawan Kontrak " + karyawan.getNama() + " berhasil disimpan.");

        } catch (SQLException e) {
            System.err.println("GAGAL: Transaksi (Karyawan Kontrak) dibatalkan. " + e.getMessage());
            try {
                if (conn != null) conn.rollback(); 
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

   
    public KaryawanKontrak getKaryawanKontrak(int id) {
        String sql = "SELECT k.id, k.nama, k.alamat, kk.upah_per_jam, kk.durasi_kontrak_bulan " +
                     "FROM Karyawan k " +
                     "JOIN KaryawanKontrak kk ON k.id = kk.id " +
                     "WHERE k.id = ?";
        
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    KaryawanKontrak kk = new KaryawanKontrak(
                        rs.getString("nama"),
                        rs.getString("alamat"),
                        rs.getDouble("upah_per_jam"),
                        rs.getInt("durasi_kontrak_bulan")
                    );
                    kk.setId(rs.getInt("id"));
                    return kk;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; 
    }

    public void updateKaryawanKontrak(KaryawanKontrak karyawan) {
        String sqlKaryawan = "UPDATE Karyawan SET nama = ?, alamat = ? WHERE id = ?";
        String sqlKaryawanKontrak = "UPDATE KaryawanKontrak SET upah_per_jam = ?, durasi_kontrak_bulan = ? WHERE id = ?";

        Connection conn = null;
        try {
            conn = KoneksiDatabase.getConnection();
            conn.setAutoCommit(false); 

           
            try (PreparedStatement pstmt = conn.prepareStatement(sqlKaryawan)) {
                pstmt.setString(1, karyawan.getNama());
                pstmt.setString(2, karyawan.getAlamat());
                pstmt.setInt(3, karyawan.getId());
                pstmt.executeUpdate();
            }

           
            try (PreparedStatement pstmt = conn.prepareStatement(sqlKaryawanKontrak)) {
                pstmt.setDouble(1, karyawan.getUpahPerJam());
                pstmt.setInt(2, karyawan.getDurasiKontrakBulan());
                pstmt.setInt(3, karyawan.getId());
                pstmt.executeUpdate();
            }

            conn.commit(); 
            System.out.println("BERHASIL: Data Karyawan ID " + karyawan.getId() + " telah di-update.");

        } catch (SQLException e) {
            System.err.println("GAGAL: Update (Karyawan Kontrak) dibatalkan. " + e.getMessage());
            try {
                if (conn != null) conn.rollback(); 
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }


  
    public void deleteKaryawan(int id) {
        String sql = "DELETE FROM Karyawan WHERE id = ?";

        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("BERHASIL: Karyawan dengan ID " + id + " telah dihapus.");
            } else {
                System.out.println("INFO: Karyawan dengan ID " + id + " tidak ditemukan.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}