/*
TAD para as perguntas do Quiz
@author samuelmiranda
*/
public class DBQuiz {
    private int id;
    private String question;
    private int subject;
    private boolean correctAnswer;
    private char level;
    public DBQuiz(int id, String question, int subject, boolean correctAnswer, char level) {
        this.id = id;
        this.question = question;
        this.subject = subject;
        this.correctAnswer = correctAnswer;
        this.level = level;
    }
    public int getId() {
        return id;
    }
    public String getQuestion() {
        return question;
    }
    public int getSubject() {
        return subject;
    }
    public boolean isCorrectAnswer() {
        return correctAnswer;
    }
    public char getLevel() {
        return level;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setQuestion(String question) {
        this.question = question;
    }
    public void setSubject(int subject) {
        this.subject = subject;
    }
    public void setCorrectAnswer(boolean correctAnswer) {
        this.correctAnswer = correctAnswer;
    }
    public void setLevel(char level) {
        this.level = level;
    }
    public String toString() {
        return "DBQuiz {"+"ID:"+id+", Pergunta:'"+question+'\''+", Tema:"+subject+", Resposta:"+correctAnswer +", Nível:"+level+'}';
    }
}