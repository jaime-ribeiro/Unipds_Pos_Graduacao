package main;

import core.ContaBancaria;
import core.ContaEspecial;

public class MainClass {
    public static void main(String[] args) {
        ContaBancaria c1 = new ContaBancaria(123,"Isidro");
        ContaEspecial c2 = new ContaEspecial(124, "Jaime", 200);

        c1.creditar(100);
        c2.creditar(100);

        //Vai funcionar printar o objeto porque está utilizando o toString
        System.out.println(c1);
        System.out.println(c2);

        if (c2.debitar(150)) {
            System.out.println("Debito efetuado");
            System.out.println(c2);
        }
        else {
            System.out.println("Saldo insuficiente para conta " + c2.getNumero());
        }
    }
}