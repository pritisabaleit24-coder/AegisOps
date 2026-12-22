package com.shreyas.aegisops.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SlowEndpointDTO {

    private String id;

    private double averageResponseTime;
}