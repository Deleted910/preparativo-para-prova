public class Livro extends Item {  //EXTENDS CRIA A CLASSE FILHA DE ITEM

    private String autor;

    public Livro(){
        super();// PUXA DA CLASSE ITEM/CLASSE PAI
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }


}
