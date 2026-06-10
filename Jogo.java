public abstract class Jogo {

    protected int idPessoa;
    protected int pontuacaoFinal;
    protected Main mainApp;

    //==========================================================
    
    public abstract void iniciar();

    //==========================================================

    public abstract void finalizar();

    //==========================================================

    public abstract void iniciarTutorial();

    //==========================================================

    public abstract void finalizarTutorial();

    //==========================================================

    public int getPontuacaoFinal(){

        return pontuacaoFinal;

    }

    public void setMainApp(Main main){

        this.mainApp = main;

    }
    
}
