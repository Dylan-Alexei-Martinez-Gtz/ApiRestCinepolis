package com.ApiRestCinepolis.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/*CREATE TABLE PELICULAS (
    ID_PELI PRIMARY KEY,
    NOMBRE  VARCHAR2(100) NOT NULL,
    GENERO  VARCHAR2(50)  NOT NULL,
    PRECIO  NUMBER(6,2)   NOT NULL,
    STOCK   NUMBER(5)     DEFAULT 0
);
*/

@Entity
@Table(name="PELICULAS")

public class Productos {
	
	@Id
	@Column(name = "ID_PELI", columnDefinition = "NUMBER", nullable = false)
	private Integer idPeli;

	@Column(name = "NOMBRE", columnDefinition = "VARCHAR2(100)", nullable = false)
	private String nombre;
	
	@Column(name = "GENERO", columnDefinition = "VARCHAR2(50)", nullable = false)
	private String genero;

	@Column(name = "PRECIO", columnDefinition = "FLOAT", nullable = false)
	private Float precio;

	@Column(name = "STOCK", columnDefinition = "INT", nullable = false)
	private Number stock;
	
	

}
