package com.mukesh.internSetuBe.services;


import com.mukesh.internSetuBe.dto.request.TpoIdentityPutReqDto;
import com.mukesh.internSetuBe.models.PlacementCell;
import com.mukesh.internSetuBe.models.User;
import com.mukesh.internSetuBe.repository.PlacementCellRepo;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TpoService {

    private final UserService userService;
    private final PlacementCellRepo placementCellRepo;

    public void updateIdentity(TpoIdentityPutReqDto tpoIdentityPutReqDto) {
        User user = userService.getCurrentUser(User.class);
        PlacementCell tpo = user.getPlacementCellProfile();

        tpo.setPhoneNumber(tpoIdentityPutReqDto.getPhoneNumber());
        tpo.setEmployeeId(tpoIdentityPutReqDto.getEmployeeId());
        tpo.setDesignation(tpoIdentityPutReqDto.getDesignation());
        tpo.setCabinLocation(tpoIdentityPutReqDto.getCabinLocation());

        placementCellRepo.save(tpo);
        return;

    }
}
