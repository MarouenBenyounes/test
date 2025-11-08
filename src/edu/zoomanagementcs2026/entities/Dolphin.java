package edu.zoomanagementcs2026.entities;

public final class Dolphin extends Aquatic{
    private float swimmingSpeed;


    public Dolphin(){

    }

    public Dolphin(String family,String name,int age, boolean isMammal, String habitat,float swimmingSpeed){
        super(family, name, age, isMammal, habitat);
        this.swimmingSpeed = swimmingSpeed;
    }

    public float getSwimmingSpeed() {
        return swimmingSpeed;
    }

    public void setSwimmingSpeed(float swimmingSpeed){
        this.swimmingSpeed = swimmingSpeed;
    }

    public String toString(){
        return super.toString()+" ,Swimming speed:"+swimmingSpeed;
    }

    public void swim(){
        System.out.println("This dolphin is swimming.");
    }
    protected final void eat(){
        System.out.println("Dolphin eat");
    }
    public void travel(String destination){
        System.out.println("Destination:"+ destination);
    }

    public void travel(int x ,String destination){
        System.out.println("Destination:"+ destination);
    }
    public void travel(float x ,String destination){
        System.out.println("Destination:"+ destination);
    }

    public void travel(String destination, float x){
        System.out.println("Destination:"+ destination);
    }

        public boolean equals(Object obj){
         if(this == obj)
             return true;
         if(obj instanceof Dolphin pp){
             return (this.age == pp.age && this.habitat.equals(pp.habitat));
         }
         return false;
        }

        @Override
        public void jump(int x, String y){
        System.out.println("Dolpin is jumping");
        }

        public void jump(String y, int x){
            System.out.println("Dolpin is jumping2");
        }

        public void jump(int x){
            System.out.println("Dolpin is jumping3");
        }

        public void jump(float z){
        System.out.println("Dolpin is jumping4");
        }

        /*
        public int jump(int z,String d){
        return 5;
        }
         */

    protected void run(){
        System.out.println("Dolphing is running");
    }
}
