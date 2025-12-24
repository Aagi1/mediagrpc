package com.ifatech.mediaserver.dto.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreatorEntity {
    @Id
    private String id;
    private String name;
    private String email;
}