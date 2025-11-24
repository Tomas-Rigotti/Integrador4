package micro.example.gateway.config;

import jakarta.servlet.http.HttpServletResponse;
import micro.example.gateway.security.AuthorityConstant;
import micro.example.gateway.security.jwt.JwtFilter;
import micro.example.gateway.security.jwt.TokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
    public final TokenProvider tokenProvider;

    public SecurityConfig(TokenProvider tokenProvider){
        this.tokenProvider = tokenProvider;
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(final HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(s-> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(authz-> authz
                        .requestMatchers(HttpMethod.POST, "/usuarios").permitAll()
                        .requestMatchers(HttpMethod.POST, "/authenticate").permitAll()
                        .requestMatchers("/administrar/**").hasAuthority(AuthorityConstant._ADMIN)
                        .requestMatchers("/mantenimiento/**").hasAuthority(AuthorityConstant._MANTENIMIENTO)
                        .requestMatchers("/precios/**").hasAuthority(AuthorityConstant._ADMIN)
                        .requestMatchers("/viajes/**").hasAuthority(AuthorityConstant._ADMIN)
                        .requestMatchers("/pausa/agregar").hasAuthority(AuthorityConstant._USER)
                        .requestMatchers("/pausa/**").hasAuthority(AuthorityConstant._ADMIN)
                        .requestMatchers("/paradas/monopatinesCercanos/**").hasAuthority(AuthorityConstant._USER)
                        .requestMatchers("/paradas/**").hasAuthority(AuthorityConstant._ADMIN)
                        .requestMatchers(HttpMethod.GET, "/users/parada/monopatinesCercanos/").hasAuthority(AuthorityConstant._USER)
                        .requestMatchers("/cuentas/**").hasAuthority(AuthorityConstant._ADMIN)
                        .requestMatchers("/users/**").hasAuthority(AuthorityConstant._USER)
                        .anyRequest().authenticated()
                )
                .addFilterBefore(new JwtFilter(tokenProvider), UsernamePasswordAuthenticationFilter.class)
                .httpBasic(Customizer.withDefaults());
        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }




}
