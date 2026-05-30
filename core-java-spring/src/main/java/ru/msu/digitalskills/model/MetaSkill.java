package ru.msu.digitalskills.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "meta_skill")
public class MetaSkill {
    @Id private String code;
    private String name;
    @Column(columnDefinition = "TEXT") private String description;
    @OneToMany(mappedBy = "metaSkill", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<MetaSkillComponent> components = new ArrayList<>();
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public List<MetaSkillComponent> getComponents() { return components; }
    public void setComponents(List<MetaSkillComponent> components) { this.components = components; }
}
