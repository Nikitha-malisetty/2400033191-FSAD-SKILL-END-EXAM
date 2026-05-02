package com.klef.fsad.exam.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Delivery {

    @Id
    private Long deliveryId;

    private String name;
    private String date;
    private String status;
}