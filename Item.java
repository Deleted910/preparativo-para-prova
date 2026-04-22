import java.util.Scanner;

public class Item {

    //          VARIAVEIS

    protected String titulo;
    protected int ano;

    //    CONSTRUTOR

    public Item() {

    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    // VERIFICA SE E LIVRO OU REVISTA PARA CADASTRO

    public static void cadastroItem(Scanner scan){

        System.out.println("Item que deseja cadastrar?: ");
        System.out.println("1. Revista");
        System.out.println("2. Livro");
        System.out.printf("0. Cancelar");
        int opcao = 10;
        opcao = scan.nextInt();
        switch(opcao){

            case 1:
                cadastroRevista(scan);
                break;
            case 2:
                cadastroLivro(scan);
                break;
            case 0:
                break;

        }

    }

    public static void cadastroLivro(Scanner scan){
        Livro livro = new Livro();
        scan.nextLine();//NEXTLINE PRA N BUGAR O ENTER
        System.out.println("Digite o titulo");
        livro.setTitulo(scan.nextLine());

        System.out.println("Digite o ano");
        livro.setAno(scan.nextInt());

        scan.nextLine();//NEXTLINE PRA N BUGAR O ENTER

        System.out.println("Digite o autor");
        livro.setAutor(scan.nextLine());

        Biblioteca.item.add(livro);// ADICIONA NA LISTA
    }

    public static void cadastroRevista(Scanner scan){
        Revista revista = new Revista();
        scan.nextLine();//NEXTLINE PRA N BUGAR O ENTER

        System.out.println("Digite o titulo");
        revista.setTitulo(scan.nextLine());

        System.out.println("Digite o ano");
        revista.setAno(scan.nextInt());

        scan.nextLine();//NEXTLINE PRA N BUGAR O ENTER

        System.out.println("Digite a edição");
        revista.setEdicao(scan.nextInt());

        Biblioteca.item.add(revista);// ADICIONA NA LISTA
    }

}
