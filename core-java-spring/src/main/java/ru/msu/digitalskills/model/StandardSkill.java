package ru.msu.digitalskills.model;

import jakarta.persistence.*;

@Entity
@Table(name = "standard_skill")
public class StandardSkill {
    @Id
    private String code;
    private String name;
    private String category;
    private String subcategory;
    @Column(columnDefinition = "TEXT") private String scope;
    @Column(columnDefinition = "TEXT") private String level1;
    @Column(columnDefinition = "TEXT") private String level2;
    @Column(columnDefinition = "TEXT") private String level3;
    @Column(columnDefinition = "TEXT") private String level4;
    @Column(columnDefinition = "TEXT") private String level5;
    @Column(columnDefinition = "TEXT") private String level6;
    @Column(columnDefinition = "TEXT") private String level7;

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getSubcategory() { return subcategory; }
    public void setSubcategory(String subcategory) { this.subcategory = subcategory; }
    public String getScope() { return scope; }
    public void setScope(String scope) { this.scope = scope; }
    public String getLevel1() { return level1; }
    public void setLevel1(String level1) { this.level1 = level1; }
    public String getLevel2() { return level2; }
    public void setLevel2(String level2) { this.level2 = level2; }
    public String getLevel3() { return level3; }
    public void setLevel3(String level3) { this.level3 = level3; }
    public String getLevel4() { return level4; }
    public void setLevel4(String level4) { this.level4 = level4; }
    public String getLevel5() { return level5; }
    public void setLevel5(String level5) { this.level5 = level5; }
    public String getLevel6() { return level6; }
    public void setLevel6(String level6) { this.level6 = level6; }
    public String getLevel7() { return level7; }
    public void setLevel7(String level7) { this.level7 = level7; }

    public String descriptionForLevel(int level) {
        return switch (level) {
            case 1 -> level1; case 2 -> level2; case 3 -> level3; case 4 -> level4;
            case 5 -> level5; case 6 -> level6; case 7 -> level7;
            default -> null;
        };
    }
}
