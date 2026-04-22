import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Emprestimo {

        // DECLARA VARIAVEIS

    private Leitor leitor;
    private Item item;
    private LocalDate data;
    private int dias;
    private boolean devolvido;

    public Emprestimo() {

    }



    public static void cadastroEmprestimo(Scanner scan){


                // PEGA OS LEITORES PARA O EMPRESTIMO

        for (int i = 0; i < Biblioteca.leitores.size(); i++) {
            Leitor l = Biblioteca.leitores.get(i);

            System.out.println("[" + i + "] Nome: " + l.getNome());
            System.out.println("CPF: " + l.getCpf());
            System.out.println("Email: " + l.getEmail());
            System.out.println("------------------------");
        }

        System.out.println("Escolha o número do leitor:");
        int indiceLeitor = scan.nextInt();

        if (indiceLeitor < 0 || indiceLeitor >= Biblioteca.leitores.size()) {
            System.out.println("Leitor inválido!");
            return;
        }

        Leitor leitorSelecionado = Biblioteca.leitores.get(indiceLeitor);

        //                  PEGA O ITEM (LIVRO OU REVISTA)

        for (int i = 0; i < Biblioteca.item.size(); i++) {
            Item item = Biblioteca.item.get(i);

            System.out.println("[" + i + "] Título: " + item.getTitulo());
            System.out.println("Ano: " + item.getAno());

                //      VERIFICA SE E LIVRO OU REVISTA PARA AUTOR OU EDICAO

            if (item instanceof Livro) {
                Livro livro = (Livro) item;
                System.out.println("Autor: " + livro.getAutor());
            } else if (item instanceof Revista) {
                Revista revista = (Revista) item;
                System.out.println("Edição: " + revista.getEdicao());
            }

            System.out.println("------------------------");
        }

        //              ESCOLHE O ITEM DESEJADO

        System.out.println("Escolha o número do item:");
        int indiceItem = scan.nextInt();

        if (indiceItem < 0 || indiceItem >= Biblioteca.item.size()) {
            System.out.println("Item inválido!");
            return;
        }

        Item itemSelecionado = Biblioteca.item.get(indiceItem);

        //              DATA DO EMPRESTIMO

        System.out.println("Digite a data (dd/MM/yyyy):");
        String dataTexto = scan.next();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate dataEmprestimo = LocalDate.parse(dataTexto, formatter);

        //          QUANTIDADE DE DIAS PARA FICAR COM O ITEM
        System.out.println("Digite a quantidade de dias:");
        int dias = scan.nextInt();

        //          GERA UM EMPRESTIMO

        Emprestimo emprestimo = new Emprestimo();

        emprestimo.setLeitor(leitorSelecionado);
        emprestimo.setItem(itemSelecionado);
        emprestimo.setData(dataEmprestimo);
        emprestimo.setDias(dias);
        emprestimo.setDevolvido(false);

            //      ADICIONA NA LISTA
        if (Biblioteca.emprestimos.size() < 11) {

            Biblioteca.emprestimos.add(emprestimo);

            System.out.println("Empréstimo cadastrado com sucesso!");
        }
        else{
            System.out.println("Erro ao solicitar o emprestimo! Limite atingido");
        }
    }

    public static void listarEmprestimos(){

        //              MOSTRA OS EMPRESTIMOS


        for (int i = 0; i < Biblioteca.emprestimos.size(); i++) {
                Emprestimo e = Biblioteca.emprestimos.get(i);

                System.out.println("[" + i + "]");

                System.out.println("Leitor: " + e.getLeitor().getNome());
                System.out.println("Item: " + e.getItem().getTitulo());

                System.out.println("Data empréstimo: " + e.getData());


                LocalDate devolucao = e.getData().plusDays(e.getDias());
                System.out.println("Data devolução: " + devolucao);

                System.out.println("Dias: " + e.getDias());

                System.out.println("Status: " + (e.isDevolvido() ? "Devolvido" : "Pendente"));

                System.out.println("------------------------");
            }
        }

    public static void listarPendentes(){

        //          MOSTRA OS EMPRESTIMOS PENDENTES

        for (int i = 0; i < Biblioteca.emprestimos.size(); i++) {
            Emprestimo e = Biblioteca.emprestimos.get(i);

            if (!e.isDevolvido()) {

                System.out.println("[" + i + "]");
                System.out.println("Leitor: " + e.getLeitor().getNome());
                System.out.println("Item: " + e.getItem().getTitulo());
                System.out.println("Data empréstimo: " + e.getData());

                LocalDate devolucao = e.getData().plusDays(e.getDias());
                System.out.println("Data devolução: " + devolucao);

                System.out.println("Dias: " + e.getDias());
                System.out.println("Status: Pendente");

                System.out.println("------------------------");
            }
        }
    }

    public Leitor getLeitor() {
        return leitor;
    }

    public void setLeitor(Leitor leitor) {
        this.leitor = leitor;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public int getDias() {
        return dias;
    }

    public void setDias(int dias) {
        this.dias = dias;
    }

    public boolean isDevolvido() {
        return devolvido;
    }

    public void setDevolvido(boolean devolvido) {
        this.devolvido = devolvido;
    }
}




