package com.mastercard.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


enum CharacterCategory {
    LOWER_CASE,
    UPPER_CASE,
    DIGIT,
    OTHER
}

public class GroupCharacters {
    public static void main(String[] args) {

        List<Character> charList = Arrays.asList('a', 'B', 'Z', 'z', '1', '4', '#', '!', '@');


        Map<CharacterCategory, List<Character>> characterCategoryListMap = charList.stream().collect(Collectors.groupingBy(GroupCharacters::getCharacterCategory));
        System.out.println(characterCategoryListMap);
    }

    private static CharacterCategory getCharacterCategory(Character value) {
        if (Character.isUpperCase(value)) return CharacterCategory.UPPER_CASE;
        if (Character.isLowerCase(value)) return CharacterCategory.LOWER_CASE;
        if (Character.isDigit(value)) return CharacterCategory.DIGIT;
        else return CharacterCategory.OTHER;
    }
}
