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
@Table(name = "parishes")
public class Parish extends StatusEntity {

    @Column(nullable = false, unique = true, length = 150)
    private String name;

    @Column(unique = true, length = 30)
    private String code;

    @Column(length = 255)
    private String address;

    @Column(length = 30)
    private String phoneNumber;

    @Column(length = 100)
    private String email;

    @Column(length = 100)
    private String diocese;

    @Column(length = 100)
    private String patronSaint;

    @Column(length = 1000)
    private String description;
}
