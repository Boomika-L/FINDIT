
package com.findit.finditt.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ItemRequest {

    private String title;
    private String description;
    private String category;
    private String location;
    private LocalDate date;
    private String status;
    private String imageUrl;
}
