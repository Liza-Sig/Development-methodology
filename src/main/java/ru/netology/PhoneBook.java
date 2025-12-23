package ru.netology;

import java.util.HashMap;
import java.util.Map;

public class PhoneBook {
    private Map<String, String> numberToName = new HashMap<>();
    private int contact = 0;

    public int add(String name, String phoneNumber){
        numberToName.put(phoneNumber, name);
        contact++;
        return contact;
    }

    public String findByNumber(String phoneNumber){
        return numberToName.get(phoneNumber);
    }
}