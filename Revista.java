public class Revista extends Item{// EXTENDS PARA DEIXAR A CLASSE REVISTA COMO FILHA DA ITEM(CLASSE PAI)

    private int edicao;

    public Revista(){
        super();// PUXA DA CLASSE PAI
    }

    public int getEdicao() {
        return edicao;
    }

    public void setEdicao(int edicao) {
        this.edicao = edicao;
    }



}
