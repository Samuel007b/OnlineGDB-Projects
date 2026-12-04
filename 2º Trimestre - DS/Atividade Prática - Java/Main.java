/*
Programa principal para execução do simulador de Mario Kart
@author athossilvano
@author samuelmiranda
*/
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.Random;
public class Main
{
    public static void main(String[] args)
    {
        int i, erro, p1=0, p2=0, numRodada;
        String entrada;
        char op1, op2;
        Personagem jog1, jog2;
        String pista[] = {"RETA", "CURVA", "CONFRONTO"};
        try(Scanner sc = new Scanner(System.in))
        {
            do
            {
                System.out.println("\n----------------------------------------------------  🎮  Simulador de Mario Kart  🎮  ------------------------------------------\n");
                exibeTelaInicial();
                System.out.println("\n----------  🚗  Seleção dos Jogadores  🚗  ----------");
                jog1=null;
                jog2=null;
                op1=' ';
                op2=' ';
                do
                {
                    erro=0;
                    try
                    {
                        p1=escolhePersonagem1(sc);
                    }
                    catch(NumException | InputMismatchException ne)
                    {
                        System.out.println("🚧  Opção Inválida! Digite novamente.  🚧");
                        erro=1;
                    }
                    sc.nextLine();
                }while(erro==1);
                if(p1!=8)
                {
                    do
                    {
                        erro=0;
                        try
                        {
                            p2=escolhePersonagem2(sc, p1);
                        }
                        catch(NumException | InputMismatchException ne)
                        {
                            System.out.println("🚧  Opção Inválida! Digite novamente.  🚧");
                            erro=1;
                        }
                        catch(IgualException ie)
                        {
                            System.out.println("🚨  Personagem já escolhido! Escolha outro.  🚨");
                            erro=1;
                        }
                        sc.nextLine();
                    }while(erro==1);
                }
                if(p1==8 || p2==8)
                {
                    do{
                        try{
                            erro=0;
                            System.out.println("🚦  Digite [S] para sair ou outra tecla para jogar de novo:  🚦");
                            entrada = sc.nextLine();
                            op2 = entrada.charAt(0);
                        }
                        catch(Exception e){
                            System.out.println("🚧  Houve algum erro. Tente novamente.  🚧");
                            erro=1;
                        }
                    }while(erro==1);
                    if((op2=='s')||(op2=='S'))
                    {
                        System.out.println("🏴  Jogo encerrado!  🏴");
                        exibeTelaFinal();
                    }
                }
                else
                {
                    jog1 = criaJogador(p1);
                    jog2 = criaJogador(p2);
                    System.out.println("\n-----  🏳  Jogadores  🏳  -----");
                    System.out.println("1º Jogador:");
                    exibeJogador(jog1);
                    System.out.println("2º Jogador:");
                    exibeJogador(jog2);
                    System.out.println("\n----------  🚩  Início do Jogo  🚩  ----------");
                    for(i=0; i<5; i++)
                    {
                        System.out.println("\n-----  🎌  "+(i+1)+"ª Rodada  🎌  -----");
                        do
                        {
                            erro=0;
                            try
                            {
                                numRodada=i+1;
                                op1=iniciaRodada(sc, numRodada);
                                if((op1=='s')||(op1=='S'))
                                {
                                    do{
                                        erro=2;
                                        try{
                                            System.out.println("🚦  Digite [S] para sair ou outra tecla para jogar de novo:  🚦");
                                            entrada = sc.nextLine();
                                            op2 = entrada.charAt(0);
                                        }
                                        catch(Exception e){
                                            System.out.println("🚧  Houve algum erro. Tente novamente.  🚧");
                                            erro=1;
                                        }
                                    }while(erro==1);
                                    if((op2=='s')||(op2=='S'))
                                    {
                                        System.out.println("🏴  Jogo encerrado!  🏴");
                                        exibeTelaFinal();
                                    }
                                    break;
                                }
                                else
                                {
                                    executaRodada(jog1, jog2, pista);
                                    if(i==4)
                                    {
                                        do{
                                            erro=0;
                                            try{
                                                System.out.println("🚦  Digite [S] para sair ou outra tecla para ir ao final do jogo:  🚦");
                                                entrada = sc.nextLine();
                                                op1 = entrada.charAt(0);
                                            }
                                            catch(Exception e){
                                                System.out.println("🚧  Houve algum erro. Tente novamente.  🚧");
                                                erro=1;
                                            }
                                        }while(erro==1);
                                        if((op1!='s')&&(op1!='S'))
                                        {
                                            fimDeJogo(sc, jog1, jog2);
                                            do{
                                                erro=0;
                                                try{
                                                    System.out.println("🚦  Digite [S] para sair ou outra tecla para jogar de novo:  🚦");
                                                    entrada = sc.nextLine();
                                                    op2 = entrada.charAt(0);
                                                }
                                                catch(Exception e){
                                                    System.out.println("🚧  Houve algum erro. Tente novamente.  🚧");
                                                    erro=1;
                                                }
                                            }while(erro==1);
                                            if((op2=='s')||(op2=='S'))
                                            {
                                                System.out.println("🏴  Jogo encerrado!  🏴");
                                                exibeTelaFinal();
                                            }
                                        }
                                        else
                                        {
                                            do{
                                                erro=0;
                                                try{
                                                    System.out.println("🚦  Digite [S] para sair ou outra tecla para jogar de novo:  🚦");
                                                    entrada = sc.nextLine();
                                                    op2 = entrada.charAt(0);
                                                }
                                                catch(Exception e){
                                                    System.out.println("🚧  Houve algum erro. Tente novamente.  🚧");
                                                    erro=1;
                                                }
                                            }while(erro==1);
                                            if((op2=='s')||(op2=='S'))
                                            {
                                                System.out.println("🏴  Jogo encerrado!  🏴");
                                                exibeTelaFinal();
                                            }
                                        }
                                    }
                                }
                            }
                            catch(Exception e)
                            {
                                System.out.println("🚧  Houve algum erro. Tente novamente.  🚧");
                                erro=1;
                            }
                        }while(erro==1);
                        if(erro==2)
                            break;
                    }
                }
            }while((op2!='s')&&(op2!='S'));
        }
    }
	private static int escolhePersonagem1(Scanner sc) throws NumException{
        System.out.println("\n1º Jogador:");
        System.out.println("Digite [1] para escolher Mario;\nDigite [2] para escolher Peach;\nDigite [3] para escolher Yoshi;\nDigite [4] para escolher Bowser;");
        System.out.println("Digite [5] para escolher Luigi;\nDigite [6] para escolher Donkey Kong;\nDigite [7] para escolher Toad;\nDigite [8] para sair;");
        System.out.println("Qual a sua opção?");
        int p = sc.nextInt();
        if(p<1 || p>8)
            throw new NumException();
        return p;
	}
	private static int escolhePersonagem2(Scanner sc, int p1) throws IgualException, NumException{
        System.out.println("\n2º Jogador:");
        System.out.println("Digite [1] para escolher Mario;\nDigite [2] para escolher Peach;\nDigite [3] para escolher Yoshi;\nDigite [4] para escolher Bowser;");
        System.out.println("Digite [5] para escolher Luigi;\nDigite [6] para escolher Donkey Kong;\nDigite [7] para escolher Toad;\nDigite [8] para sair;");
        System.out.println("Qual a sua opção?");
        int p = sc.nextInt();
        if(p<1 || p>8)
            throw new NumException();
        else if(p==p1)
            throw new IgualException();
        return p;
        
	}
    private static Personagem criaJogador(int p) {
        switch(p)
        {
            case 1: return new Personagem("Mario", 4, 3, 3);
            case 2: return new Personagem("Peach", 3, 4, 2);
            case 3: return new Personagem("Yoshi", 2, 4, 3);
            case 4: return new Personagem("Bowser", 5, 2, 5);
            case 5: return new Personagem("Luigi", 3, 4, 4);
            case 6: return new Personagem("Donkey Kong", 2, 2, 5);
            case 7: return new Personagem("Toad", 4, 5, 1);
            default: return null;
        }
    }
    private static void exibeJogador(Personagem jog){
        System.out.println("Nome: "+jog.getNome()+"\nVelocidade: "+jog.getVelocidade()+"\nManobrabilidade: "+jog.getManobrabilidade()+"\nPoder: "+jog.getPoder());
    }
    private static char iniciaRodada(Scanner sc, int numRodada){
        String entrada;
        char op;
        System.out.println("🚦  Digite [S] para sair ou outra tecla para iniciar a "+numRodada+"ª rodada:  🚦");
        entrada = sc.nextLine();
        op = entrada.charAt(0);
        return op;
    }
    private static void executaRodada(Personagem jog1, Personagem jog2, String pista[]){
        Random aleatorio = new Random();
        int a, b, c;
        int numAleatorio = aleatorio.nextInt(3);
        String pistaAleatoria = pista[numAleatorio];
        System.out.println("A pista sorteada foi "+pistaAleatoria+"!");
        if(pistaAleatoria=="RETA")
        {
            numAleatorio=aleatorio.nextInt(6) + 1;
            a=numAleatorio;
            jog1.setVelocidade(jog1.getVelocidade()+numAleatorio);
            System.out.println("O jogador "+jog1.getNome()+" jogou o dado e obteve "+numAleatorio+". Agora sua velocidade é "+jog1.getVelocidade()+"!  🎲");
            numAleatorio=aleatorio.nextInt(6) + 1;
            b=numAleatorio;
            jog2.setVelocidade(jog2.getVelocidade()+numAleatorio);
            System.out.println("O jogador "+jog2.getNome()+" jogou o dado e obteve "+numAleatorio+". Agora sua velocidade é "+jog2.getVelocidade()+"!  🎲");
            if(jog1.getVelocidade()>jog2.getVelocidade())
            {
                jog1.setPontos(jog1.getPontos()+1);
                System.out.println("A velocidade de "+jog1.getNome()+" é maior, então ele venceu a rodada e ganhou um ponto, ficando com "+jog1.getPontos()+" pontos!");
            }
            else if(jog1.getVelocidade()<jog2.getVelocidade())
            {
                jog2.setPontos(jog2.getPontos()+1);
                System.out.println("A velocidade de "+jog2.getNome()+" é maior, então ele venceu a rodada e ganhou um ponto, ficando com "+jog2.getPontos()+" pontos!");
            }
            else
            {
                System.out.println("Houve um empate! Então "+jog1.getNome()+" e "+jog2.getNome()+" não somaram pontos.");
            }
            jog1.setVelocidade(jog1.getVelocidade()-a);
            jog2.setVelocidade(jog2.getVelocidade()-b);
        }
        else if(pistaAleatoria=="CURVA")
        {
            numAleatorio=aleatorio.nextInt(6) + 1;
            a=numAleatorio;
            jog1.setManobrabilidade(jog1.getManobrabilidade()+numAleatorio);
            System.out.println("O jogador "+jog1.getNome()+" jogou o dado e obteve "+numAleatorio+". Agora sua manobrabilidade é "+jog1.getManobrabilidade()+"!  🎲");
            numAleatorio=aleatorio.nextInt(6) + 1;
            b=numAleatorio;
            jog2.setManobrabilidade(jog2.getManobrabilidade()+numAleatorio);
            System.out.println("O jogador "+jog2.getNome()+" jogou o dado e obteve "+numAleatorio+". Agora sua manobrabilidade é "+jog2.getManobrabilidade()+"!  🎲");
            if(jog1.getManobrabilidade()>jog2.getManobrabilidade())
            {
                jog1.setPontos(jog1.getPontos()+1);
                System.out.println("A manobrabilidade de "+jog1.getNome()+" é maior, então ele venceu a rodada e ganhou um ponto, ficando com "+jog1.getPontos()+" pontos!");
            }
            else if(jog1.getManobrabilidade()<jog2.getManobrabilidade())
            {
                jog2.setPontos(jog2.getPontos()+1);
                System.out.println("A manobrabilidade de "+jog2.getNome()+" é maior, então ele venceu a rodada e ganhou um ponto, ficando com "+jog2.getPontos()+" pontos!");
            }
            else
            {
                System.out.println("Houve um empate! Então "+jog1.getNome()+" e "+jog2.getNome()+" não somaram pontos.");
            }
            jog1.setManobrabilidade(jog1.getManobrabilidade()-a);
            jog2.setManobrabilidade(jog2.getManobrabilidade()-b);
        }
        else
        {
            numAleatorio=aleatorio.nextInt(6) + 1;
            a=numAleatorio;
            jog1.setPoder(jog1.getPoder()+numAleatorio);
            System.out.println("O jogador "+jog1.getNome()+" jogou o dado e obteve "+numAleatorio+". Agora seu poder é "+jog1.getPoder()+"!  🎲");
            numAleatorio=aleatorio.nextInt(6) + 1;
            b=numAleatorio;
            jog2.setPoder(jog2.getPoder()+numAleatorio);
            System.out.println("O jogador "+jog2.getNome()+" jogou o dado e obteve "+numAleatorio+". Agora seu poder é "+jog2.getPoder()+"!  🎲");
            if(jog1.getPoder()>jog2.getPoder())
            {
                jog2.setPontos(jog2.getPontos()-1);
                if(jog2.getPontos()<0)
                    jog2.setPontos(0);
                System.out.println("O poder de "+jog2.getNome()+" é menor, então ele perdeu a rodada e perdeu um ponto, ficando com "+jog2.getPontos()+" pontos!");
                numAleatorio=aleatorio.nextInt(6) + 1;
                c=numAleatorio;
                if(c%2==0)
                {
                    jog1.setPontos(jog1.getPontos()+1);
                    System.out.println("O jogador "+jog1.getNome()+" venceu e jogou o dado novamente. Ele obteve "+c+" e como é par, "+jog1.getNome()+" somou um ponto e ficou com "+jog1.getPontos()+" pontos!");
                }
                else
                    System.out.println("O jogador "+jog1.getNome()+" venceu e jogou o dado novamente. Ele obteve "+c+" e como é ímpar, "+jog1.getNome()+" não somou pontos e continuou com "+jog1.getPontos()+" pontos.");
            }
            else if(jog1.getPoder()<jog2.getPoder())
            {
                jog1.setPontos(jog1.getPontos()-1);
                if(jog1.getPontos()<0)
                    jog1.setPontos(0);
                System.out.println("O poder de "+jog1.getNome()+" é menor, então ele perdeu a rodada e perdeu um ponto, ficando com "+jog1.getPontos()+" pontos!");
                numAleatorio=aleatorio.nextInt(6) + 1;
                c=numAleatorio;
                if(c%2==0)
                {
                    jog2.setPontos(jog2.getPontos()+1);
                    System.out.println("O jogador "+jog2.getNome()+" venceu e jogou o dado novamente. Ele obteve "+c+" e como é par, "+jog2.getNome()+" somou um ponto e ficou com "+jog2.getPontos()+" pontos!");
                }
                else
                    System.out.println("O jogador "+jog2.getNome()+" venceu e jogou o dado novamente. Ele obteve "+c+" e como é ímpar, "+jog2.getNome()+" não somou pontos e continuou com "+jog2.getPontos()+" pontos.");
            }
            else
            {
                System.out.println("Houve um empate! Então "+jog1.getNome()+" e "+jog2.getNome()+" não somaram pontos.");
            }
            jog1.setPoder(jog1.getPoder()-a);
            jog2.setPoder(jog2.getPoder()-b);
        }
    }
    private static void fimDeJogo(Scanner sc, Personagem jog1, Personagem jog2){
        int i;
        String entrada;
        char op;
        System.out.println("\n----------  🏁  Fim de Jogo  🏁  ----------");
        System.out.println("Após uma frenética batalha de 5 rodadas, os resultados finais foram:");
        System.out.println("O jogador "+jog1.getNome()+" ficou com "+jog1.getPontos()+" pontos.");
        System.out.println("O jogador "+jog2.getNome()+" ficou com "+jog2.getPontos()+" pontos.");
        System.out.printf("Portanto, o grande vencedor foi ");
        sc.nextLine();
        for(i=0; i<100000; i++)
            System.out.printf(".");
        if(jog1.getPontos()>jog2.getPontos())
            jog1.exibeVencedor(jog1);
        else if(jog1.getPontos()<jog2.getPontos())
            jog2.exibeVencedor(jog2);
        else
            System.out.println("\n🤝  Nínguém! Os dois jogadores empataram!  🤝");
        System.out.println("");
    }
    private static void exibeTelaInicial(){
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⣤⣶⣶⣿⣿⠿⢿⣿⣷⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠋⠁⠀⠀⠀⠀⠀⠀⠈⠙⠛⢿⣿⣶⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣰⣿⡟⢁⣤⡶⠿⠛⢛⠿⢶⣦⣄⠀⠀⠀⠀⠀⠈⠛⢿⣿⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⣴⡿⢩⣶⡄⣠⣾⣷⡀⠉⢻⣧⡀⠀⠀⠀⠀⠀⠀⠙⢿⣿⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣰⣿⠃⣸⡟⢠⣿⣿⣿⡿⠛⣿⣿⣄⠀⢻⣷⠀⠀⠀⠀⠀⠀⠀⠀⠙⢿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣀⣠⣿⣿⣤⣿⣧⣿⣿⣄⣙⣁⠀⠹⣿⣿⣦⢸⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⢻⣿⣧⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⣀⣀⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⠿⠟⠛⠛⠉⠉⠉⠉⠛⠛⠛⠻⠿⢷⣿⣿⣅⣼⡟⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠹⣿⣧⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣴⣿⠿⠛⠛⠛⠛⠿⣿⣶⣤⡀⠀⠀⠀⠀⠀⠀⣾⣿⠛⠁⠀⠀⠀⠀⠀⠸⠷⢶⣦⣤⣄⡀⠀⠀⠈⠉⠛⠻⢷⣦⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠹⣿⣧⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣼⡿⢫⣴⢶⣿⠷⢶⣄⠀⠀⠙⢿⣿⣦⠀⠀⠀⠀⢸⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠉⠛⠿⣷⣶⣤⣀⣠⣤⣤⣬⣿⢿⣶⣄⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣼⡿⢱⡟⢡⣿⡟⠀⠀⠹⣧⠀⠀⠀⠙⢿⣷⡄⠀⠀⠘⣿⣧⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣤⣴⣶⣾⣿⣿⣿⣿⣿⣿⣿⣿⣷⡉⠻⣿⣦⡀⠀⠀⠀⠀⠀⠀⢻⣿⣄⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⢀⣀⣤⣤⣄⣀⠀⢠⣴⣾⠿⠿⠿⠿⣿⣿⣧⣾⣿⣅⣀⡀⠀⣿⠀⠀⠀⠀⠈⢻⣿⡄⠀⠀⠹⣿⣧⠀⠀⠀⢀⣶⣿⣿⣿⣿⠛⠋⠉⠀⠀⣰⣿⡿⠟⠛⠿⣿⣿⡛⠃⠀⠈⠻⣿⣦⠀⠀⠀⠀⠀⠈⣿⡟⠻⠿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⣠⣴⡾⠟⠛⢋⡉⠛⠻⣿⣿⠏⠀⠀⠀⠀⠀⠰⣮⣙⡻⢿⣿⣿⡃⣼⡟⠀⠀⠀⠀⠀⠀⢻⣷⡀⠀⠀⠙⢿⣷⣄⠀⢸⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠻⢋⣤⣤⣤⣄⠈⠛⢿⣷⣤⣄⣀⣨⣿⣷⡄⠀⠀⠀⠀⠸⣷⠀⠀⠈⠻⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⣠⣾⠟⠉⠀⡀⠀⠈⠛⢷⣄⣸⣿⠀⠀⠀⠀⠀⠀⠀⠀⠙⠻⣶⣍⠻⢿⣿⣄⠀⠀⠀⠀⠀⠀⠀⢿⣧⠀⠀⠀⠀⠙⢿⣷⣼⣿⠋⣠⣤⣽⣟⠀⠀⠀⠀⣰⡟⢉⣤⠞⢿⣧⠀⠀⠉⠛⠛⠛⠛⠋⣹⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⠀⣀⣤⣶⣶⣦⣤⣀⣴⡶⠿⣶⣦⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⣼⡿⠁⠀⠀⠀⠙⢿⣦⣤⣾⠿⠛⢿⣧⠀⠀⠀⢀⣾⣿⣷⣦⣤⣼⣿⣷⣤⣽⣿⣷⣄⠀⠀⠀⠀⠀⠘⣿⡄⠀⠀⠀⠀⠀⠉⢻⣿⢠⡟⣱⣿⣿⡆⠀⠀⠀⡿⠀⡾⢡⣿⣿⣿⡆⠀⠀⠀⠀⠀⢀⣼⡿⠙⢿⣆⠀⠀⠀⠀⠀⠀⠀⠀⣸⣿⣶⡿⠛⠁⠀⠈⠛⣿⣏⠀⣠⣤⣽⣿⣦⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⣼⡿⠁⠀⠘⢷⣤⡀⠀⣿⡟⠁⠀⠀⠈⢻⣧⡀⠀⣼⡟⠉⠻⠇⠀⠉⣽⡿⠿⣿⣿⡟⢿⣦⡀⠀⠀⠀⠀⢹⣧⣀⢀⣤⣶⣿⡿⠿⣿⣿⣷⣿⣿⣻⣷⠀⠀⠀⣇⠀⡇⢸⣿⣾⣿⠇⠀⠀⠀⣴⣾⠿⠋⠁⠀⠈⣿⣦⣤⣤⣤⣀⠀⠀⣰⣿⣿⣿⠁⣠⣶⡿⠿⠿⣿⣿⣿⡟⠉⠉⠻⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⣿⡇⠀⠀⠀⠀⠹⣿⡄⢿⣧⡀⣀⣤⡄⠀⠙⣿⣾⣿⡶⢶⣦⠀⠀⠀⣩⣤⣄⡈⢻⣷⣌⣻⣷⡄⠀⠀⠀⠘⡟⣻⣿⡿⠋⠀⠀⠀⠀⠀⠉⠛⠿⣿⣧⡀⠀⠀⢿⣆⣿⡘⣿⣿⡿⠀⠀⠀⠀⣿⣇⠀⠀⠀⣠⣾⠟⠋⠉⠉⠛⢿⣷⣾⣿⠟⣿⠇⣰⡿⠋⠀⠀⠀⠈⢻⣿⡀⠀⠀⠀⢸⣿⠀⠀⠀⣀⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⣿⡇⠀⢀⡀⠀⠀⣹⣷⣼⡿⠛⠛⠁⠀⢀⣼⣿⣿⣿⣿⣿⣿⠀⢀⡾⢋⣴⢿⣷⠈⠉⠛⠛⠛⣿⣄⠀⠀⠀⠀⣿⡟⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠉⠀⠀⠀⠈⠻⢿⣷⡾⣿⣵⣾⣆⠀⠀⢸⣿⠀⠀⣰⡿⠃⢀⣤⣴⠤⠀⠀⢿⣿⠁⢀⣿⠀⣿⠃⠀⢀⣀⠀⠀⠀⣿⣧⣾⣦⣠⣴⣿⡿⠿⠛⠛⠛⠻⠿⢿⣶⣤⣄⠀⠀⠀⠀⠀");
        System.out.println("⠀⢹⣿⡀⠈⢷⣦⣴⡿⠋⠀⠀⠀⠀⣠⣾⠟⠛⠛⠛⢿⣿⣿⡏⠀⣼⢷⢏⣾⣿⣿⠀⠀⠀⠀⣰⡿⣿⣆⠀⠀⠀⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⢀⣀⣤⣶⣿⣿⣿⣿⣿⠀⠀⠸⣿⣤⣴⡿⠁⣰⣿⣯⣄⡀⠀⠀⣸⣿⣤⣾⡟⢸⡟⠀⠀⣿⣿⣷⠀⠀⣿⣿⣿⠟⠛⠉⠀⠀⠀⠀⠀⠀⣀⣀⠀⠈⢙⡿⣿⣦⡀⠀⠀");
        System.out.println("⠀⠀⠹⣿⣦⡀⠀⠀⠀⠀⠀⠀⠀⢰⣿⠁⠀⠀⠀⠀⠀⠈⠛⠇⠀⣿⣸⢸⣿⣿⠇⠀⠀⣀⣼⠟⠁⢘⣿⣦⣶⣤⣽⣿⣦⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠃⠀⠀⠀⠈⠉⠉⠀⠀⣿⡟⠉⠉⠁⠀⢠⣿⠟⢹⣿⠀⠸⣧⠀⠀⣿⣿⣿⣠⣶⠿⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⠛⠛⢿⡄⢻⡇⠈⢻⣿⣄⠀");
        System.out.println("⠀⠀⠀⠈⠛⠿⣷⣤⣤⣤⠀⠀⠀⢸⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⠿⠿⠿⠋⠀⢠⣾⠛⠁⢀⣴⡿⣋⣀⡀⠙⣿⣿⠿⣷⣦⣤⣄⣀⣀⣤⣴⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⠿⠀⠀⠀⣠⣿⡟⢀⣾⡇⠀⠲⠿⠷⢶⣼⣿⣿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠉⠀⠀⠀⠀⢻⣿⡄");
        System.out.println("⠀⠀⠀⠀⠀⠀⠘⣿⣤⣀⡀⣀⣠⣴⣿⣧⣀⠀⠀⠀⠀⢀⣤⣾⣷⣤⣤⣶⣿⣷⠀⠈⢿⣷⣴⡾⢿⣾⣿⡍⠀⠀⣿⡏⠀⠈⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠻⠿⢿⣿⣶⡄⠀⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⣀⣠⣴⣾⡿⢻⣷⡿⠋⠀⠀⠀⠀⠀⠀⠈⠙⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣧");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠈⠛⢿⣿⡟⠛⠋⠉⢹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠸⣿⡅⠀⠀⣴⣿⠃⠀⠀⠀⢻⣿⡁⠛⠿⠿⠟⠉⣛⣛⣛⣋⣠⣤⣶⠿⠛⠉⠁⠀⠀⠀⠀⠀⠀⠀⢠⣾⡿⠿⠿⠛⢿⣿⣀⣨⣿⣥⡴⠖⠚⠛⠛⠲⠦⣤⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢻⣿");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢻⣷⡀⠀⠀⠘⢿⣿⣿⣿⡿⠻⣿⣿⣿⣿⣿⣿⠟⠁⠀⠀⠀⠀⢀⣤⣄⣀⣀⣤⣾⡿⠃⠀⠀⠀⠀⠀⠻⣿⣦⡀⠀⠀⠀⠉⠛⠛⢛⡋⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣴⣿⡟⠀⠀⠀⣀⣼⣿⡿⣿⡟⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣸⣿");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢻⣷⡀⠀⠀⠀⠉⣿⡏⠰⣶⡟⣛⣫⣭⣿⡇⠀⠀⠀⠀⠀⣠⣾⣿⡟⠛⠛⠋⠁⠀⠀⠀⠀⢀⣠⣤⣴⣾⣿⣿⣷⣦⣤⣀⠀⠀⠈⠛⠿⠿⠋⠀⠀⢀⣠⣴⣿⠿⣿⣿⣿⠿⠿⣿⣿⣿⡿⣿⡟⠀⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⢻⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⡏");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢻⣷⡀⠀⠀⠀⠸⣿⡄⢻⣿⡟⠉⠀⣾⠃⠀⠀⠀⠀⣰⡿⠃⢻⣇⠀⠀⠀⠀⠀⠀⣠⣾⡿⠟⢻⣿⣦⡀⢿⠏⣉⣿⣿⣷⣤⣀⠀⠀⢀⣠⣤⣾⣿⠿⢿⣷⣄⠀⠙⣿⡆⠀⠀⠙⣿⣿⣿⣆⠀⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢻⣶⡆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠁");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢻⣿⡄⠀⠀⠀⠹⣿⣄⠙⠻⢶⠾⠋⠀⠀⠀⠀⣸⣿⠁⣤⣼⣿⠀⠀⠀⣠⣶⣾⠿⠋⣴⣶⣤⠈⠉⠀⠀⠀⠉⠉⠀⠉⠛⠿⢿⣿⣿⣿⣋⠛⠻⣿⣆⠙⣿⣶⣾⡿⠃⠀⠀⠀⠸⣿⡏⠻⣷⣿⣿⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⠇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣼⡿⠃⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠻⣿⡄⠀⠀⠀⠈⠻⣷⣦⣤⡀⠀⠀⠀⠀⢠⣿⡛⠛⠛⠉⢀⣀⣠⣴⣿⡟⢠⠀⠀⠈⠉⠀⠀⠀⠀⠀⠀⢀⣤⣶⡿⢿⣷⣾⡟⠋⠙⠻⣿⣄⠹⣿⣤⣿⠏⠀⠀⠀⠀⠀⠀⠀⣿⡧⠀⠈⠙⢿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣾⣏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⠟⠁⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠹⣿⣄⠀⠀⣀⣤⣾⡿⢿⣤⣤⣤⣤⣶⠟⠛⣿⣿⠿⠿⣿⣿⡿⣻⣿⣧⣿⡀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⠟⠁⠀⠀⠈⠻⣿⣧⠀⠀⢹⣿⣴⣿⠟⠋⠀⠀⠀⠀⠀⠀⠀⢸⣿⠇⠀⠀⠀⠀⣿⣿⣷⣄⠀⠀⠀⠀⠀⠀⠰⠟⠋⠻⢷⣦⣄⡀⠀⠀⠀⠀⠀⠀⠀⢀⣀⣤⣶⡿⠛⠁⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⣿⣦⣾⢟⣿⠟⠀⠀⠀⢀⣼⠟⠁⠀⣼⡟⠀⠀⣰⣿⠟⠙⠛⠋⠉⢿⣷⡀⠀⠀⢠⡦⠀⠀⣾⡿⠁⠀⠀⠀⠀⠀⠀⠈⢿⣷⣤⣾⠟⠛⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⡿⠀⠀⠀⠀⠀⢿⣆⠙⠻⣷⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠙⠛⠻⠷⣶⣶⣶⣾⠿⠿⠛⠋⠁⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⠟⢀⣾⠋⠀⠀⠀⣰⡿⠃⠀⠀⢠⣿⠀⠀⢠⣿⡏⠀⠀⠀⠀⠀⠈⢿⣿⣦⣠⣿⠇⠀⢸⣿⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠉⠁⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⠀⣼⡿⠁⠀⠀⠀⠀⠀⠘⠿⣷⣶⣾⡿⠿⠿⣶⣦⣤⡀⠀⠀⠀⢀⣀⣤⣴⡾⠟⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⠿⣧⠀⣾⠟⠛⠛⠻⣿⡟⠁⠀⠀⠀⣸⡇⠀⠀⠸⣿⣇⠀⠀⠀⠀⠀⠀⠀⠙⠛⢿⣿⡆⠀⢸⣿⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⠏⣼⣿⠃⠀⠀⠀⠀⣀⣤⣤⣤⣤⣤⣤⣤⡶⣾⣿⠁⠈⢻⡄⠀⠀⠀⠻⣿⡅⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⠃⣠⣿⣸⡟⠀⠀⠀⢰⣿⣶⠟⠛⣻⣦⣿⣧⡀⢀⣤⣿⣿⣆⡀⠀⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣈⣛⣿⣿⣷⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⢁⣾⡿⠁⠀⠀⠀⣴⣿⠟⠋⠁⠀⠀⣹⣿⣃⣴⣿⡿⠃⠀⠈⣿⠀⠀⠀⠀⠘⢿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣀⣿⣿⣿⠃⠀⠀⠀⣼⣿⡇⠀⢀⣿⣿⣿⠿⣷⣄⣉⣿⡿⢿⣿⣶⣤⣤⣤⣴⣶⣶⣿⣿⠿⠛⠛⠛⠛⠉⠙⠻⣿⣿⣶⣤⣀⡀⠀⠀⠀⢀⣀⣤⣶⣿⣿⣯⣴⣿⡟⠁⠀⠀⠀⣼⡿⠁⠀⠀⠀⠀⣰⣿⣿⠟⠋⠁⠀⠀⠀⠀⢸⡆⠀⠀⠀⠀⠈⢿⣧⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⡿⠋⠀⠀⠀⠀⢸⣿⣿⣦⣼⣿⣿⣿⠀⠈⠿⠿⣿⣇⠀⠈⠉⣻⣿⣿⣯⣭⣿⡿⠋⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠛⠁⠈⠻⠿⣿⣷⠀⠀⠀⠀⣿⠁⠀⠀⠀⣠⣾⠟⠋⠀⠀⠀⠀⠀⠀⠀⠀⢸⡇⠀⠀⠀⠀⠀⠈⢿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢰⣿⠏⠁⠀⠀⠀⠀⠀⢀⣀⣙⣿⣶⣶⡾⠟⠁⠀⠀⠀⠀⠸⣿⣆⠀⠀⣿⣿⠉⠉⠉⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢿⣿⣟⣛⣛⣋⣴⣿⠋⠀⠀⠀⠀⠀⠀⠀⠸⣿⣦⣀⢀⣴⣿⡆⠀⠀⣾⡟⠁⠀⠀⠀⠀⢀⣠⣴⣶⠆⠀⢸⡇⠀⠀⠀⠀⠀⠀⠈⣿⡆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⠀⠀⠀⣠⣴⣾⡿⠿⠛⠻⠿⣿⣶⣄⠀⠀⠀⠀⠀⠀⠀⠹⣿⡀⠀⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠛⠛⠛⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠻⣿⡟⢹⣿⣤⣼⣿⠀⠀⠀⠀⢠⣶⡿⠛⠉⠀⠀⠀⢸⡇⠀⠀⠀⠀⠀⠀⠀⢸⣿⣶⢶⣶⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣄⣠⣾⠿⠋⠁⠀⠀⠀⠀⠀⠀⠙⢿⣷⡄⠀⠀⠀⠀⠀⠀⣿⣇⠀⢸⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⢻⣷⣄⠉⠉⢙⣿⣄⠀⠀⠀⠘⣿⣄⣠⣤⡶⠾⠷⢿⣦⠀⠀⠀⠀⠀⠀⠀⠀⣿⡁⠀⠈⢿⣦⣄⡀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⣀⣀⣀⣀⣀⡀⢀⣀⣿⣿⡟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠀⠀⠀⠀⠀⠀⠀⢸⣿⠀⠀⣿⣿⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⡿⠀⠀⠉⠛⠛⠛⠛⠛⢿⣦⡀⠀⠀⠈⠛⠋⠁⠀⠀⢤⣄⣿⡇⠀⠀⠀⠀⠀⠀⠀⣿⡇⠀⠀⣼⡿⠿⢿⣆⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⢀⣠⣶⡿⠟⠛⠛⠛⠛⠻⢿⣿⣿⡛⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣼⡿⠀⠀⠘⢿⣷⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⢿⣶⠀⠀⠀⠀⠀⠀⠀⠀⠉⠻⣿⣄⠀⠀⠀⠀⠀⢀⣿⣷⣤⣾⡟⠀⠀⣸⡿⠀⠀⠀⠀⠀");
        System.out.println("⠀⣠⣾⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠈⠻⣿⣦⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣰⣿⠇⠀⠀⠀⠈⢻⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣰⣿⣿⣷⡀⠀⠀⢀⠀⠀⠀⠀⠀⠀⢸⡟⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⠀⠀⠀⠀⠀⣼⣿⡉⠉⠻⠿⠶⣾⠟⠁⠀⠀⠀⠀⠀");
        System.out.println("⢀⣿⠏⠀⣀⣀⣀⣀⣀⠀⠀⠀⠀⠀⠀⠈⢻⣧⡀⠀⠀⠀⠀⠀⠀⠀⠀⣀⠀⠀⠀⠀⠀⠀⢀⣴⣿⠋⠀⠀⠀⠀⠀⠀⢹⣿⡆⠀⠀⠀⠀⢶⣤⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡀⢻⣿⣦⣄⣿⡇⠀⠀⠀⠀⠀⢸⣧⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣴⡿⠀⠀⠀⠀⣰⣿⠛⢿⣷⣦⣤⡾⠟⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⢸⣿⣾⠟⠛⠉⠉⠙⠛⠻⢷⣦⣀⠀⠀⠀⠀⠻⣷⡀⠀⠀⠀⠀⠀⢀⣾⡿⠁⠀⠀⢀⣠⣴⣿⠿⣿⣄⠀⠀⠀⠀⠀⠀⠈⣿⣷⠀⠀⠀⠀⠀⠙⠻⢿⣷⣶⣦⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠹⣿⣧⠀⠹⣿⣿⣿⡇⠀⠀⠀⠀⠀⠈⢿⣦⡀⠀⠀⠀⠀⠀⠀⠀⣰⣿⠀⠀⠀⢀⣼⣿⢿⣷⣤⣤⣿⠟⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⢸⣿⣵⠾⠛⠛⠛⠛⠻⢶⣤⣈⠻⣷⣄⠀⠀⠀⢹⣷⠀⠀⠀⠀⢠⣿⣿⣧⣶⣶⡾⠿⠟⠋⠁⠀⠙⢿⣧⡀⠀⠀⠀⠀⠀⢻⣿⡄⠀⠀⠀⠀⠀⠀⠀⠈⢻⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢻⣿⡄⠀⠈⠻⣿⡇⠀⠀⠀⠀⠀⠀⠈⠛⢿⣦⣤⣀⣀⣠⣾⠿⠛⠁⠀⣀⣴⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⢹⣿⠃⠀⠀⠀⠀⠀⠀⠀⠈⠛⢷⣌⠻⣦⡀⠀⠀⢻⣧⠀⠀⠀⣿⡟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠻⣿⣆⡀⠀⠀⠀⠘⣿⣧⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⡀⠀⠀⠸⣿⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⠛⠛⠛⠛⠁⣀⣤⣴⣾⠿⠛⢹⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠘⣿⣧⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠻⣧⠙⣷⡀⠀⠀⢻⣧⡀⣸⣿⣿⣦⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠻⠟⢿⣷⣶⣶⣿⣿⡆⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣧⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣧⠀⣤⣾⣿⡆⠀⠀⠀⠀⠀⠀⠀⣾⣿⠿⣶⣿⣿⡿⠟⠛⠉⠁⠀⠀⣾⠿⢿⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠈⢻⣷⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⣷⡘⢷⣄⠀⠀⠻⣿⣿⠏⠈⠻⣷⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢻⣷⠈⢻⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⢻⣿⡆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢻⣿⣾⣿⠁⠻⠿⣶⣤⣤⣤⣤⣤⣼⣿⠻⣷⣿⠋⠻⣧⣤⣤⣤⣤⣤⣶⡿⠃⠀⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠉⠻⣷⣦⣀⠀⠀⠀⢀⣀⣀⣠⣼⢿⣌⠻⣧⠀⢰⣿⠇⠀⠀⠀⠘⢿⣷⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⠀⠀⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⢿⣿⣿⣦⣄⠀⠀⠀⠀⠉⠉⠉⠁⠀⢀⣿⣿⣧⣤⣀⠀⠀⠀⠀⠀⠀⣀⣤⣾⠿⠟⠛⠛⠻⢿⣶⣄⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠙⠻⢿⣾⣛⠛⠉⠉⠁⠀⠀⠻⣆⣿⣷⣿⠟⠀⠀⠀⠀⠀⠀⠙⢿⣷⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣸⣿⠀⠀⣿⣿⣿⡄⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⣿⣿⣿⠿⠶⠶⣦⣤⣀⠀⠰⠶⣾⣿⠋⣼⡿⠉⠉⠀⠀⠀⠀⠈⠿⠛⠉⠀⠀⠀⠀⠀⠀⠀⠙⢿⣷⡀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⠻⣷⣤⣄⣀⠀⣀⣠⣿⡿⠋⠀⠀⠀⠀⠀⢠⣶⣶⣶⡶⠿⠿⠿⠿⣿⣦⣄⠀⠀⠀⠀⢠⣿⡏⠀⠀⣻⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀⠀⠀⢿⣿⣄⣀⣤⣄⡀⠀⠀⠀⠀⣀⣀⡀⠀⠀⠀⠙⢿⣿⣆⠀⠀⠀⣈⣉⣁⣤⣤⣼⣿⣾⣿⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⡇⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠛⠛⠛⠛⠋⠀⠀⠀⠀⠀⠀⣴⣿⠋⠀⠀⠀⠀⠀⠀⠀⠀⠙⠿⣷⣿⣿⠿⠿⠿⣶⣿⣿⣿⣿⠿⣿⣶⣶⣤⣀⣤⣴⣶⣶⠿⠿⠟⠛⠛⠛⠛⢿⣷⣦⣄⣸⣿⠛⠻⠿⠿⣿⣿⣿⣿⣿⣾⣿⣿⡛⠛⠛⠋⠉⠉⠁⠈⠙⠻⣷⣦⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⡇⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣾⡿⠁⠀⠀⠀⠀⠀⣠⡀⠀⠀⠀⠀⠈⢻⣿⡆⠀⠀⠀⠀⠀⣿⣿⣶⣶⣤⣭⣿⣿⣿⣯⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠙⠻⢿⣷⡄⠀⠀⠀⠀⠀⠀⠉⠉⠙⢻⣿⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⠻⣿⣦⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣾⠟⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⡟⠀⠀⠀⠀⠀⠀⢰⣿⣿⣶⣄⡀⠀⣰⣿⡟⠀⠀⠀⠀⠀⢸⣿⣿⣏⠀⠈⠉⠉⠙⠛⣿⡏⠀⠀⠀⠀⣶⣤⣄⡀⠀⠀⠀⠀⢸⣿⠁⠀⠀⠀⣀⡀⠀⠀⠀⠀⣾⡟⠀⠀⠀⠀⢰⣶⣤⣄⡀⠀⠀⠀⠀⣿⣿⠶⠦⢤⣤⣤⣤⣤⡶⠶⠶⠾⢻⣿⡇⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣦⣀⠀⠀⠀⠀⠈⠛⢿⣿⣿⣾⣿⣿⠁⠀⠀⠀⠀⠀⣾⣿⣿⣿⠀⠀⠀⠀⠀⢠⣿⠃⠀⠀⠀⠀⣿⣿⣿⡿⠀⠀⠀⠀⣼⣿⠀⠀⠀⢠⣿⣿⣿⣶⣦⣴⣿⡇⠀⠀⠀⠀⢸⣿⣿⣿⠁⠀⠀⠀⢠⣿⡿⠿⢶⣶⣤⣤⣤⣤⣤⣴⣶⣾⠿⠛⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠿⣿⣿⠿⣿⣷⣦⣄⠀⠀⠀⠀⠉⠛⢿⣿⣿⡄⠀⠀⠀⠀⠀⣿⣿⣿⣿⠀⠀⠀⠀⠀⣸⣿⡀⠀⠀⠀⠀⢿⠿⠿⠃⠀⠀⠀⢀⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣿⣇⠀⠀⠀⠀⠸⠿⠿⠛⠀⠀⠀⠀⣸⣿⠇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣼⡿⠋⠀⠈⠻⣿⣿⣿⡆⠀⠀⠀⠀⠀⠉⣿⡿⠀⠀⠀⠀⢸⣿⣿⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣤⣿⠟⠁⠀⠀⠀⣠⣤⣀⣀⣀⣼⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣾⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣾⣿⡁⠀⠀⠀⠀⠈⠙⠋⠀⠀⠀⠀⠀⠀⣸⣿⠁⠀⠀⠀⠀⠈⠉⠉⠉⠉⠀⠀⠀⠀⢠⣿⣿⡇⠀⠀⠀⠀⢠⣤⣤⣤⣴⣿⣿⡇⠀⠀⠀⠀⠀⢸⣿⡿⠿⠿⠟⢻⣿⣿⠀⠀⠀⠀⠐⣦⠀⠀⠀⠀⠙⢿⣿⣯⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣰⣿⣿⣷⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣾⣿⣿⣿⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡄⠀⠀⠀⠀⣿⣷⡀⠀⠀⠀⠀⠈⢻⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⣀⣀⡀⠙⢿⣿⣿⣿⣶⣄⣀⣀⣀⣀⣀⣀⣀⣴⣿⣿⣿⣿⣿⣷⣤⣀⣀⣀⣀⣀⣀⣀⣠⣾⣿⣿⣿⣿⣿⣄⣀⣀⣀⣸⣿⣿⣿⣿⣿⣿⣿⣦⣤⣤⣀⣀⣀⣀⣀⣀⣀⣀⣀⣿⣿⣇⠀⢀⣀⣀⣿⣿⣷⣄⣀⣤⣴⣾⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⡿⠿⠿⠿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⡿⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⠋⠉⠙⠛⠛⠻⣿⣿⣿⣿⣿⣿⡟⠉⠉⠉⠛⠛⠛⠛⠛⠻⢿⣿⣿⣿⣿⠟⠛⠛⠉⠉⠉⠀⠀⠀⠀⠀⠀⠀⠙⠻⢿⣿⣿⣿⣿⣿⡿⠀⠉⠉⠛⠛⠻⠿⣿⣿⣿⣿⣿⣿⠟⠛⠛⠛⠿⠿⠿⢿⣿⣶⣶⣶⣦⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣾⡿⠁⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⣿⣿⣿⣿⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⡿⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠙⣿⣷⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣾⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⢻⣿⠃⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⣤⣄⣀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⢿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⡿⠀⠀⠀⠀⠀⢰⣶⣦⠀⠀⠀⠀⠀⢿⣿⣿⣧⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠹⣿⣧⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣸⣿⠏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣿⠃⠀⠀⠀⠀⠀⣾⣿⣿⡀⠀⠀⠀⠀⠘⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⢰⣿⣿⡇⠀⠀⠀⠀⠀⠀⢠⣿⡇⠀⠀⠀⠀⠀⠀⠀⣾⣷⣶⣦⣤⡀⠀⠀⠀⠀⠀⠀⠘⢿⣷⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢰⣿⡟⠀⠀⠀⠀⠀⠀⠀⣠⡄⠀⠀⠀⠀⠀⢀⣄⠀⠀⠀⠀⠀⠀⠘⣿⣏⠀⠀⠀⠀⠀⢀⣿⣿⣿⣇⠀⠀⠀⠀⠀⢹⣿⣿⡄⠀⠀⠀⠀⠀⠀⠛⠛⠛⠉⠀⠀⠀⠀⠀⢀⣾⣿⣿⡇⠀⠀⠀⠀⠀⠀⣸⣿⠃⠀⠀⠀⠀⠀⢀⣾⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⣸⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⡟⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⡄⠀⠀⠀⣠⣾⣿⠀⠀⠀⠀⠀⠀⠀⢿⣿⡀⠀⠀⠀⠀⠈⠉⠉⠉⠉⠀⠀⠀⠀⠀⠀⢻⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣤⣶⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⠀⠘⢿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⢀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⡿⠁⠀⠀⠀⠀⠀⠀⠀⣾⣿⣿⣿⡄⢀⣴⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠸⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣷⠀⠀⠀⠀⠀⠀⣤⠀⠀⠀⠀⠀⠈⠻⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⢰⣿⣿⡀⠀⠀⠀⠀⠀⠀⠀⠙⢿⠿⠟⠋⠁⠀⠀⠀⠀⠀⠀⣸⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣾⣿⠃⠀⠀⠀⠀⠀⠀⠀⢰⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⢀⣀⣀⣠⣤⣤⠀⠀⠀⠀⠀⠀⢹⣿⣆⠀⠀⠀⠀⠀⣿⣷⡀⠀⠀⠀⠀⠀⠈⠙⢿⣿⣿⡄⠀⠀⠀⠀⠀⣸⣿⣿⣧⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⣧⣤⣀⠀⠀⠀⠀⠀⢀⣿⣿⡟⠙⢿⣿⣿⣿⠟⢻⣿⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⡄⠀⠀⢸⣿⣿⣿⣿⣿⣿⡄⠀⠀⠀⠀⠀⠀⢻⣿⡄⠀⠀⠀⠀⣿⣿⣷⣄⠀⠀⠀⠀⠀⠀⠀⣹⣿⣿⠆⠀⠀⠀⠀⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣼⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣶⣤⣄⡀⣼⣿⣿⠁⠀⠈⢿⡿⠁⠀⢸⣿⡇⠀⠀⠀⠀⢀⣀⣀⣼⣿⣧⠀⠀⣾⣿⣿⣿⡿⣿⣿⣇⠀⠀⢀⣀⣠⣤⣼⣿⣷⠀⠀⠀⢀⣽⣿⣿⣿⣦⠀⢀⣠⣴⣶⣿⣿⣿⠋⠀⠀⠀⠀⣰⣿⡿⢹⣿⣿⣷⣦⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⣀⣤⣶⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀⢸⣿⣷⣶⣶⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠁⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⢿⣿⣿⣿⣿⣿⣿⣿⣶⣦⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⠟⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠙⠻⠿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⡿⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠈⢻⣿⣿⣿⣿⠿⠛⠋⣿⣿⣿⣿⣿⣿⣿⣿⣿⠁⠀⠈⠙⠛⠻⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠛⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢉⣛⡃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠿⠿⠛⠛⠋⠉⠉⠀⠀⠀⠀⠉⠉⣙⢛⠃⠀⠀⠀⠀⠘⣋⡉⠉⠀⠀⠀⠀⠉⠉⠉⠉⠉⠁⠀⠀⠀⠀⠀⠙⣛⡉⠀⠀⠀⠀⠙⠋⠉⠉⠉⠉⠉⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠙⠛⠻⠿⠿⠛⢋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
    }
    public static void exibeTelaFinal(){
        System.out.println("");
        System.out.println("                                                    ⢀⣤⠶⠚⠛⠛⠛⠛⠛⠛⠛⠛⠛⠛⠛⠛⠛⠛⠛⠛⠛⠛⠛⠛⠛⠛⠓⠶⣄⠀");
        System.out.println("                                                    ⣾⠁⠀⣿⣦⢸⡇⣛⡀⣀⢀⡀⢴⡦⢀⡤⣀⢀⣀⢀⡀⢀⡀⣶⠀⡠⢄⠀⠘⣧");
        System.out.println("                                                    ⢿⡀⠀⣿⠈⢿⡇⢿⠇⣿⠀⣿⢸⡇⠻⣏⡭⠸⡇⠸⡇⠻⣄⣿⠸⢇⡸⠇⢠⡟");
        System.out.println("                                                    ⠈⠻⠶⣤⣤⣤⣤⣤⣤⣤⣤⣤⣤⣤⣤⣤⣤⣤⣤⣤⣤⣤⣤⣤⣤⣤⣤⠶⠋⠀");
        System.out.println("");
        System.out.println("                                                    ⠀⠀⠀⣀⣴⣶⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⢸⣿⣿⣿⣿⣿⣿⣶⣦⣀⠀⠀⠀");
        System.out.println("                                                    ⠀⢀⣾⣿⡿⠛⠉⠉⠉⠉⠉⠉⣿⣿⡇⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⡄⠀");
        System.out.println("                                                    ⢀⣿⣿⠏⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡇⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡀");
        System.out.println("                                                    ⢸⣿⡿⠀⠀⣠⣶⣿⣷⣦⠀⠀⣿⣿⡇⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇");
        System.out.println("                                                    ⢸⣿⡇⠀⠀⣿⣿⣿⣿⣿⡇⠀⣿⣿⡇⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇");
        System.out.println("                                                    ⢸⣿⡇⠀⠀⠙⠿⣿⡿⠟⠀⠀⣿⣿⡇⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇");
        System.out.println("                                                    ⢸⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡇⠀⠀⢸⣿⣿⣿⣿⠿⠿⢿⣿⣿⣿⣿⡇");
        System.out.println("                                                    ⢸⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡇⠀⠀⢸⣿⣿⡟⠁⠀⠀⠀⠙⣿⣿⣿⡇");
        System.out.println("                                                    ⢸⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡇⠀⠀⢸⣿⣿⡇⠀⠀⠀⠀⠀⣿⣿⣿⡇");
        System.out.println("                                                    ⢸⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡇⠀⠀⢸⣿⣿⣿⣦⣀⣀⣠⣾⣿⣿⣿⡇");
        System.out.println("                                                    ⢸⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡇⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇");
        System.out.println("                                                    ⢸⣿⣷⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡇⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇");
        System.out.println("                                                    ⠈⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡇⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠁");
        System.out.println("                                                    ⠀⠈⢿⣿⣷⣤⣀⣀⣀⣀⣀⣀⣿⣿⡇⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠁⠀");
        System.out.println("                                                    ⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⢸⣿⣿⣿⣿⣿⣿⠿⠟⠉⠀⠀⠀");
        System.out.println("");
        System.out.println("");
        System.out.println("                                                ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⣠⡀⠀");
        System.out.println("                                                ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣤⣤⠀⠀⠀⢀⣴⣿⡶⠀⣾⣿⣿⡿⠟⠛⠁");
        System.out.println("                                                ⠀⠀⠀⠀⠀⠀⣀⣀⣄⣀⠀⠀⠀⠀⣶⣶⣦⠀⠀⠀⠀⣼⣿⣿⡇⠀⣠⣿⣿⣿⠇⣸⣿⣿⣧⣤⠀⠀⠀");
        System.out.println("                                                ⠀⠀⢀⣴⣾⣿⡿⠿⠿⠿⠇⠀⠀⣸⣿⣿⣿⡆⠀⠀⢰⣿⣿⣿⣷⣼⣿⣿⣿⡿⢀⣿⣿⡿⠟⠛⠁⠀⠀");
        System.out.println("                                                ⠀⣴⣿⡿⠋⠁⠀⠀⠀⠀⠀⠀⢠⣿⣿⣹⣿⣿⣿⣿⣿⣿⡏⢻⣿⣿⢿⣿⣿⠃⣼⣿⣯⣤⣴⣶⣿⡤⠀");
        System.out.println("                                                ⣼⣿⠏⠀⣀⣠⣤⣶⣾⣷⠄⣰⣿⣿⡿⠿⠻⣿⣯⣸⣿⡿⠀⠀⠀⠁⣾⣿⡏⢠⣿⣿⠿⠛⠋⠉⠀⠀⠀");
        System.out.println("                                                ⣿⣿⠲⢿⣿⣿⣿⣿⡿⠋⢰⣿⣿⠋⠀⠀⠀⢻⣿⣿⣿⠇⠀⠀⠀⠀⠙⠛⠀⠀⠉⠁⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("                                                ⠹⢿⣷⣶⣿⣿⠿⠋⠀⠀⠈⠙⠃⠀⠀⠀⠀⠀⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("                                                ⠀⠀⠈⠉⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⣤⣤⣴⣶⣦⣤⡀⠀");
        System.out.println("                                                ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⣠⡇⢰⣶⣶⣾⡿⠷⣿⣿⣿⡟⠛⣉⣿⣿⣿⠆");
        System.out.println("                                                ⠀⠀⠀⠀⠀⠀⢀⣤⣶⣿⣿⡎⣿⣿⣦⠀⠀⠀⢀⣤⣾⠟⢀⣿⣿⡟⣁⠀⠀⣸⣿⣿⣤⣾⣿⡿⠛⠁⠀");
        System.out.println("                                                ⠀⠀⠀⠀⣠⣾⣿⡿⠛⠉⢿⣦⠘⣿⣿⡆⠀⢠⣾⣿⠋⠀⣼⣿⣿⣿⠿⠷⢠⣿⣿⣿⠿⢻⣿⣧⠀⠀⠀");
        System.out.println("                                                ⠀⠀⠀⣴⣿⣿⠋⠀⠀⠀⢸⣿⣇⢹⣿⣷⣰⣿⣿⠃⠀⢠⣿⣿⢃⣀⣤⣤⣾⣿⡟⠀⠀⠀⢻⣿⣆⠀⠀");
        System.out.println("                                                ⠀⠀⠀⣿⣿⡇⠀⠀⢀⣴⣿⣿⡟⠀⣿⣿⣿⣿⠃⠀⠀⣾⣿⣿⡿⠿⠛⢛⣿⡟⠀⠀⠀⠀⠀⠻⠿⠀⠀");
        System.out.println("                                                ⠀⠀⠀⠹⣿⣿⣶⣾⣿⣿⣿⠟⠁⠀⠸⢿⣿⠇⠀⠀⠀⠛⠛⠁⠀⠀⠀⠀⠀⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("                                                ⠀⠀⠀⠀⠈⠙⠛⠛⠛⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
    }
}