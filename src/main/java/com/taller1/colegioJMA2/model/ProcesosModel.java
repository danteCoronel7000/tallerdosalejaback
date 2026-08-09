package com.taller1.colegioJMA2.model;



import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "Procesos")
public class ProcesosModel {
	

		@Id
	    @Column(name = "codp")
	    int codp;
		
	    @Column(name = "nombre", length = 40, nullable = false)
	    String nombre;

	    @Column(name = "enlace", length = 40, nullable = false)
	    String enlace;

	    @Column(name = "ayuda", length = 50)
	    String ayuda;

	    @Column(name = "estado", nullable = false)
	    int estado;
	    
}