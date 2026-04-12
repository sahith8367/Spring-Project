package com.rest.web.service.restful_web_service.Example;

import io.swagger.v3.oas.models.headers.Header;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VersioningController {
    @GetMapping("/v1/person")
    public PersonV1 getFirstVersionOfPerson(){
        return new PersonV1("Sahith");
    }
    @GetMapping("/v2/person")
    public PersonV2 getSecondVersionOfPerson(){
        return new PersonV2(new Name("Chintala","Sahith"));
    }
    @GetMapping(path = "/person",params = "version=1")
    public PersonV1 getFirstVersionOfPersonParameter1(){
        return new PersonV1("Sahith");
    }
    @GetMapping(path="/person" , params =  "version=2")
    public PersonV2 getSecondVersionOfPersonParameter1(){
        return new PersonV2(new Name("Chintala","Sahith"));
    }
    @GetMapping(path="/person/header", headers = "X-API-VERSION=1")
    public PersonV1 getFirstVersionOfPersonHeader1(){
        return new PersonV1("Sahith");
    }
    @GetMapping(path="/person/header" , headers = "X-API-VERSION=2")
    public PersonV2 getSecondVersionOfPersonHeader1(){
        return new PersonV2(new Name("Chintala","Sahith"));
    }
    @GetMapping(path = "/person/accept" ,produces = "application/vnd.company.app-v1+json")
    public PersonV1 getFirstVersionofAcceptHeader1(){
        return new PersonV1("Sahith");
    }
    @GetMapping(path = "/person/accept" ,produces = "application/vnd.company.app-v2+json")
    public PersonV2 getFirstVersionofAcceptHeader2(){
        return new PersonV2(new Name("Chintala","Sahith"));
    }
}
