package com.mario.usuarios.utils;

import java.util.regex.Pattern;

public class ValidateStringWithRegEx {
    public static boolean validateStringWithRegEx(String string, String regEx){
        if (string == null) {
            return false;
        }

        return Pattern.compile(regEx)
                .matcher(string)
                .matches();
    }
}
