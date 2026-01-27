package com.mukesh.internSetuBe.modules.student.dto.response;

import com.mukesh.internSetuBe.modules.employer.entity.InternshipPosting;

public record StudentInternshipWithStatus(
        InternshipPosting internshipPosting,
        Boolean hasApplied
){ }
