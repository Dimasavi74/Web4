package com.example.Web4;

import org.springframework.stereotype.Service;

@Service
public class Validator {
    public static boolean validate(float x, float y, float r) {
        return ((x >= -3) && (x <= 5)) && ((y >= -3) && (y <= 3)) && ((r >= 0) && (r <= 5));
    }
}