/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bimbimbambamproject;

/**
 *
 * @author ACER
 */

abstract class OrangUtan {
    private String nama, aktivitasSaatIni;

    OrangUtan(String nama){
        this.nama = nama;
        this.aktivitasSaatIni = "diam";
    }

    public String getNama(){
        return this.nama;
    }
    
    public String getAktivitas(){
        return this.aktivitasSaatIni;
    }

    public void setAktivitas(String aktivitas) {
        if (aktivitas == "makan" || aktivitas == "manjat" || aktivitas == "istirahat" || aktivitas == "interaksi" ) {
            this.aktivitasSaatIni = aktivitas;
        } else {
            System.out.println("Aktivitas tidak terdefinisi");
        }
    }

    public void cekRespon(String stimulus) {
        System.out.println(this.nama + stimulus);
    }

    public void cekRespon(String stimulus, int tingkatRespon) {
        System.out.println(this.nama + stimulus + " dengan Skala respon " + tingkatRespon + "/10");
    }

    public abstract void lakukanAktivitas();
}

class Jantan extends OrangUtan {
    Jantan(String nama){
        super(nama);
    }

    @Override
    public void lakukanAktivitas(){
        System.out.println(getNama() + " sedang " + getAktivitas());
    }
}

class Betina extends OrangUtan {
    Betina(String nama){
        super(nama);
    }

    @Override
    public void lakukanAktivitas(){
        System.out.println(getNama() + " sedang " + getAktivitas());
    }
}

public class Main {
    public static void main(String[] args) {
        OrangUtan[] tracker = new OrangUtan[6];

        tracker[0] = new Jantan("Lewis");
        tracker[1] = new Jantan("Krismon");
        tracker[2] = new Jantan("Fahzren");
        tracker[3] = new Jantan("Leuser");
        tracker[4] = new Betina("Dek Nong");
        tracker[5] = new Betina("Dina");
        
        System.out.println("\tOrang Utan \n==============================");
        
        tracker[0].setAktivitas("manjat");
        tracker[1].setAktivitas("istirahat");
        tracker[2].setAktivitas("manjat");
        tracker[3].setAktivitas("istirahat");
        tracker[4].setAktivitas("istirahat");
        tracker[5].setAktivitas("interaksi");
        
        for (OrangUtan orangutan : tracker){
            orangutan.lakukanAktivitas();
        }
        
        System.out.println("\n\tCek Respon \n==============================");
        tracker[0].cekRespon(" bermain bergelantungan", 9);
        tracker[1].cekRespon(" tidur");
        tracker[2].cekRespon(" sembunyi dibalik tiang", 7);
        tracker[3].cekRespon(" tidur");
        tracker[4].cekRespon(" tidur");
        tracker[5].cekRespon(" interaksi dengan penjaga", 10);
    }
}