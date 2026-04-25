package com.abstracts;

public class SegiTiga extends BangunDatar {

    private float alas;
    private float tinggi;

    public SegiTiga(float alas, float tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    @Override
    void getLuas() {
        float luas = (float) 0.5 * alas * tinggi;
        System.out.println("Luas Segitiga = " + luas);
    }
}