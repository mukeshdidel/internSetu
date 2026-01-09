package com.mukesh.internSetuBe.modules.placementCell.mapper;


import com.mukesh.internSetuBe.models.PlacementCell;
import com.mukesh.internSetuBe.modules.identity.dto.response.TpoResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PlacementCellMapper {

    // entity -> dto (PlacementCell -> TpoResponse)
    TpoResponse toTpoResponse(PlacementCell placementCell);
}
