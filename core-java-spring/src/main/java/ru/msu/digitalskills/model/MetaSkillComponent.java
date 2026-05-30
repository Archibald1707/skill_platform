package ru.msu.digitalskills.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "meta_skill_component")
public class MetaSkillComponent {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne @JoinColumn(name = "meta_code") @JsonIgnore private MetaSkill metaSkill;
    private String componentCode;
    private String componentType;
    private Integer componentLevel;
    public Long getId() { return id; }
    public MetaSkill getMetaSkill() { return metaSkill; }
    public void setMetaSkill(MetaSkill metaSkill) { this.metaSkill = metaSkill; }
    public String getComponentCode() { return componentCode; }
    public void setComponentCode(String componentCode) { this.componentCode = componentCode; }
    public String getComponentType() { return componentType; }
    public void setComponentType(String componentType) { this.componentType = componentType; }
    public Integer getComponentLevel() { return componentLevel; }
    public void setComponentLevel(Integer componentLevel) { this.componentLevel = componentLevel; }
}
