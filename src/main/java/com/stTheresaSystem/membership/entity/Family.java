package com.stTheresaSystem.membership.entity;

import com.stTheresaSystem.common.entity.StatusEntity;
import com.stTheresaSystem.organization.entity.Village;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(
    name = "families",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_family_number_village",
            columnNames = {"village_id", "family_number"}
        )
    }
)
public class Family extends StatusEntity {

    @Column(name = "family_number", nullable = false, length = 50)
    private String familyNumber;

    @Column(name = "family_name", nullable = false, length = 150)
    private String familyName;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "village_id", nullable = false)
    private Village village;

    @Column(length = 255)
    private String address;

    @Column(length = 30)
    private String phoneNumber;

    @Column(length = 1000)
    private String notes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "household_head_id")
    private Member householdHead;
}
