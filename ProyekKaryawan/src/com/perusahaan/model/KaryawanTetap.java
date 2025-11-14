package com.perusahaan.model;

public class KaryawanTetap extends Karyawan {
	private double gajiBulanan;
	
	public KaryawanTetap(String nama, String alamat, double gajiBulanan) {
		super(nama, alamat);
		this.gajiBulanan = gajiBulanan;
	}
	
	public double getGajiBulanan() {
		return gajiBulanan;
	}
	
	@Override
	public String getStatusKerja() {
		return "Karyawan Tetap";
		
		}

}
