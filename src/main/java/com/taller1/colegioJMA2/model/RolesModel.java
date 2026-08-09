package com.taller1.colegioJMA2.model;



import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "roles")
public class RolesModel {
	
	
    @Id
    @Column(name = "codr")
    int codr;

    @Column(name = "nombre", length = 40, nullable = false)
    String nombre;

    @Column(name = "estado", nullable = false)
    int estado;
    
    @ManyToMany
    @JoinTable(
        name = "rolme",
        joinColumns =  @JoinColumn(name = "codr"),
        inverseJoinColumns = @JoinColumn(name = "codm")
    )
    @JsonIgnoreProperties("roles")
    List<MenusModel> menus;
}
