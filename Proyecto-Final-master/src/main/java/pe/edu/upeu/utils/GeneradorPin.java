package pe.edu.upeu.utils;

import java.util.Random;

public class GeneradorPin {

    public static String generarPin() {

        Random random = new Random();

        return String.valueOf(
                100000 + random.nextInt(900000)
        );
    }
}