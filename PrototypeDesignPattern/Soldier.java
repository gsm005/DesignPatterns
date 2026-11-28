package DesignPatterns.PrototypeDesignPattern;

public class Soldier implements Prototype {
    
    private String type;
    private int health;
    private int armor;
    private String[] skills;

    public Soldier(String type, int health, int armor, String[] skills) {
        this.type = type;
        this.health = health;
        this.armor = armor;
        this.skills = skills == null ? null : skills.clone();
    }

    public void displayInfo() {
        System.out.println("Soldier Type: " + type);
        System.out.println("Health: " + health);
        System.out.println("Armor: " + armor);
        System.out.print("Skills: ");
        if (skills == null) {
            System.out.println();
            return;
        }
        for (String skill : skills) {
            System.out.print(skill + " ");
        }
        System.out.println();
    }

    public void setSkill(int index, String skill) {
        if (skills != null && index >= 0 && index < skills.length) {
            skills[index] = skill;
        }
    }

    @Override 
    public Soldier clone() {
        String[] clonedSkills = skills == null ? null : skills.clone();
        return new Soldier(type, health, armor, clonedSkills);
    }
}
