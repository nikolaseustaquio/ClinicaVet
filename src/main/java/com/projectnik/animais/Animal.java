package com.projectnik.animais;

import java.util.UUID;

public abstract class Animal {
    private final String id;
    private String nome;
    private int idade;

    public Animal (String nome, int idade){
        this.idade = idade;
        this.nome = nome;
        this.id = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public abstract void emitirSom();

    @Override
    public String toString() {
        return String.format("""
                ID: %s
                Nome: %s
                Idade: %d
                """, id, nome, idade);
    }
}
