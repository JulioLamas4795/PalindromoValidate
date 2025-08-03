package com.julio.palindromeValidate.service.impl;

import org.springframework.stereotype.Service;
import com.julio.palindromeValidate.service.PalindromeService;

@Service
public class PalindromeServiceImpl implements PalindromeService {
    public boolean validate(String input) {
        String sanitized = input.toLowerCase().replaceAll("[^a-z0-9]", "");
        String reversed = new StringBuilder(sanitized).reverse().toString();
        return sanitized.equals(reversed);
    }
}
