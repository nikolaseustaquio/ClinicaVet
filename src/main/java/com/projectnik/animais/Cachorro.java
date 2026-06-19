package com.projectnik.animais;

public class Cachorro extends Animal {
    private String raca;

    public Cachorro (String nome, int idade, String raca){
        super (nome, idade);
        this.raca = raca;
    }

    @Override
    public void emitirSom() {
        System.out.println("Au Au!");
    }

    @Override
    public String toString() {
        return super.toString() + String.format("Raça: %s", raca);
    }
}
