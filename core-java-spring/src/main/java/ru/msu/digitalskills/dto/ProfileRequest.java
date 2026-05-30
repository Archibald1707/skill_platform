package ru.msu.digitalskills.dto;

import java.util.List;

public record ProfileRequest(String newCode, String newName, String newScope, List<SkillOperand> operands) {
    public record SkillOperand(String code, Integer level, String type) {}
}
