package com.interfaceapp;

public class MacBook implements Laptop {

    private int volume = 50;
    boolean is_power_on = false;

    @Override
    public void powerOn() {
        is_power_on = true;
        System.out.println("MacBook Menyala");
    }

    @Override
    public void powerOff() {
        is_power_on = false;
        System.out.println("MacBook Mati");
    }

    @Override
    public void volumeUp() {
        if (is_power_on) {
            volume += 10;
            System.out.println("Volume MacBook: " + volume);
        }
    }

    @Override
    public void volumeDown() {
        if (is_power_on) {
            volume -= 10;
            System.out.println("Volume MacBook: " + volume);
        }
    }
}