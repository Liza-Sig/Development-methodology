package ru.netology;

import java.util.HashMap;
import java.util.Map;

public class PhoneBook {
    private Map<String, String> numberToName = new HashMap<>();
    private Map<String, String> nameToNumber = new HashMap<>();
    private int contact = 0;

    public int add(String name, String phoneNumber){
        numberToName.put(phoneNumber, name);
        nameToNumber.put(name, phoneNumber);
        contact++;
        return contact;
    }

    public String findByNumber(String phoneNumber){
        return numberToName.get(phoneNumber);
    }

    public String findByName(String name){
        return nameToNumber.get(name);
    }
}