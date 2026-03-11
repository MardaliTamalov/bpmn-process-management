package com.example.bpmnprocessmanagement.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Override
    protected void configure(HttpSecurity http) throws Exception {

        http
                .csrf().disable()                // отключаем CSRF для POST-запросов
                .authorizeRequests()
                .antMatchers("/h2-console/**").permitAll() // разрешаем H2
                .antMatchers("/api/**").permitAll()       // разрешаем все API
                .anyRequest().permitAll()                 // разрешаем всё остальное
                .and()
                .headers().frameOptions().disable();          // чтобы H2 работало
    }

    // configure(AuthenticationManagerBuilder auth) больше не нужен, можно удалить
}