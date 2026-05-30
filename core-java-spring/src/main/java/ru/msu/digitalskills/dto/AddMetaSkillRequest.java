package ru.msu.digitalskills.dto;

import java.util.List;

public record AddMetaSkillRequest(String code, String name, String description, List<Component> components) {
    public record Component(String componentCode, String componentType, Integer componentLevel) {}
}
