package org.acme.quarkussocial.rest.Request;

import lombok.Data;

@Data
public class CreateUserRequest {

    private String name;
    private Integer age;
}
