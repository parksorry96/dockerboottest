package com.bs.boot.boottest.common.token;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtTokenFilter extends GenericFilter {

    private final JWTTokenUtils tokenUtil;

    @Override
    public void doFilter(ServletRequest servletRequest,
                         ServletResponse servletResponse,
                         FilterChain filterChain) throws IOException, ServletException {
        //클라이언트가 전달한 token값을 확인하고 인증처리하는 로직을 구현
        //클라이언트는 requestheader에 token값을 전달 -> Authorization 키로 전달
        String token=((HttpServletRequest)servletRequest).getHeader("Authorization");
        if(token!=null && tokenUtil.validateToken(token)){
            //인증처리
            Authentication auth=tokenUtil.getAuthentication(token);
            //시큐리티인증처리
            SecurityContextHolder.getContext().setAuthentication(auth);
        }
        filterChain.doFilter(servletRequest,servletResponse);
    }
}
