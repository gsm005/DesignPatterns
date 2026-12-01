package DesignPatterns.FlyweightDesignPattern;

public class DocumentCharacter implements ILetter {
    private final char character;
    private final String font;
    private final int size;

    public DocumentCharacter(char character, String font, int size){
        this.character = character;
        this.font = font;
        this.size = size;
    }

    @Override
    public void display(int row, int column) {
        System.out.println("Character: " + character + ", Font: " + font + ", Size: " + size + ", Row: " + row + ", Column: " + column);
    }
}
