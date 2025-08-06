package entities;

import java.time.LocalDate;
import java.util.UUID;

import enums.Status;

public class Produto {
	
	private UUID id;
	private String nome;
	private Double preco;
	private Integer quantidade;
	private LocalDate dataCompra;
	private Status status;
	
	public Produto() {
		// TODO Auto-generated constructor stub
	}

	public Produto(UUID id, String nome, Double preco, Integer quantidade, LocalDate dataCompra, Status status) {
		super();
		this.id = id;
		this.nome = nome;
		this.preco = preco;
		this.quantidade = quantidade;
		this.dataCompra = dataCompra;
		this.status = status;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Double getPreco() {
		return preco;
	}

	public void setPreco(Double preco) {
		this.preco = preco;
	}

	public Integer getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(Integer quantidade) {
		this.quantidade = quantidade;
	}

	public LocalDate getDataCompra() {
		return dataCompra;
	}

	public void setDataCompra(LocalDate dataCompra) {
		this.dataCompra = dataCompra;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}
	
	
	
}
