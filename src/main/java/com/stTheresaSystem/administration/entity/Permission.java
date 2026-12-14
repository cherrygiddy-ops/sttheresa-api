package com.stTheresaSystem.administration.entity;

import com.stTheresaSystem.common.entity.StatusEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "permissions")
public class Permission extends StatusEntity {

    @Column(nullable = false, unique = true, length = 120)
    private String code;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(length = 100)
    private String module;

    @Column(length = 255)
    private String description;
}
