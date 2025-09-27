package com.example.demo.Service;

import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class DemoService {

    public String processString(String stringValue) {

        // For strings with exactly 2 characters, return an empty string
        if(stringValue.length() == 2) {
            return "";
        }

        if(isInValidString(stringValue)) {
            return stringValue;
        }

        // For strings with 3 or more characters, remove the first and last character
            char[] chunks = stringValue.toCharArray();
            int length = chunks.length;
            char[] newArray = new char[length];
            for(int i = 1; i<length-1; i++) {
                newArray[i - 1] = chunks[i];
            }
            return new String(Arrays.copyOf(newArray, length-2));
    }

    private boolean isInValidString(String value) {
        return value.matches(".*[^a-zA-Z0-9].*");
    }
}
