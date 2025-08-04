package com.bs.boot.boottest.common;

import lombok.Getter;
import lombok.ToString;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.regex.Pattern;

@Getter
@ToString
@ConfigurationProperties("app.bs")
public class AppProperties {
    private final String name;
    private final String ip;
    private final int port;

    private final AppSecurity security;

    public AppProperties(String name, String ip, int port,
                         AppSecurity security) {
        this.name = name;
        String reg="^(25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9]?[0-9])\\.(25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9]?[0-9])\\.(25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9]?[0-9])\\.(25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9]?[0-9])$";

        if(!Pattern.matches(reg,ip)){
            throw new IllegalArgumentException("아이주소형식이 아닙니다!");
        }
        this.ip = ip;
        if(!(0<=port&&port<=65535)){
            throw new IllegalArgumentException("포트범위를 벗어납니다!");
        }
        this.port = port;
        this.security = security;
    }
}
