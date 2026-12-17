package com.maven;

import com.maven.dominio.Pessoa;

public class Main {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa(1, "João Maria", "joao@email.com");
        Pessoa pessoa2 = new Pessoa(2, "Maria João", "maria@email.com");
        Pessoa pessoa3 = new Pessoa(3, "José", "jose@email.com");

        System.out.println(pessoa1);
        System.out.println(pessoa2);
        System.out.println(pessoa3);
    }
}