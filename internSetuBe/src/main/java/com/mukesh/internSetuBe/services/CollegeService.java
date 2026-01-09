package com.mukesh.internSetuBe.services;

import com.mukesh.internSetuBe.dto.request.CollegeRegisterRequest;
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

    public College createCollege(CollegeRegisterRequest collegeRegisterRequest) {
        if(collegeRepo.existsByEmailDomain(collegeRegisterRequest.getEmailDomain())){
            throw new DuplicateMappingException(DuplicateMappingException.Type.ENTITY, "college with domain already exists");
        }

        return collegeRepo.save(
                College.builder()
                        .name(collegeRegisterRequest.getName())
                        .address(collegeRegisterRequest.getAddress())
                        .emailDomain(collegeRegisterRequest.getEmailDomain())
                        .website(collegeRegisterRequest.getWebsite())
                        .build()
        );
    }

    public List<CollegeOnlyProjection> retrieveAllColleges() {
        return collegeRepo.findBy(CollegeOnlyProjection.class);
    }

}
