package com.teamweb.domain.enums;

import lombok.Getter;

@Getter
public enum ElementCategory {
    BREADBOARD("Breadboard"),
    SENSOR("Sensor"),
    MOTOR("Motor"),
    ARDUINO("Arduino");

    private final String name;

    ElementCategory(String name) {
        this.name = name;
    }
}
