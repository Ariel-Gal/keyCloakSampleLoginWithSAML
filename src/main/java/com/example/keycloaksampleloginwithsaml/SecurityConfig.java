package com.example.keycloaksampleloginwithsaml;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.saml2.provider.service.registration.InMemoryRelyingPartyRegistrationRepository;
import org.springframework.security.saml2.provider.service.registration.RelyingPartyRegistration;
import org.springframework.security.saml2.provider.service.registration.RelyingPartyRegistrationRepository;
import org.springframework.security.saml2.provider.service.registration.RelyingPartyRegistrations;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public RelyingPartyRegistrationRepository relyingPartyRegistrationRepository() {
        // טעינת ההגדרות מה-Metadata של Keycloak
        RelyingPartyRegistration registration = RelyingPartyRegistrations
                .fromMetadataLocation("http://localhost:8082/realms/my-realm/protocol/saml/descriptor")
                .registrationId("keycloak")
                .entityId("saml-frontend-app")
                // בגרסה 7 משתמשים ב-assertingPartyMetadata
                .assertingPartyMetadata(party -> party
                        .wantAuthnRequestsSigned(false) // ביטול דרישת החתימה באופן אקטיבי
                )
                .build();

        return new InMemoryRelyingPartyRegistrationRepository(registration);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize
                        .anyRequest().authenticated()
                )
                .saml2Login(withDefaults()); // שימוש בהגדרות ה-Repository שיצרנו למעלה

        return http.build();
    }
}