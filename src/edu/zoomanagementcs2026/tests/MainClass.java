package edu.zoomanagementcs2026.tests;

import edu.zoomanagementcs2026.entities.*;

public class MainClass {

    public static void main(String [] args){
        //DES INSTANCES --- INSTANCIATION
        Animal titi = new Animal();
        System.out.println("Family: "+titi.getFamily());
        System.out.println("Name: "+titi.getName());
        System.out.println("Age: "+titi.getAge());
        System.out.println("IsMammal: "+titi.isIsMammal());

        Animal foufou = new Animal("Carnivore",2);
        System.out.println("===> "+foufou.getName());

        Animal toutou = new Animal("Omnivore","toutou",3,true);
        toutou.setName("MyToutou");

        Zoo friguia = new Zoo("Friguia","Sousse",25);

        Animal myCat = new Animal("Carnivore","kitty",2,true);
        //friguia.animals[0] = toutou;
        //friguia.animals[1] = titi;
        //friguia.animals[2] = myCat;

        friguia.getAnimals()[0] = toutou;
        friguia.getAnimals()[1] = titi;
        friguia.getAnimals()[2] = myCat;

        friguia.displayZoo();

        System.out.println(myCat.toString());
        System.out.println(myCat);
        System.out.println("_-_-_-_-_-_-_--_-");
        System.out.println(friguia);

        Animal pablo = new Animal("rod" , "Pablo" ,3 , false );
        Animal holga = new Animal("rod" , "holga" ,2 , true );

        friguia.addAnimal(pablo);
        friguia.addAnimal(holga);
        System.out.println(friguia.searchAnimal(pablo));

        System.out.println(friguia.isZooFull());
        Zoo belvedere = new Zoo("Belvedere","Tunis",20);
        Zoo choix = new Zoo("Belvedere","Tunis",20);
        System.out.println(Zoo.comparerZoo(friguia,belvedere));

      //  Aquatic tortue = new Aquatic("Herbivore","tt",2,false,"Mer");
        Dolphin dolphin1 = new Dolphin("Carnivore","Dophy",4,true,"Pacifique",4.7f);
        Penguin penguin1 = new Penguin("Carnivore","peng",2,true,"Canada",3.9f);
       // friguia.addAquaticAnimal(tortue);
        friguia.addAquaticAnimal(dolphin1);
        friguia.addAquaticAnimal(penguin1);
        System.out.println(friguia.getNbAquaticAnimals());
        friguia.displaySwim();

        Aquatic ac = new Penguin("Herbivore","Penguin1",5,true,"Tunisie",5.8f);
        Aquatic ab = new Penguin("Herbivore","Penguin1",5,true,"Tunisie",5.8f);
        System.out.println(ac instanceof Aquatic);
        System.out.println(ac instanceof Penguin);
        System.out.println(ac instanceof Dolphin);

        System.out.println(ac.equals(ab));
       // System.out.println(ac.getClass());


    }
}
