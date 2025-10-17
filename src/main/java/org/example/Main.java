package org.example;
import java.util.Arrays;
import java.util.List;
import testIdentifier.Identifier;

public class Main {
    public static void main(String[] args) {
        List<String> lista_valida = Arrays.asList("a123", "a", "a12345");
        List<String> lista_invalida = Arrays.asList("123", "@abc", "a123456", "a@");

        Identifier id = new Identifier();

        System.out.println("TESTE QUE DEVERIAM PASSAR");
        for (int i = 0; i < lista_valida.size(); i++) {
            if (id.validateIdentifier(lista_valida.get(i))){
                System.out.print("Identificador: " + lista_valida.get(i) + " -> Valido\n");
            } else {
                System.out.print("Identificador: " + lista_valida.get(i) + " -> Invalido\n");
            }
        }
        System.out.println("\n"+ "Testes inválidos");
        for (int i = 0; i < lista_invalida.size(); i++) {
            if (id.validateIdentifier(lista_invalida.get(i))){
                System.out.print("Identificador: " + lista_invalida.get(i) + " -> Valido\n");
            } else {
                System.out.print("Identificador: " + lista_invalida.get(i) + " -> Invalido\n");
            }
        }

    }
}