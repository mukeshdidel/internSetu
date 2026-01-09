package com.mukesh.internSetuBe.services;


import com.mukesh.internSetuBe.dto.request.CollegeAdminIdentityPutRequest;
import com.mukesh.internSetuBe.models.PlacementCell;
import com.mukesh.internSetuBe.modules.identity.entity.User;
import com.mukesh.internSetuBe.modules.identity.service.UserService;
import com.mukesh.internSetuBe.repository.PlacementCellRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CollegeAdminService {

    private final UserService userService;
    private final PlacementCellRepo placementCellRepo;

    public void updateIdentity(CollegeAdminIdentityPutRequest collegeAdminIdentityPutRequest) {
        User user = userService.getCurrentUser(User.class);
        PlacementCell admin = placementCellRepo.findByUserId(user.getId()).orElseThrow(()-> new EntityNotFoundException("college admin not found"));

        admin.setCabinLocation(collegeAdminIdentityPutRequest.getCabinLocation());
        admin.setDesignation(collegeAdminIdentityPutRequest.getDesignation());
        admin.setEmployeeId(collegeAdminIdentityPutRequest.getEmployeeId());
        admin.setPhoneNumber(collegeAdminIdentityPutRequest.getPhoneNumber());

        placementCellRepo.save(admin);

        return;
    }
}
