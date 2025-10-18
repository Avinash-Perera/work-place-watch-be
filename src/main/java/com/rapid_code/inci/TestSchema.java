package com.rapid_code.inci;


import jakarta.persistence.*;
import lombok.*;

import static jakarta.persistence.GenerationType.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "TestSchema")
public class TestSchema {
    @Id
    @GeneratedValue(strategy = UUID)
    private String id;

}
