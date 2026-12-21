package fr.stageflow;

import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
class SecurityConfig {
    @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
    @Bean UserDetailsService userDetailsService(UserRepository users){return username->users.findByUsername(username).map(u->org.springframework.security.core.userdetails.User.withUsername(u.username).password(u.password).roles(u.role.name()).build()).orElseThrow(()->new org.springframework.security.core.userdetails.UsernameNotFoundException(username));}
    @Bean SecurityFilterChain filterChain(HttpSecurity http)throws Exception{return http.authorizeHttpRequests(a->a.requestMatchers("/login","/css/**","/style.css").permitAll().anyRequest().authenticated()).formLogin(f->f.loginPage("/login").defaultSuccessUrl("/",true).permitAll()).httpBasic(b->{}).logout(l->l.logoutSuccessUrl("/login?logout")).build();}
}
