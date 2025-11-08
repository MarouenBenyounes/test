package edu.zoomanagementcs2026.entities;


public sealed abstract class Aquatic extends Animal permits Dolphin,Penguin {
    protected String habitat;

   public Aquatic(){
      super(); //Noyau - cercle rouge - constructeur par défaut de la classe mère
   }

   /*
   public Aquatic(String family,String name,int age, boolean isMammal, String habitat ){
       super(family,name,age,isMammal);
       this.habitat = habitat;
   }

    */

    public Aquatic(String family,String name,int age, boolean isMammal, String habitat ){
        super();
        this.family = family;
        this.name = name;
        this.age = age;
        this.isMammal = isMammal;
        this.habitat=habitat;
    }

    public String getHabitat(){
        return habitat;
    }

    public void setHabitat(String habitat){
        this.habitat = habitat;
    }

    public String toString(){
      return super.toString()+", habitat:"+habitat;
    }



    protected  void eat(){
        System.out.println("Animal eat");
    }


    public void methode(String y,int X, float z) {
        //super.methode(X, y, z);
        System.out.println("dfg");
    }
    public void methode(int X, float z) {
        System.out.println("ABC");
    }

    public void jump(int x, String y){
        System.out.println("Aquatic is jumping");
    }

   protected void run(){
        System.out.println("Aquatic is running");
    }

    public abstract void swim();

    public boolean equals(Object obj){
        if(obj == null){
            return false;
        }
        if(this.getClass() != obj.getClass())
        return false;
        Aquatic ac = (Aquatic) obj;
        return (this.habitat.equals(ac.getHabitat()) && this.age== ac.getAge());

    }
}
