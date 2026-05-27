package com.example;

import java.util.ArrayList;
import java.util.List;

public class ItemCardapio implements Cloneable {
    private String nome;
    private double preco;
    private List<String> ingredientes;

    public ItemCardapio(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
        this.ingredientes = new ArrayList<>();
    }

    public void adicionarIngrediente(String ingrediente) {
        this.ingredientes.add(ingrediente);
    }

    @Override
    public ItemCardapio clone() {
        try {
            ItemCardapio clonado = (ItemCardapio) super.clone();
            
            clonado.ingredientes = new ArrayList<>(this.ingredientes);
            
            return clonado;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Erro inesperado ao clonar o objeto.", e);
        }
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }
    
    public List<String> getIngredientes() { return ingredientes; }
}