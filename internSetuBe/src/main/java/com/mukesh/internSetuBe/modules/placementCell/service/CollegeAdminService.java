package com.mukesh.internSetuBe.modules.placementCell.service;


import com.mukesh.internSetuBe.modules.placementCell.dto.request.CollegeAdminIdentityPutRequest;
import com.mukesh.internSetuBe.modules.placementCell.entity.PlacementCell;
import com.mukesh.internSetuBe.modules.identity.service.UserService;
import com.mukesh.internSetuBe.modules.placementCell.entity.PlacementCellRepo;
import com.mukesh.internSetuBe.modules.placementCell.mapper.PlacementCellMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CollegeAdminService {

    private final UserService userService;

    private final PlacementCellRepo placementCellRepo;

    private final PlacementCellMapper placementCellMapper;

    public void updateIdentity(CollegeAdminIdentityPutRequest collegeAdminIdentityPutRequest) {
        PlacementCell admin = placementCellRepo.findById(
                userService.getCurrentUserId()
                )
                .orElseThrow(()-> new EntityNotFoundException("college admin not found"));

        placementCellMapper.update(collegeAdminIdentityPutRequest, admin);
        placementCellRepo.save(admin);

    }
}
