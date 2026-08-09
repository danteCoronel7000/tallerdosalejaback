package com.taller1.colegioJMA2.model;



import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "menus")
public class MenusModel {
    @Id
    @Column(name = "codm")
    int codm;

    @Column(name = "nombre", length = 40, nullable = false)
    String nombre;

    @Column(name = "estado", nullable = false)
    int estado;
    
    @ManyToMany
    @JoinTable(
        name = "mepro",
        joinColumns =  @JoinColumn(name = "codm"),
        inverseJoinColumns = @JoinColumn(name = "codp")
    )
    @JsonIgnoreProperties("menus")
    List<ProcesosModel> procesos;
}