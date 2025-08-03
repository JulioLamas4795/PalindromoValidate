package com.julio.palindromeValidate.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.julio.palindromeValidate.service.PalindromeService;

@RestController
@RequestMapping("/api")
public class PalindromeController {

    @Autowired
    private PalindromeService palindromeService;

    @GetMapping("/is-palindrome")
    public ResponseEntity<String> isPalindrome(@RequestParam String input) {
        boolean result = palindromeService.validate(input);
        String message = result
                ? "La palabra es palíndroma"
                : "La palabra no es palíndroma";
        return ResponseEntity.ok(message);
    }
}

