package com.college.server_2027_year_b.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.nio.charset.StandardCharsets;

public class PasswordUtils {

    private static final BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder(12);

    public static String hashPassword(String password) {
        return encoder.encode(password);
    }

    public static boolean checkPassword(String password,
                                        String hashedPassword) {
        if (password == null || hashedPassword == null ||
                password.getBytes(StandardCharsets.UTF_8).length > 72) {
            return false;
        }

        return encoder.matches(password, hashedPassword);
    }
}