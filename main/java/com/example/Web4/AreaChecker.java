package com.example.Web4;

import org.springframework.stereotype.Service;

@Service
public class AreaChecker {
    public boolean checkArea(float x, float y, float r) {
        if (x >= 0.0 && y >= 0.0) {
            return (x <= r) && (y <= r / 2);
        }
        else if (x >= 0.0 && y < 0.0) {
            return y >= x - 1;
        }
        else if (x < 0.0 && y >= 0.0) {
            return x * x + y * y <= r;
        }
        else if (x < 0.0 && y < 0.0) {
            return -x <= 2.0 * y + r;
        }
        return false;
    }
}
