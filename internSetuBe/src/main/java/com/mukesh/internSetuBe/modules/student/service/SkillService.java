package com.mukesh.internSetuBe.modules.student.service;


import com.mukesh.internSetuBe.modules.student.dto.response.SkillDto;
import com.mukesh.internSetuBe.modules.student.entity.SkillRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SkillService {
    private final SkillRepo skillRepo;

    public List<SkillDto> getSkills() {
        return skillRepo.findAll().stream().map(skill ->
                SkillDto
                        .builder()
                        .id(skill.getId())
                        .name(skill.getName())
                        .build()
        ).toList();
    }
}
