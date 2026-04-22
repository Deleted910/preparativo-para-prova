import java.util.Scanner;

public class Devolucao {

    public static void realizarDevolucao(Scanner scan){

        //      METODO

        Emprestimo.listarEmprestimos();

            //      ESCOLHE O INDICE PARA O NUMERO DO EMPRESTIMO NO FOR

        System.out.println("Escolha o número do empréstimo:");
        int indice = scan.nextInt();
        scan.nextLine();

        //          FOR DE INDICE ATE TAMANHO DA LISTA

        if (indice < 0 || indice >= Biblioteca.emprestimos.size()) {
            System.out.println("Empréstimo inválido!");
            return;
        }

        //          PEGA O EMPRESTIMO E SETA "DEVOLVIDO" COMO TRUE

        Emprestimo e = Biblioteca.emprestimos.get(indice);
        e.setDevolvido(true);

        System.out.println("Devolução realizada com sucesso!");

        Biblioteca.emprestimos.remove(indice);
    }

}
