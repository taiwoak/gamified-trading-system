package com.trading.sanitizer;

import org.springframework.stereotype.Component;

@Component
public class InputSanitizer {

    public String trim(String value) {
        return value == null ? null : value.trim();
    }
}
