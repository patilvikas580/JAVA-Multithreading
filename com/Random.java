package com; 
public class Random {
    public double voltage() {
        double v=210 + (240 - 210) * Math.random();
        v = Math.round(v * 100.0) / 100.0; // Generate a random voltage between 210 and 240
        return v;
    }
    public double current(){
        double a=0.5 + (10 - 0.5) * Math.random();
        a = Math.round(a * 100.0) / 100.0; // Generate a random current between 0.5 and 10
        return a;
    }
}