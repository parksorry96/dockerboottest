package com.bs.boot.boottest.common.token;

import com.bs.boot.boottest.member.model.dao.MemberRepository;
import com.bs.boot.boottest.member.model.dto.MemberDTO;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.time.Duration;
import java.util.Date;
import java.util.Map;

@RequiredArgsConstructor
@Component
@Slf4j
public class JWTTokenUtils {
//    @Value("${token.issuer}")
    private String issuer="bslove";
    private final SecretKey key=Jwts.SIG.HS512.key().build();
    private final MemberRepository memberRepository;

    //1. 토큰을 생성하는 메소드
    public String generateToken(MemberDTO memberDTO){
        //토큰 유효기간을 설정
        return createToken(memberDTO, Duration.ofSeconds(20));
    }

    private String createToken(MemberDTO memberDTO,Duration duration){
        Date limit=new Date(new Date().getTime()+duration.toMillis());
        return Jwts.builder()
                .subject(memberDTO.getUserId())//간단한 주요정보
                .issuer(this.issuer)//발급자정보
                .signWith(key)//토큰생성키
                .expiration(limit)//유효기간
                .claims(Map.of("email",memberDTO.getEmail(),
                        "name",memberDTO.getName()))//추가 사용자 정보를 저장
                .compact();//생성하기
    }

    //2. 토큰으로 인증처리하는 메소드
    public Authentication getAuthentication(String token){
        Claims payload=parseToken(token);
        String userId=payload.getSubject();
        //저장된 다른 claim가져오기
        String email=payload.get("email",String.class);

        //DB에서 아이디확인
        MemberDTO memberDTO=memberRepository.findById(userId)
                .orElseThrow(()->{
            throw new BadCredentialsException("인증실패");
        }).convert();

        return new UsernamePasswordAuthenticationToken(memberDTO,
                memberDTO.getPassword(),memberDTO.getAuthorities());
    }

    public boolean validateToken(String token){
        try{
            //검증처리
            //서명검증, 만료검증, 문법(JWT구조에 맞는지)
            // 검증실패하면 -> SignatureException, ExpiredJwtException발생
            Jwts.parser().verifyWith(key).build()
                    .parseSignedClaims(token);
            return true;
        }catch(Exception e){
            return false;
        }
    }


    private Claims parseToken(String token){
        return Jwts.parser().verifyWith(key).build()
                .parseSignedClaims(token).getPayload();
    }

}
