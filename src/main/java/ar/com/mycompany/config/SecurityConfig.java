package ar.com.mycompany.config;

import ar.com.mycompany.security.JpaUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // BCrypt para encriptar contraseñas
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Provider que usa tu UserDetailsService (busca Usuarios en DB)
    @Bean
    public DaoAuthenticationProvider daoAuthProvider(JpaUserDetailsService userDetailsService,
                                                     PasswordEncoder encoder) {
        DaoAuthenticationProvider p = new DaoAuthenticationProvider();
        p.setUserDetailsService(userDetailsService);
        p.setPasswordEncoder(encoder);
        return p;
    }

    // Reglas de seguridad + login/logout
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http,
                                           DaoAuthenticationProvider authProvider) throws Exception {
        http
                .authenticationProvider(authProvider)
                .authorizeHttpRequests(auth -> auth
                        // estáticos y login públicos
                        .requestMatchers("/css/**","/js/**","/img/**","/webjars/**").permitAll()
                        .requestMatchers("/login","/error").permitAll()
                        // TODO: ajustá permisos por rol si querés algo más fino
                        .requestMatchers("/usuarios/**","/roles/**").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")                 // tu plantilla login.html
                        .loginProcessingUrl("/login")        // POST del form
                        .defaultSuccessUrl("/", true)        // al loguear, va al home
                        .failureUrl("/login?error")          // si falla
                        .permitAll()
                )
                .logout(lo -> lo
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                );

        return http.build();
    }
}
