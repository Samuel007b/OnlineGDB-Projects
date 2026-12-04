/*
Programa principal para ler tabela
@author samuelmiranda
*/
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.Random;
public class Main {
    public static Random aleatorio = new Random();
    private static int pontos=0;
    private static int perguntas=0;
    public static void main(String[] args) throws FileNotFoundException, Exception {
        try(Scanner sc = new Scanner(System.in)){
            List<DBQuiz> quizList = csvToList("tabela.csv");
            perguntas = quantPerguntas(sc);
            pontos = fazPergunta(quizList, aleatorio, pontos, perguntas, sc);
            System.out.println("Você obteve "+pontos+" pontos!");
        }
    }
    public static List<DBQuiz> csvToList(String csvFileName) throws FileNotFoundException{
        List<DBQuiz> myList = new ArrayList<>();
        File csvFile = new File(csvFileName);
        try(Scanner sc = new Scanner(csvFile)){
            while(sc.hasNext()){
                String line = sc.nextLine();
                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);
                String pergunta = data[1];
                int tema = Integer.parseInt(data[2]);
                boolean resposta = data[3].equals("V");
                char dificuldade = data[4].charAt(0);
                DBQuiz quiz = new DBQuiz(id, pergunta, tema, resposta, dificuldade);
                //System.out.println(quiz);
                myList.add(quiz);
            }
        }
        catch(FileNotFoundException fnfe){
            System.out.println("Arquivo CSV não encontrado!");
        }
        return myList;
    }
    public static int quantPerguntas(Scanner sc) throws Exception{
        System.out.println("<<<<< QUIZ >>>>>");
        boolean erro=false;
        String entrada;
        int perguntas=0;
        do{
            try{
                erro=false;
                System.out.println("Quantas questões você deseja responder?");
                perguntas = sc.nextInt();
                if(perguntas<1)
                    throw new Exception();
            }
            catch(InputMismatchException ime){
                sc.next();
                erro=true;
                System.out.println("Quantidade Inválida!");
            }
            catch(Exception e){
                erro=true;
                System.out.println("Quantidade Inválida!");
            }
        }while(erro==true);
        return perguntas;
    }
    public static int fazPergunta(List<DBQuiz> quizList, Random aleatorio, int pontos, int perguntas, Scanner sc) throws Exception{
        boolean erro=false, resposta;
        int i;
        String a = null;
        char b;
        int numAleatorio=0;
        for(i=0; i<perguntas; i++){
            do{
                if(erro==false)
                    numAleatorio = aleatorio.nextInt(40);
                try{
                    erro=false;
                    System.out.println("\nQuestão: "+quizList.get(numAleatorio).getPergunta()+"\nVerdadeiro [V] ou falso [F]?");
                    do{
                        a = sc.nextLine();
                    }while(a==null);
                    b = a.charAt(0);
                    if(b == 'v')
                        b = 'V';
                    else if(b == 'f')
                        b = 'F';
                    if(b!='V' && b!='F'){
                        erro=true;
                        throw new Exception();
                    }
                    else{
                        if(b=='V'){
                            resposta=true;
                            if(resposta==quizList.get(numAleatorio).isResposta())
                            {
                                System.out.println("Resposta Exata!");
                                pontos++;
                            }
                            else
                                System.out.println("Resposta Errada!");
                        }
                        else if(b=='F'){
                            resposta=false;
                            if(resposta==quizList.get(numAleatorio).isResposta())
                            {
                                System.out.println("Resposta Exata!");
                                pontos++;
                            }
                            else
                                System.out.println("Resposta Errada!");
                        }
                    }
                }
                catch(Exception e){
                    System.out.println("Opção Inválida!");
                    erro = true;
                }
            }while(erro==true);
        }
        return pontos;
    }
}