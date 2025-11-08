package edu.zoomanagementcs2026.entities;
public class Zoo {
    private String name;
    private String city;
    public final int NB_CAGES = 25;
    private int nbAnimaux;
    private int nbAquaticAnimals;
    private Animal[] animals;

    private Aquatic[] aquaticAnimals = new Aquatic[10];

    public Zoo() {
        this.animals = new Animal[25];
    }

    public Zoo(String name, String city, int nbCages) {
        this.name = name;
        this.city = city;
        if (nbCages <= 25) {
            //this.nbCages = nbCages;
            this.animals = new Animal[NB_CAGES];
        } else
            this.animals = new Animal[25];
    }


    public void displayZoo() {
        System.out.println("Nom:" + name + ", City:" + city + ", nb cages:" + NB_CAGES);
        for (int i = 0; i < NB_CAGES; i++) {
            if (animals[i] != null)
                System.out.println(animals[i].getName() + " - " + animals[i].getAge());
        }
    }

    public String toString() {
        String ch1 = "", ch2 = "";
        ch1 = "Nom:" + name + ", City:" + city + ", nb cages:" + NB_CAGES + "\n";
        for (int i = 0; i < animals.length; i++) {
            if (animals[i] != null)
                ch2 = ch2 + animals[i].toString() + "\n";
        }
        return ch1 + ch2;
    }

    public boolean addAnimal(Animal animal) {
        if (searchAnimal(animal) == -1) {
            if (!isZooFull()) {
                animals[nbAnimaux] = animal;
                nbAnimaux++;
                System.out.println("L'animal " + animal.getName() + " est ajouté.");
                return true;
            } else {
                System.out.println("Zoo plein!");
                return false;
            }
        } else {
            System.out.println("Animal déja existant!");
            return false;
        }
    }

    public int searchAnimal(Animal animal) {
        for (int i = 0; i < nbAnimaux; i++) {
            if (animals[i].getName().equals(animal.getName()) == true) {
                return i;
            }
        }
        return -1;
    }

    public boolean removeAnimal(Animal animal) {
        int pos = searchAnimal(animal);
        if (pos != -1) {
            for (int j = pos; j < nbAnimaux - 1; j++) {
                animals[j] = animals[j + 1];
            }
            animals[nbAnimaux - 1] = null;
            nbAnimaux--;
            return true;
        }
        return false;
    }

    public boolean isZooFull() {
        /*
        if(nbAnimaux < NB_CAGES)
            return false;
        else return true;

         */
        return (nbAnimaux == NB_CAGES);
    }

    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        if (z1.nbAnimaux > z2.nbAnimaux)
            return z1;

        if (z1.nbAnimaux < z2.nbAnimaux)
            return z2;

        Zoo defaultZoo = new Zoo();
        return defaultZoo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (!name.isEmpty())
            this.name = name;
        else {
            System.out.println("Le nom ne doit pas être vide");
            this.name = "defaultZoo";
        }
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getNbAnimaux() {
        return nbAnimaux;
    }

    public void setNbAnimaux(int nbAnimaux) {
        this.nbAnimaux = nbAnimaux;
    }

    public Animal[] getAnimals() {
        return animals;
    }

    public void setAnimals(Animal[] animals) {
        this.animals = animals;
    }

    public void addAquaticAnimal(Aquatic aquatic) {
        if (nbAquaticAnimals < aquaticAnimals.length) {
            aquaticAnimals[nbAquaticAnimals] = aquatic;
            nbAquaticAnimals++;
        } else
            System.out.println("Le tableau aquatics est plein!");
    }


    public int getNbAquaticAnimals() {
        return nbAquaticAnimals;
    }

    public void displaySwim() {
        for (int i = 0; i < nbAquaticAnimals; i++) {
            aquaticAnimals[i].swim();
        }
    }

    public float maxPenguinSwimmingDepth() {
        float max = 0;
        for (int i = 0; i < nbAquaticAnimals; i++) {
            if (aquaticAnimals[i] instanceof Penguin png) {
                if (png.getSwimmingDepth() > max) {
                    max = png.getSwimmingDepth();
                }
            }
        }
        return max;
    }


}
