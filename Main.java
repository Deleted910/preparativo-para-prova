import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public static void main(String[] args){

    Scanner scan = new Scanner(System.in);


int opcao = 10; //OPCAO PARA SWITCH CASE
    do {
                    //  MENU
        System.out.println("1. Cadastro de leitor");
        System.out.println("2. Cadastrar item");
        System.out.println("3. Registrar empréstimo");
        System.out.println("4. Realizar devolução");
        System.out.println("5. Listar empréstimos");
        System.out.println("6. Listar pendentes");
        System.out.println("7. Demonstração");
        System.out.println("0. Sair");
        System.out.println("");

        opcao = scan.nextInt();
                            //METODOS MENU
        switch (opcao){
            case 1:
                Leitor.cadastroLeitor(scan);
                break;

            case 2:
                Item.cadastroItem(scan);
                break;
            case 3:
                Emprestimo.cadastroEmprestimo(scan);
                break;
            case 4:
                Devolucao.realizarDevolucao(scan);
                break;
            case 5:
                Emprestimo.listarEmprestimos();
                break;
            case 6:
                Emprestimo.listarEmprestimos();
                break;
            case 7:
                Demonstracao.demonstracao();
                break;
            case 0:
                break;

        }
    }while(opcao!=0);

}