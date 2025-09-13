package ru.boardworld.auth_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.boardworld.auth_service.service.AuthenticatedUserService;
import ru.boardworld.commons.web.security.config.HttpSecurityCustomizer;
import ru.boardworld.commons.web.security.config.properties.AuthProperties;
import ru.boardworld.commons.web.security.service.JwtCreator;
import ru.boardworld.commons.web.security.service.PrivateKeyLoader;
import ru.boardworld.commons.web.security.service.impl.DefaultJwtCreator;

@Configuration
public class BeanConfiguration {
    @Bean
    public JwtCreator jwtCreator(PrivateKeyLoader privateKeyLoader, AuthProperties authProperties) {
        return new DefaultJwtCreator(privateKeyLoader, authProperties);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationProvider daoAuthenticationProvider(AuthenticatedUserService userService) {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public HttpSecurityCustomizer customizer(AuthenticationProvider daoAuthenticationProvider) {
        return http -> http.authenticationProvider(daoAuthenticationProvider);
    }
}
