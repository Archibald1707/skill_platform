package ru.msu.digitalskills.service;

import org.springframework.stereotype.Service;
import ru.msu.digitalskills.dto.*;
import ru.msu.digitalskills.model.*;
import ru.msu.digitalskills.repository.*;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class SkillService {
    private final StandardSkillRepository standardRepo;
    private final CustomSkillRepository customRepo;
    private final MetaSkillRepository metaRepo;

    public SkillService(StandardSkillRepository standardRepo, CustomSkillRepository customRepo, MetaSkillRepository metaRepo) {
        this.standardRepo = standardRepo;
        this.customRepo = customRepo;
        this.metaRepo = metaRepo;
    }

    public List<StandardSkill> listStandard(String q) {
        if (q == null || q.isBlank()) return standardRepo.findAll();
        return standardRepo.findByNameContainingIgnoreCaseOrCodeContainingIgnoreCase(q, q);
    }

    public Optional<StandardSkill> takeStandard(String code) { return standardRepo.findById(code.toUpperCase()); }

    public CustomSkill addCustom(AddCustomSkillRequest req) {
        validateCode(req.code()); validateLevel(req.level());
        CustomSkill s = new CustomSkill();
        s.setCode(req.code().toUpperCase()); s.setLevel(req.level());
        s.setName(req.name()); s.setScope(req.scope()); s.setLevelDescription(req.levelDescription());
        return customRepo.save(s);
    }

    public CustomSkill profile(ProfileRequest req) {
        validateCode(req.newCode());
        int maxLevel = 1;
        List<String> descriptions = new ArrayList<>();
        for (ProfileRequest.SkillOperand op : req.operands()) {
            validateLevel(op.level());
            maxLevel = Math.max(maxLevel, op.level());
            String type = op.type() == null ? "STANDARD" : op.type().toUpperCase();
            if (type.equals("CUSTOM")) {
                customRepo.findById(new CustomSkillId(op.code().toUpperCase(), op.level()))
                    .ifPresent(s -> descriptions.add(nullToEmpty(s.getLevelDescription())));
            } else {
                standardRepo.findById(op.code().toUpperCase())
                    .ifPresent(s -> descriptions.add(nullToEmpty(s.descriptionForLevel(op.level()))));
            }
        }
        CustomSkill result = new CustomSkill();
        result.setCode(req.newCode().toUpperCase());
        result.setLevel(maxLevel);
        result.setName(req.newName());
        result.setScope(req.newScope());
        result.setLevelDescription(String.join("\n", descriptions));
        return customRepo.save(result);
    }

    public MetaSkill addMeta(AddMetaSkillRequest req) {
        validateCode(req.code());
        MetaSkill meta = new MetaSkill();
        meta.setCode(req.code().toUpperCase()); meta.setName(req.name()); meta.setDescription(req.description());
        if (req.components() != null) {
            for (AddMetaSkillRequest.Component c : req.components()) {
                MetaSkillComponent component = new MetaSkillComponent();
                component.setMetaSkill(meta);
                component.setComponentCode(c.componentCode().toUpperCase());
                component.setComponentType(c.componentType().toUpperCase());
                component.setComponentLevel(c.componentLevel());
                meta.getComponents().add(component);
            }
        }
        return metaRepo.save(meta);
    }

    public MetaSkill metaUnion(MetaOperationRequest req) { return metaSetOp(req, "UNION"); }
    public MetaSkill metaIntersection(MetaOperationRequest req) { return metaSetOp(req, "INTERSECTION"); }
    public MetaSkill metaDifference(MetaOperationRequest req) { return metaSetOp(req, "DIFFERENCE"); }

    private MetaSkill metaSetOp(MetaOperationRequest req, String operation) {
        MetaSkill left = metaRepo.findById(req.leftCode().toUpperCase()).orElseThrow();
        MetaSkill right = metaRepo.findById(req.rightCode().toUpperCase()).orElseThrow();
        Set<String> a = componentKeys(left), b = componentKeys(right), resultKeys = new LinkedHashSet<>();
        if (operation.equals("UNION")) { resultKeys.addAll(a); resultKeys.addAll(b); }
        if (operation.equals("INTERSECTION")) { resultKeys.addAll(a); resultKeys.retainAll(b); }
        if (operation.equals("DIFFERENCE")) { resultKeys.addAll(a); resultKeys.removeAll(b); }
        MetaSkill result = new MetaSkill();
        result.setCode(req.resultCode().toUpperCase()); result.setName(req.resultName()); result.setDescription(req.resultDescription());
        for (String key : resultKeys) {
            String[] p = key.split(":");
            MetaSkillComponent c = new MetaSkillComponent();
            c.setMetaSkill(result); c.setComponentType(p[0]); c.setComponentCode(p[1]);
            c.setComponentLevel(p.length > 2 && !p[2].equals("null") ? Integer.parseInt(p[2]) : null);
            result.getComponents().add(c);
        }
        return metaRepo.save(result);
    }

    private Set<String> componentKeys(MetaSkill meta) {
        return meta.getComponents().stream()
            .map(c -> c.getComponentType() + ":" + c.getComponentCode() + ":" + c.getComponentLevel())
            .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    public boolean checkCode(String code) {
        String c = code.toUpperCase();
        return standardRepo.existsById(c) || metaRepo.existsById(c) || !customRepo.findByCode(c).isEmpty();
    }

    private void validateCode(String code) {
        if (code == null || !code.matches("[A-Za-z0-9_]{2,16}")) throw new IllegalArgumentException("Invalid code");
    }
    private void validateLevel(Integer level) {
        if (level == null || level < 1 || level > 7) throw new IllegalArgumentException("Invalid SFIA level");
    }
    private String nullToEmpty(String s) { return s == null ? "" : s; }
}
