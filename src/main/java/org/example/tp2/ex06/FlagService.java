package org.example.tp2.ex06;

import java.util.List;

public class FlagService {

    public List<Color> getFlagColors(Nationality nationality) {
        return nationality.getColors();
    }
}