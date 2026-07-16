package homework;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PhoneBook {
    private final Map<String, List<String>> phoneBook = new HashMap<>();

    public void add(String surname, String phoneNumber) {
        phoneBook.computeIfAbsent(surname, k -> new ArrayList<>()).add(phoneNumber);
    }

    public void print(String surname) {
        List<String> phones = phoneBook.get(surname);
        if (phones == null || phones.isEmpty()) {
            System.out.println("По фамилии " + surname + " телефоны не найдены");
        } else {
            System.out.println("Телефоны " + surname + ": " + phones);
        }
    }
}