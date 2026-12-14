package com.stTheresaSystem.organization.entity;

import com.stTheresaSystem.common.entity.StatusEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(
    name = "villages",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_village_code",
            columnNames = {"scc_id", "code"}
        )
    }
)
public class Village extends StatusEntity {

    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false, length = 30)
    private String code;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "scc_id", nullable = false)
    private SmallChristianCommunity smallChristianCommunity;

    @Column(length = 255)
    private String location;

    @Column(length = 1000)
    private String description;
}
