package com.stTheresaSystem.sacrament.entity;

import com.stTheresaSystem.common.entity.StatusEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "sacrament_types")
public class SacramentType extends StatusEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 30)
    private String code;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private boolean certificateRequired = true;
}
