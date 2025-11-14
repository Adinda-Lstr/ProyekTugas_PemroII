package com.perusahaan.model;

public abstract class Karyawan {
	protected int id;
	protected String nama;
	protected String alamat;
	
	public Karyawan(String nama, String alamat) {
		this.nama = nama;
		this.alamat = alamat;
	}
	
	public int getId() {
		return id;
	}
	public String getNama() {
		return nama;
	}
	public String getAlamat() {
		return alamat;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public void setNama(String nama) {
        this.nama = nama;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }
	
	public abstract String getStatusKerja();

}
