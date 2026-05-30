package ru.msu.digitalskills.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.msu.digitalskills.dto.*;
import ru.msu.digitalskills.model.*;
import ru.msu.digitalskills.repository.*;
import ru.msu.digitalskills.service.SkillService;

import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class SkillController {
    private final SkillService service;
    private final CustomSkillRepository customRepo;
    private final MetaSkillRepository metaRepo;

    public SkillController(SkillService service, CustomSkillRepository customRepo, MetaSkillRepository metaRepo) {
        this.service = service; this.customRepo = customRepo; this.metaRepo = metaRepo;
    }

    @GetMapping("/standard") public List<StandardSkill> standard(@RequestParam(required = false) String q) { return service.listStandard(q); }
    @GetMapping("/takeStandard") public ResponseEntity<StandardSkill> takeStandard(@RequestParam String code) { return ResponseEntity.of(service.takeStandard(code)); }
    @PostMapping("/addNewCustom") public CustomSkill addCustom(@RequestBody AddCustomSkillRequest req) { return service.addCustom(req); }
    @PostMapping("/sumStandard") public CustomSkill sumStandard(@RequestBody ProfileRequest req) { return service.profile(req); }
    @PostMapping("/sumCustom") public CustomSkill sumCustom(@RequestBody ProfileRequest req) { return service.profile(req); }
    @PostMapping("/sumStandardCustom") public CustomSkill sumMixed(@RequestBody ProfileRequest req) { return service.profile(req); }
    @GetMapping("/takeCustom") public ResponseEntity<CustomSkill> takeCustom(@RequestParam String code, @RequestParam Integer level) { return ResponseEntity.of(customRepo.findById(new CustomSkillId(code.toUpperCase(), level))); }
    @DeleteMapping("/deleteCodeCustom") public void deleteCustomCode(@RequestParam String code) { customRepo.findByCode(code.toUpperCase()).forEach(customRepo::delete); }
    @DeleteMapping("/deleteLevelCustom") public void deleteCustomLevel(@RequestParam String code, @RequestParam Integer level) { customRepo.deleteById(new CustomSkillId(code.toUpperCase(), level)); }
    @PostMapping("/addMeta") public MetaSkill addMeta(@RequestBody AddMetaSkillRequest req) { return service.addMeta(req); }
    @GetMapping("/takeMeta") public ResponseEntity<MetaSkill> takeMeta(@RequestParam String code) { return ResponseEntity.of(metaRepo.findById(code.toUpperCase())); }
    @PostMapping("/sumMeta") public MetaSkill sumMeta(@RequestBody MetaOperationRequest req) { return service.metaUnion(req); }
    @PostMapping("/crossingMeta") public MetaSkill crossingMeta(@RequestBody MetaOperationRequest req) { return service.metaIntersection(req); }
    @PostMapping("/subtractionMeta") public MetaSkill subtractionMeta(@RequestBody MetaOperationRequest req) { return service.metaDifference(req); }
    @DeleteMapping("/deleteMeta") public void deleteMeta(@RequestParam String code) { metaRepo.deleteById(code.toUpperCase()); }
    @GetMapping("/checkCodePost") public Map<String, Boolean> checkCode(@RequestParam String code) { return Map.of("occupied", service.checkCode(code)); }
}
