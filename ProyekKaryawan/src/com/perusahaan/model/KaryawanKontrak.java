package com.perusahaan.model;

public class KaryawanKontrak extends Karyawan{
	private double upahPerJam;
	private int durasiKontrakBulan;
	
	public KaryawanKontrak(String nama, String alamat, double upahPerJam, int durasiKontrakBulan) {
		super(nama, alamat);
		this.upahPerJam = upahPerJam;
		this.durasiKontrakBulan = durasiKontrakBulan;
	}
	
	public double getUpahPerJam() {
		return upahPerJam;
	}
	
	public int getDurasiKontrakBulan() {
		return durasiKontrakBulan;
		
		}
	
	@Override
	public String getStatusKerja() {
		return "Karyawan Kontrak";
	}

}
