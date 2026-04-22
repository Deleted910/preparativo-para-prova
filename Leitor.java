import java.util.Scanner;

public class Leitor {

    // DECLARACAO

    private String nome;
    private String email;
    private int cpf;

    // CONTRUTOR VAZIO

    public Leitor(){

    }
            // GETTERS / SETTERS DAS VARIAVEIS
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getCpf() {
        return cpf;
    }

    public void setCpf(int cpf) {
        this.cpf = cpf;
    }

        //              CADASTRO LEITOR

    public static void cadastroLeitor(Scanner scan){

        Leitor leitor = new Leitor();

        scan.nextLine();// NEXTLINE PARA N BUGAR O ENTER
        System.out.println("Digite o nome");
        leitor.setNome(scan.nextLine()); // PEGA A INFO DO SCAN E COLOCA NO NOME

        System.out.println("digite o CPF");
        leitor.setCpf(scan.nextInt());// PEGA A INFO DO SCAN E COLOCA NO CPF

        scan.nextLine();// NEXTLINE PARA N BUGAR O ENTER

        System.out.println("Digite email");
        leitor.setEmail(scan.nextLine());

        Biblioteca.leitores.add(leitor); //ADICIONA NA LISTA

    }

}
