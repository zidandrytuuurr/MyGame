package com.interfaceapp;

public class Toshiba implements Laptop {

    private int volume = 50;
    boolean is_power_on = false;

    @Override
    public void powerOn() {
        is_power_on = true;
        System.out.println("Laptop Toshiba Menyala");
    }

    @Override
    public void powerOff() {
        is_power_on = false;
        System.out.println("Laptop Toshiba Mati");
    }

    @Override
    public void volumeUp() {
        if (is_power_on) {
            volume += 10;
            System.out.println("Volume Toshiba: " + volume);
        }
    }

    @Override
    public void volumeDown() {
        if (is_power_on) {
            volume -= 10;
            System.out.println("Volume Toshiba: " + volume);
        }
    }
}