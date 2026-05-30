package ru.msu.digitalskills.model;

import java.io.Serializable;
import java.util.Objects;

public class CustomSkillId implements Serializable {
    private String code;
    private Integer level;
    public CustomSkillId() {}
    public CustomSkillId(String code, Integer level) { this.code = code; this.level = level; }
    public boolean equals(Object o) { if (this == o) return true; if (!(o instanceof CustomSkillId that)) return false; return Objects.equals(code, that.code) && Objects.equals(level, that.level); }
    public int hashCode() { return Objects.hash(code, level); }
}
