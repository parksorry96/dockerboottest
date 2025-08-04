#!/bin/bash

# 환경변수 파일이 있으면 로드
if [ -f .env ]; then
    export $(cat .env | grep -v '^#' | xargs)
fi

# Maven Wrapper 실행
./mvnw spring-boot:run