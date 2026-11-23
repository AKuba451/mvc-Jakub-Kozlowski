package pl.merito.rankinggry.controller.model;

import java.time.Year;
import java.util.HashMap;
import java.util.Map;

public final class GameValidator {

    private GameValidator() { }

    public static Map<String, String> validate(String title, String producerId, String year) {
        Map<String, String> errors = new HashMap<>();
        if (title == null || title.isBlank()) {
            errors.put("title", "Tytuł gry jest wymagany !");
        }
        if (producerId == null || producerId.isBlank()) {
            errors.put("producerId", "Wybierz poprawnego producenta gry !");
        }
        try {
            int y = Integer.parseInt(year);
            if (y <1900 || y > Year.now().getValue()){
                errors.put("year", "Nieprawidłowy rok wydania gry !");
            }
        } catch (NumberFormatException e) {
            errors.put("year", "Rok wydania gry musi być liczbą !");
        }
        return errors;
    }
}