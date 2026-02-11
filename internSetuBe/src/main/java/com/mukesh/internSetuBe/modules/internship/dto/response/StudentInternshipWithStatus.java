package com.mukesh.internSetuBe.modules.internship.dto.response;

import com.mukesh.internSetuBe.modules.internship.entity.InternshipPosting;

public record StudentInternshipWithStatus(
        InternshipPosting internshipPosting,
        Boolean hasApplied
){ }
