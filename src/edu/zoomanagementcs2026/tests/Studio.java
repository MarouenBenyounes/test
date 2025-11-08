package edu.zoomanagementcs2026.tests;

public class Studio {

    public static void main(String[] args){

        Machine m1 = new Machine();
        Camera c1 = new Camera();
     //   m1.start();
     //   c1.start();

        //////UPCASTING
        Machine m2 = new Machine();
        Camera c2 = new Camera();
        m2 = c2; // m2 = new Camera();
        m2.start();

        ////DOWNCASTING
        Machine m3 = new Camera();
        Camera c3 = new Camera();
        c3 = (Camera) m3;
        c3.start();

        ///DOWNCASTING NON PERMIS
        Machine m4 = new Machine();
        Camera c4 = new Camera();
      //  c4 = (Camera) m4;
      //  c4.start();


        /// SURCLASSEMENT & SUBSTITUTION
        Machine m5 = new Camera();
        ((Camera)m5).snap();
    }
}
