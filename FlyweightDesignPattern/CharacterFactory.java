package DesignPatterns.FlyweightDesignPattern;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class CharacterFactory {
    private static final Map<CharacterKey,ILetter> characterCache=new ConcurrentHashMap<>();

    static ILetter getCharacter(char character,String font,int size){
        
        CharacterKey cacheKey=new CharacterKey(character, font, size);
        return characterCache.computeIfAbsent(cacheKey, key -> new DocumentCharacter(character,font,size));
    }
    // Record is special type of class in Java used to model immutable data.
    private record  CharacterKey(char character, String font, int size) {}

}
