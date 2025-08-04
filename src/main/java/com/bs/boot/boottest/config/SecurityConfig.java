package com.bs.boot.boottest.config;

import com.bs.boot.boottest.common.token.JwtTokenFilter;
import com.bs.boot.boottest.member.model.dao.MemberRepository;
import com.bs.boot.boottest.security.AuthenticationDBProvider;
import com.bs.boot.boottest.security.MyAccessDenied;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsUtils;

@Configuration
@RequiredArgsConstructor
@EnableWebSecurity
public class SecurityConfig {

    private final AuthenticationDBProvider dbProvider;
    private final JwtTokenFilter tokenFilter;

//    @Bean
//    BCryptPasswordEncoder bCryptPasswordEncoder() {
//        return new BCryptPasswordEncoder();
//    }


    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        return http
                .csrf(web->web.disable())
                .formLogin(formLogin->{
                    formLogin
                            .loginProcessingUrl("/login.do")
                            .successForwardUrl("/success.do")
                            .failureForwardUrl("/fail.do");
                })
                .logout(logout->{
                    logout
                            .logoutUrl("/logout.do");
                })
                .cors(cors->{

                })
                .authorizeHttpRequests(authorize->{
                    authorize
                            .requestMatchers(CorsUtils::isPreFlightRequest).permitAll()
                            .requestMatchers("/resources/**").permitAll()
                            .requestMatchers("/admin/**").hasAnyRole("ADMIN")
//                            .requestMatchers("/demos").permitAll()
//                            .requestMatchers("/demos/**").permitAll()
                            .requestMatchers("/auth/login.do").permitAll()
                            .requestMatchers("/**").permitAll();
                           // .anyRequest().authenticated();
                })
                .authenticationProvider(dbProvider)
                //권한이 부족한 사용자가 접근했을때 처리하는 구문
                .exceptionHandling(handle->{
                    handle.accessDeniedHandler(new MyAccessDenied());
                })
                .addFilterBefore(tokenFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

}
