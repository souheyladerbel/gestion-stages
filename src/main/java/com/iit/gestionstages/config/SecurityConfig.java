package com.iit.gestionstages.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(securedEnabled = true)
public class SecurityConfig {

    // mots de passe en clair dans la base (pour le projet universitaire uniquement)
    @Bean
    @SuppressWarnings("deprecation")
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    // authentification a partir de la base de donnees (table utilisateur + utilisateur_roles)
    @Autowired
    public void globalConfig(AuthenticationManagerBuilder auth, DataSource dataSource) throws Exception {
        auth.jdbcAuthentication()
            .dataSource(dataSource)
            .usersByUsernameQuery(
                "select username, password, actif from utilisateur where username = ?")
            .authoritiesByUsernameQuery(
                "select u.username, ur.roles_role from utilisateur u "
                + "join utilisateur_roles ur on u.id = ur.utilisateur_id "
                + "where u.username = ?")
            .rolePrefix("ROLE_");
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // l'API REST (conteneur CSR) est accessible sans session + sans CSRF (testable avec ARC/Postman)
            .csrf(csrf -> csrf.ignoringRequestMatchers("/api/**"))
            .authorizeHttpRequests(auth -> auth
                // ressources publiques
                .requestMatchers("/login", "/css/**", "/js/**").permitAll()
                // API REST (mode CSR) ouverte
                .requestMatchers("/api/**").permitAll()
                // acces par role
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .requestMatchers("/enseignant/**").hasRole("ENSEIGNANT")
                .requestMatchers("/etudiant/**").hasRole("ETUDIANT")
                // tout le reste exige une authentification
                .anyRequest().authenticated())
            // page de connexion personnalisee + redirection vers l'accueil
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/", true)
                .permitAll())
            // deconnexion
            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll());
        return http.build();
    }
}
