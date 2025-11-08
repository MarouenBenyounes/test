package edu.zoomanagementcs2026.tests;

import javax.crypto.Mac;

public class Camera extends Machine {
    public void start(){
        System.out.println("Camera started!");
    }
    public void snap(){
        System.out.println("picture taken...");
    }
}
