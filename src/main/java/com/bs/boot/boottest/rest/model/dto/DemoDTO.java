package com.bs.boot.boottest.rest.model.dto;

import com.bs.boot.boottest.rest.model.entity.DemoEntity;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@AllArgsConstructor@NoArgsConstructor@Builder
@JsonIdentityInfo(generator = ObjectIdGenerators.IntSequenceGenerator.class )
public class DemoDTO {
    private Integer devNo;
    @Min(value=8, message="개발자는 8세 이상")
    private Integer devAge;
    @Email(message="이메일 형식이 아닙니다.")
    private String devEmail;
    private String devGender;
    private String[] devLang;
    @Size(min=2, message = "이름은 두글자 이상")
    private String devName;

    public DemoEntity convert(){
        return DemoEntity.builder()
                .devName(devName)
                .devAge(devAge)
                .devEamil(devEmail)
                .devGender(devGender)
                .devLang(devLang!=null?
                        String.join(",", devLang):
                        null)
                .build();
    }

}
