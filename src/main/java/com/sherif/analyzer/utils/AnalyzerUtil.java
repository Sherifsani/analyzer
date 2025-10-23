package com.sherif.analyzer.utils;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;

public class AnalyzerUtil {

    public static boolean checkPalindrome(String string){
        String smallString = string.toLowerCase();
        int left = 0;
        int right = smallString.length() - 1;
        while(left <= right){
            if(smallString.charAt(left) != smallString.charAt(right)){
                return false;
            }
            left += 1;
            right -= 1;
        }
        return true;
    }

    public static int countUniqueCharacters(String string){
        return (int) string.toLowerCase().chars().distinct().count();
    }

    public static int countWords(String string){
        if (string.isEmpty() || string.trim().isEmpty()) return 0;
        return string.split("\\W+").length;
    }

    public static String getSHA256Hash(String string){
        if(string == null) string = "";
        try{
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(string.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for(byte b: hash){
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 algorithm not available", e);
        }
    }

    public static Map<Character, Integer> getCharacterFrequency(String input){
        Map<Character, Integer> map = new HashMap<>();
        for(char c: input.toLowerCase().toCharArray()){
            if(map.containsKey(c)){
                map.put((c), map.get(c) + 1);
            }else{
                map.put(c, 1);
            }
        }
        return map;
    }
}
