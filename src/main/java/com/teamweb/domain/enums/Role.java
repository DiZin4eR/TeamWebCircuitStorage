package com.teamweb.domain.enums;

import lombok.Getter;

@Getter
public enum Role {
    STUDENT("STUDENT"),
    ADMIN("ADMIN");

    private final String name;

    Role(String name) {
        this.name = name;
    }
}
