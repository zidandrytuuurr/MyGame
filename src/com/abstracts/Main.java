package com.abstracts;

public class Main {

    public static void main(String[] args) {

        BangunDatar segitiga = new SegiTiga(2, 3);
        BangunDatar lingkaran = new Lingkaran(10);

        segitiga.getLuas();
        lingkaran.getLuas();
    }
}