package com.interfaceapp;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Silahkan andri Pilih Laptop: Lenovo / Toshiba / MacBook");
        String merk = input.nextLine();

        Laptop thinkpad;

        if (merk.equalsIgnoreCase("Lenovo")) {
            thinkpad = new Lenovo();
        } else if (merk.equalsIgnoreCase("Toshiba")) {
            thinkpad = new Toshiba();
        } else {
            thinkpad = new MacBook();
        }

        LaptopUser andri = new LaptopUser(thinkpad);

        String pilih;

        do {
            System.out.println("Ketik ON / OFF / UP / DOWN / EXIT");
            pilih = input.nextLine().toUpperCase();

            switch (pilih) {
                case "ON":
                    andri.turnOnLaptop();
                    break;

                case "OFF":
                    andri.turnOffLaptop();
                    break;

                case "UP":
                    andri.makeLaptopLouder();
                    break;

                case "DOWN":
                    andri.makeLaptopSilence();
                    break;

                case "EXIT":
                    System.out.println("Program selesai");
                    break;

                default:
                    System.out.println("Perintah tidak dikenal");
            }

        } while (!pilih.equals("EXIT"));
    }
}