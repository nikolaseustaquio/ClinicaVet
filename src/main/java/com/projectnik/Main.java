package com.projectnik;

import com.projectnik.animais.Cachorro;
import com.projectnik.animais.Gato;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static void main() {

        ArrayList<Consulta> consultas = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        // Menu para cadastrar ao tipo de animal
        System.out.print("""
                
                1 - Cadastrar Cachorro
                2 - Cadastrar Gato
                
                ->\s""");
        int e = sc.nextInt();
        sc.nextLine();

        // Quantidade de vezes que quer cadastrar
        System.out.print("Quantidade -> ");
        int quant = sc.nextInt();
        sc.nextLine();


        // Diferenciar o tipo de animal para guardar os dados correto
        switch (e) {
            case 1:

                // Cadastrando o Cachorro

                for (int i = 0; i < quant; i++){
                    System.out.println("\nCachorro Nº" + (i+1));

                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Veterinário: ");
                    String veterinario = sc.nextLine();

                    System.out.print("Descrição: ");
                    String descricao = sc.nextLine();

                    System.out.print("Idade: ");
                    int idade = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Raça: ");
                    String raca = sc.nextLine();
                    Cachorro cachorro = new Cachorro(nome, idade, raca);
                    cachorro.emitirSom();
                    Consulta consultaCachorro = new Consulta(cachorro, veterinario, descricao);
                    consultas.add(consultaCachorro);
                }
                break;

            case 2:

                for (int i = 0; i < quant; i++){
                    System.out.println("\nGato(a) Nº" + (i+1));

                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Veterinário: ");
                    String veterinario = sc.nextLine();

                    System.out.print("Descrição: ");
                    String descricao = sc.nextLine();

                    System.out.print("Idade: ");
                    int idade = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Cor: ");
                    String cor = sc.nextLine();

                    Gato gato = new Gato(nome, idade, cor);
                    gato.emitirSom();
                    Consulta consultaGato = new Consulta(gato, veterinario, descricao);
                    consultas.add(consultaGato);
                }

                break;

            default:
                System.out.println("Programa Encerrado! ");
        }

        // Saída para mostrar os dados preenchidos
        for (Consulta apConsultas : consultas){
            System.out.println("\n"+apConsultas);
        }
    }
}
