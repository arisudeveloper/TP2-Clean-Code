package org.example.tp2.ex06;

public class Main {
    public static void main(String[] args) {
        FlagService service = new FlagService();

        System.out.println(service.getFlagColors(Nationality.FRENCH));
        System.out.println(service.getFlagColors(Nationality.GERMAN));
        System.out.println(service.getFlagColors(Nationality.UNCLASSIFIED));
    }
}