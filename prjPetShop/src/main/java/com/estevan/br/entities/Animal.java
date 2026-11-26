package com.estevan.br.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name="/tb_animal")
public class Animal {

	@Id
	
	private Long id;
	private String name;
	private String tipo;
	private String raca;
	private int idade;
	private String sexo;
	
	@Lob
	private byte[] thumbnail;
	private String tutorNome;

	
	public Animal() {}


	public Animal(Long id, String name, String tipo, String raca, int idade, String sexo, byte[] thumbnail,
			String tutorNome) {
		super();
		this.id = id;
		this.name = name;
		this.tipo = tipo;
		this.raca = raca;
		this.idade = idade;
		this.sexo = sexo;
		this.thumbnail = thumbnail;
		this.tutorNome = tutorNome;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getTipo() {
		return tipo;
	}


	public void setTipo(String tipo) {
		this.tipo = tipo;
	}


	public String getRaca() {
		return raca;
	}


	public void setRaca(String raca) {
		this.raca = raca;
	}


	public int getIdade() {
		return idade;
	}


	public void setIdade(int idade) {
		this.idade = idade;
	}


	public String getSexo() {
		return sexo;
	}


	public void setSexo(String sexo) {
		this.sexo = sexo;
	}


	public byte[] getThumbnail() {
		return thumbnail;
	}


	public void setThumbnail(byte[] thumbnail) {
		this.thumbnail = thumbnail;
	}


	public String getTutorNome() {
		return tutorNome;
	}


	public void setTutorNome(String tutorNome) {
		this.tutorNome = tutorNome;
	}

	
	
}
