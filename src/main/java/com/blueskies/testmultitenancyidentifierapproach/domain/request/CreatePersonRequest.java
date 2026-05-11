package com.blueskies.testmultitenancyidentifierapproach.domain.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CreatePersonRequest {
    @NotBlank
    private String firstName;
    @NotBlank
    private String lastName;
}
