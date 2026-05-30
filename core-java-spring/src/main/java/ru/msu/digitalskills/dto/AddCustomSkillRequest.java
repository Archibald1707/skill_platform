package ru.msu.digitalskills.dto;

public record AddCustomSkillRequest(String code, Integer level, String name, String scope, String levelDescription) {}
