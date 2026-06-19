package com.projectnik;

import com.projectnik.animais.Animal;

import java.util.UUID;

public class Consulta {
    private Animal animal;
    private final String id;
    private String veterinario;
    private String descricao;

    public Consulta (Animal animal, String veterinario, String descricao){
        this.veterinario = veterinario;
        this.animal = animal;
        this.descricao = descricao;
        this.id = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    @Override
    public String toString() {
        return String.format("""
                ID Consulta: %s
                Animal %s
                Veterinário: %s
                Descrição: %s
                """, id, animal, veterinario, descricao);
    }
}
