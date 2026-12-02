package com.findit.finditt.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClaimRequest {

    private Long itemId;

    private String message;
}