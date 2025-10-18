package rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            Interface stub = (Interface) registry.lookup("ServidorRMI");

            Scanner sc = new Scanner(System.in);

            System.out.println("Incrementando contador: " + stub.incrementar());

            System.out.println("Lista de livros:");
            List<String> livros = stub.listarLivros();
            for (String l : livros) {
                System.out.println(l);
            }

            System.out.print("Adicionar livro (titulo): ");
            String titulo = sc.nextLine();
            System.out.print("Autor: ");
            String autor = sc.nextLine();
            stub.adicionarLivro(titulo, autor);

            System.out.println("Lista atualizada:");
            livros = stub.listarLivros();
            for (String l : livros) {
                System.out.println(l);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
