package com.mukesh.internSetuBe.services;


import com.mukesh.internSetuBe.dto.response.SkillDto;
import com.mukesh.internSetuBe.models.Skill;
import com.mukesh.internSetuBe.repository.SkillRepo;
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
