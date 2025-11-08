package edu.zoomanagementcs2026.entities;

public non-sealed class Penguin extends Aquatic{

    private float swimmingDepth;

    public Penguin(){

    }

    public void swim() {
        System.out.println("Penguin is swimming");
    }

    public Penguin(String family,String name,int age, boolean isMammal, String habitat, float swimmingDepth){
        super(family, name, age, isMammal, habitat);
        this.swimmingDepth = swimmingDepth;
    }

    public float getSwimmingDepth() {
        return swimmingDepth;
    }

    public void setSwimmingDepth(float swimmingDepth){
        this.swimmingDepth = swimmingDepth;
    }


}
