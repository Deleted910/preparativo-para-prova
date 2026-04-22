import java.time.LocalDate;
import java.util.Scanner;

public class Demonstracao {



    public static void demonstracao(){


        //Leitores

    Leitor l1 = new Leitor();

    l1.setNome("kaua");
    l1.setCpf(123);
    l1.setEmail("kaua@gmail.com");

    Leitor l2 = new Leitor();

    l2.setNome("gabriel");
    l2.setCpf(456);
    l2.setEmail("gabriel@gmail");

    Biblioteca.leitores.add(l1);
    Biblioteca.leitores.add(l2);

        //Livro

    Livro liv = new Livro();

    liv.setTitulo("penis");
    liv.setAutor("kaua");
    liv.setAno(1900);

        //Revista
    Revista rev = new Revista();

    rev.setTitulo("playboy");
    rev.setEdicao(1);
    rev.setAno(1902);

    Biblioteca.item.add(liv);
    Biblioteca.item.add(rev);

        //Emprestimo devolvido

    Emprestimo e1 = new Emprestimo();

    e1.setLeitor(l1);
    e1.setItem(liv);
    e1.setData(LocalDate.of(2000, 04, 20));
    e1.setDias(5);
    e1.setDevolvido(true);

        //Emprestimo Pendente
    Emprestimo e2 = new Emprestimo();

    e2.setLeitor(l2);
    e2.setItem(rev);
    e2.setData(LocalDate.of(2000, 04, 20));
    e2.setDias(5);
    e2.setDevolvido(false);

        Biblioteca.emprestimos.add(e1);
        Biblioteca.emprestimos.add(e2);

        //Mostrar resultados

        System.out.println("==== Empréstimos Pendentes ====");
        Emprestimo.listarPendentes();
        System.out.println("=====================================================");
        System.out.println("==== Emprestimos ====");
        Emprestimo.listarEmprestimos();

    }
}
