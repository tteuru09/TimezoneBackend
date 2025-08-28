package com.toadev.timezone.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.Getter;

@Entity
@Data
public class Timezone {
    @Id
    @GeneratedValue
    private Long id;
    private String zoneCode;
    private String label;

}
