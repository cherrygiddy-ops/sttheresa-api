
package com.stTheresaSystem.organization.entity;

import com.stTheresaSystem.common.entity.StatusEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "sub_parishes")
public class SubParish extends StatusEntity {

    @Column(nullable = false, length = 150, unique = true)
    private String name;
}
