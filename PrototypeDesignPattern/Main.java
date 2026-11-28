package DesignPatterns.PrototypeDesignPattern;

public class Main {
    public static void main(String[] args) {
        String[] skills = {"Swordsmanship", "Stealth", "First Aid"};
        Soldier originalSoldier = new Soldier("Infantry", 100, 50, skills);

        System.out.println("Original Soldier:");
        originalSoldier.displayInfo();

        Soldier clonedSoldier = originalSoldier.clone();
        clonedSoldier.setSkill(1, "Sniping");

        System.out.println("\nCloned Soldier after changing one skill:");
        clonedSoldier.displayInfo();

        System.out.println("\nOriginal Soldier after changing the clone:");
        originalSoldier.displayInfo();
    }
    
}
