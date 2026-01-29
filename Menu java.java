package ui;

import java.util.Scanner;
import model.*;
import repository.*;
import service.*;

public class Menu {
    public static void iniciar() {
        Scanner sc = new Scanner(System.in);

        LivroRepository livros = new LivroRepository();
        ClienteRepository clientes = new ClienteRepository();
        EmprestimoRepository emprestimos = new EmprestimoRepository();

        BibliotecaService service = new BibliotecaService(livros, clientes, emprestimos);

        livros.adicionar(new Livro("1984", "George Orwell", "123"));
        clientes.adicionar(new Cliente("João", "111"));

        service.emprestar("123", "111");
    }
}
