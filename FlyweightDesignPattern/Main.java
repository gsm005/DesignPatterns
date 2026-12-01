package DesignPatterns.FlyweightDesignPattern;

public class Main {
    public static void main(String[] args){
        ILetter characterA = CharacterFactory.getCharacter('A', "Arial", 12);
        ILetter characterB = CharacterFactory.getCharacter('B', "Arial", 12);
        ILetter characterA2 = CharacterFactory.getCharacter('A', "Arial", 12);
        characterA.display(0, 0);
        characterB.display(0, 1);
        characterA2.display(0, 2);
        System.out.println("Character A and Character A2 are the same instance: " + (characterA == characterA2));
    }
}
