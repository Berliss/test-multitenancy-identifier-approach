package com.blueskies.testmultitenancyidentifierapproach.domain.response;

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
public class CreatePersonResponse {
    private Long id;
    private String firstName;
    private String lastName;
}
