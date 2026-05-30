package ru.msu.digitalskills.model;

import jakarta.persistence.*;

@Entity
@IdClass(CustomSkillId.class)
@Table(name = "custom_skill")
public class CustomSkill {
    @Id private String code;
    @Id private Integer level;
    private String name;
    @Column(columnDefinition = "TEXT") private String scope;
    @Column(name = "level_description", columnDefinition = "TEXT") private String levelDescription;
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public Integer getLevel() { return level; }
    public void setLevel(Integer level) { this.level = level; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getScope() { return scope; }
    public void setScope(String scope) { this.scope = scope; }
    public String getLevelDescription() { return levelDescription; }
    public void setLevelDescription(String levelDescription) { this.levelDescription = levelDescription; }
}
