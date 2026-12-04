/*
TAD para representar perguntas do questionário
@author samuelmiranda
*/
public class DBQuiz {
    private int ID;
    private String pergunta;
    private int tema;
    private boolean resposta;
    private char dificuldade;
    public DBQuiz(int ID, String pergunta, int tema, boolean resposta, char dificuldade) {
        this.ID = ID;
        this.pergunta = pergunta;
        this.tema = tema;
        this.resposta = resposta;
        this.dificuldade = dificuldade;
    }
    public String toString() {
        return "Question{" + "ID=" + ID + ", pergunta=" + pergunta + ", tema=" + tema + ", resposta=" + resposta + ", dificuldade=" + dificuldade + '}';
    }
    public int getID() {
        return ID;
    }
    public String getPergunta() {
        return pergunta;
    }
    public int getTema() {
        return tema;
    }
    public boolean isResposta() {
        return resposta;
    }
    public char getDificuldade() {
        return dificuldade;
    }
    public void setID(int ID) {
        this.ID = ID;
    }
    public void setPergunta(String pergunta) {
        this.pergunta = pergunta;
    }
    public void setTema(int tema) {
        this.tema = tema;
    }
    public void setResposta(boolean resposta) {
        this.resposta = resposta;
    }
    public void setDificuldade(char dificuldade) {
        this.dificuldade = dificuldade;
    }
}