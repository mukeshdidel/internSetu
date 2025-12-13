package com.mukesh.internSetuBe.services;

import com.mukesh.internSetuBe.dto.request.CollegeRegisterReqDto;
import com.mukesh.internSetuBe.models.College;
import com.mukesh.internSetuBe.projection.CollegeOnlyProjection;
import com.mukesh.internSetuBe.repository.CollegeRepo;
import lombok.RequiredArgsConstructor;
import org.hibernate.DuplicateMappingException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CollegeService {

    private final CollegeRepo collegeRepo;

    public College createCollege(CollegeRegisterReqDto collegeRegisterReqDto) {
        if(collegeRepo.existsByEmailDomain(collegeRegisterReqDto.getEmailDomain())){
            throw new DuplicateMappingException(DuplicateMappingException.Type.ENTITY, "college with domain already exists");
        }

        return collegeRepo.save(
                College.builder()
                        .name(collegeRegisterReqDto.getName())
                        .address(collegeRegisterReqDto.getAddress())
                        .emailDomain(collegeRegisterReqDto.getEmailDomain())
                        .website(collegeRegisterReqDto.getWebsite())
                        .build()
        );
    }

    public List<CollegeOnlyProjection> retrieveAllColleges() {
        return collegeRepo.findBy(CollegeOnlyProjection.class);
    }

}
