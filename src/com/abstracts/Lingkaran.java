package com.abstracts;

public class Lingkaran extends BangunDatar {

    float jari_jari;

    public Lingkaran(float jari_jari) {
        this.jari_jari = jari_jari;
    }

    @Override
    void getLuas() {
        float luas = (float) Math.PI * jari_jari * jari_jari;
        System.out.println("Luas Lingkaran = " + luas);
    }
}