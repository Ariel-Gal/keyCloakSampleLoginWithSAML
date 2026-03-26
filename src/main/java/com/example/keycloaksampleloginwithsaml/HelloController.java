package com.example.keycloaksampleloginwithsaml;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.saml2.provider.service.authentication.Saml2AuthenticatedPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String helloSaml(@AuthenticationPrincipal Saml2AuthenticatedPrincipal principal) {
        if (principal != null) {
            return "Hello, " + principal.getName() + "! Welcome to the SAML App.";
        }
        return "Hello, Guest!";
    }
}