/*
Programa principal para simular Quiz
@author samuelmiranda
*/
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
public class Main {
    private static Random random = new Random();
    public static void main(String[] args) {
        List<DBQuiz> quizList = csvToList("tabela.csv");
        int selectedId = randomNumber(quizList.size());
        System.out.println("ID sorteado = " + selectedId);
        System.out.println(quizList.get(selectedId-1).getQuestion());
    }
    private static int randomNumber(int limit) {
        return random.nextInt(limit) + 1;
    }
    public static List<DBQuiz> csvToList (String csvFileName) {
        List<DBQuiz> myList = new ArrayList<>();
        File csvfile = new File(csvFileName);
        try (Scanner sc = new Scanner(csvfile)) {
            while (sc.hasNext()) {
                String line = sc.nextLine();
                String[] data = line.split(";");
                int id = Integer.parseInt(data[0]);
                String question = data[1];
                int subject = Integer.parseInt(data[2]);
                boolean correctAnswer = data[3].equals("V");
                char level = data[4].charAt(0);
                DBQuiz quiz = new DBQuiz(id, question, subject, correctAnswer, level);
                System.out.println(quiz);
                myList.add(quiz);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo CSV não encontrado!");;
        }
        return myList;
    }
}