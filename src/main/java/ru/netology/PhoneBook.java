package ru.netology;

public class PhoneBook {
    private int contact = 0;

    public int add(String name, String phoneNumber){
        contact++;
        return contact;
    }

    public String findByNumber(String phoneNumber){
        return null;
    }
}
