package com.mukesh.internSetuBe.services;


import com.mukesh.internSetuBe.dto.request.CollegeAdminIdentityPutReqDto;
import com.mukesh.internSetuBe.models.PlacementCell;
import com.mukesh.internSetuBe.models.User;
import com.mukesh.internSetuBe.repository.PlacementCellRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CollegeAdminService {

    private final UserService userService;
    private final PlacementCellRepo placementCellRepo;

    public void updateIdentity(CollegeAdminIdentityPutReqDto collegeAdminIdentityPutReqDto) {
        User user = userService.getCurrentUser(User.class);
        PlacementCell admin = placementCellRepo.findByUserId(user.getId()).orElseThrow(()-> new EntityNotFoundException("college admin not found"));

        admin.setCabinLocation(collegeAdminIdentityPutReqDto.getCabinLocation());
        admin.setDesignation(collegeAdminIdentityPutReqDto.getDesignation());
        admin.setEmployeeId(collegeAdminIdentityPutReqDto.getEmployeeId());
        admin.setPhoneNumber(collegeAdminIdentityPutReqDto.getPhoneNumber());

        placementCellRepo.save(admin);

        return;
    }
}
