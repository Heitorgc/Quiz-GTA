/*
 * Aluno: Heitor Carvalho
 * Professor: Brenno Pimenta
 * Instituição: UNIFAN - Centro Universitário Alfredo Nasser
 * Projeto: Quiz sobre a franquia Grand Theft Auto (GTA)
 */

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Criando a lista de questões
        ArrayList<Questao> questoes = new ArrayList<>();

        // Questão 1
        Questao q1 = new Questao();
        q1.pergunta = "1. Qual é o nome do protagonista de GTA San Andreas?";
        q1.opcaoA = "A) Tommy Vercetti";
        q1.opcaoB = "B) Niko Bellic";
        q1.opcaoC = "C) Carl Johnson (CJ)";
        q1.opcaoD = "D) Michael De Santa";
        q1.opcaoE = "E) Claude";
        q1.correta = "C";
        questoes.add(q1);

        // Questão 2 - GTA VI
        Questao q2 = new Questao();
        q2.pergunta = "2. Quantos jogos principais da franquia GTA existem até o momento?";
        q2.opcaoA = "A) 5";
        q2.opcaoB = "B) 8";
        q2.opcaoC = "C) 4";
        q2.opcaoD = "D) 9";
        q2.opcaoE = "E) 7";
        q2.correta = "B";
        questoes.add(q2);

        // Questão 3
        Questao q3 = new Questao();
        q3.pergunta = "3. Em qual ano o primeiro Grand Theft Auto foi lançado?";
        q3.opcaoA = "A) 1999";
        q3.opcaoB = "B) 1995";
        q3.opcaoC = "C) 2001";
        q3.opcaoD = "D) 1994";
        q3.opcaoE = "E) 1997";
        q3.correta = "E";
        questoes.add(q3);

        // Questão 4 - GTA VI
        Questao q4 = new Questao();
        q4.pergunta = "4. Qual era o nome original de GTA antes de virar Grand Theft Auto?";
        q4.opcaoA = "A) Police Vs Thieves";
        q4.opcaoB = "B) Race 'n' Chase";
        q4.opcaoC = "C) Dash and Chase";
        q4.opcaoD = "D) Street Hustle";
        q4.opcaoE = "E) Grand Auto";
        q4.correta = "B";
        questoes.add(q4);

        // Questão 5
        Questao q5 = new Questao();
        q5.pergunta = "5. Quem é o protagonista de GTA IV?";
        q5.opcaoA = "A) Trevor Philips";
        q5.opcaoB = "B) Niko Bellic";
        q5.opcaoC = "C) Franklin Clinton";
        q5.opcaoD = "D) CJ";
        q5.opcaoE = "E) Tommy Vercetti";
        q5.correta = "B";
        questoes.add(q5);

        // Questão 6
        Questao q6 = new Questao();
        q6.pergunta = "6. Em qual cidade fictícia se passa a história principal de GTA V?";
        q6.opcaoA = "A) Vice City";
        q6.opcaoB = "B) Liberty City";
        q6.opcaoC = "C) Los Santos";
        q6.opcaoD = "D) Las Venturas";
        q6.opcaoE = "E) Downtown";
        q6.correta = "C";
        questoes.add(q6);

        // Questão 7
        Questao q7 = new Questao();
        q7.pergunta = "7. Quais são os três protagonistas jogáveis de GTA V?";
        q7.opcaoA = "A) Tommy, Lance e Sonny";
        q7.opcaoB = "B) Niko, Roman e Johnny";
        q7.opcaoC = "C) Cesar, Lamar e Claude";
        q7.opcaoD = "D) Michael, Franklin e Trevor";
        q7.opcaoE = "E) CJ, Sweet e Big Smoke";
        q7.correta = "D";
        questoes.add(q7);

        // Questão 8
        Questao q8 = new Questao();
        q8.pergunta = "8. Em qual cidade real a fictícia Vice City foi inspirada?";
        q8.opcaoA = "A) Miami";
        q8.opcaoB = "B) Los Angeles";
        q8.opcaoC = "C) Chicago";
        q8.opcaoD = "D) Las Vegas";
        q8.opcaoE = "E) Nova York";
        q8.correta = "A";
        questoes.add(q8);

        // Questão 9
        Questao q9 = new Questao();
        q9.pergunta = "9. Qual o máximo de estrelas já foi possível alcançar em toda franquia GTA?";
        q9.opcaoA = "A) 7";
        q9.opcaoB = "B) 5";
        q9.opcaoC = "C) 6";
        q9.opcaoD = "D) 4";
        q9.opcaoE = "E) 8";
        q9.correta = "C";
        questoes.add(q9);

        // Questão 10
        Questao q10 = new Questao();
        q10.pergunta = "10. Qual personagem é revelado como traidor de CJ em GTA San Andreas?";
        q10.opcaoA = "A) Sweet";
        q10.opcaoB = "B) Cesar";
        q10.opcaoC = "C) Big Smoke";
        q10.opcaoD = "D) Woozie";
        q10.opcaoE = "E) The Truth";
        q10.correta = "C";
        questoes.add(q10);

        // Questão 11
        Questao q11 = new Questao();
        q11.pergunta = "11. Qual é o nome do cachorro da raça Rottweiler que acompanha Franklin em GTA V?";
        q11.opcaoA = "A) Chop";
        q11.opcaoB = "B) Rex";
        q11.opcaoC = "C) Spike";
        q11.opcaoD = "D) Buster";
        q11.opcaoE = "E) Ruffs";
        q11.correta = "A";
        questoes.add(q11);

        // Questão 12
        Questao q12 = new Questao();
        q12.pergunta = "12. QQual empresa é responsável pela publicação da franquia Grand Theft Auto?";
        q12.opcaoA = "A) Ubisoft";
        q12.opcaoB = "B) Electronic Arts (EA)";
        q12.opcaoC = "C) Activision";
        q12.opcaoD = "D) Rockstar Games";
        q12.opcaoE = "E) Team Cherry";
        q12.correta = "D";
        questoes.add(q12);

        // Questão 13 - GTA VI
        Questao q13 = new Questao();
        q13.pergunta = "13. Qual é o nome da protagonista feminina de GTA VI?";
        q13.opcaoA = "A) Amanda";
        q13.opcaoB = "B) Catalina";
        q13.opcaoC = "C) Mercedes";
        q13.opcaoD = "D) Ashley";
        q13.opcaoE = "E) Lucia";
        q13.correta = "E";
        questoes.add(q13);

        // Questão 14
        Questao q14 = new Questao();
        q14.pergunta = "Quais organizações podem participar das perseguições policiais em GTA V?";
        q14.opcaoA = "A) FBI";
        q14.opcaoB = "B) LSPD";
        q14.opcaoC = "C) NOOSE";
        q14.opcaoD = "D) Todas as alternativas anteriores";
        q14.opcaoE = "E) Nenhuma das alternativas";
        q14.correta = "D";
        questoes.add(q14);

        // Questão 15
        Questao q15 = new Questao();
        q15.pergunta = "15. Qual é a famosa frase que aparece na tela quando o personagem morre em GTA V?";
        q15.opcaoA = "A) Busted (Preso)";
        q15.opcaoB = "B) Wasted (Se fodeu)";
        q15.opcaoC = "C) Failed (Falhou)";
        q15.opcaoD = "D) Game Over (Fim de jogo)";
        q15.opcaoE = "E) Arrested (Detido)";
        q15.correta = "B";
        questoes.add(q15);

        // Início do quiz
        System.out.println("========================================");
        System.out.println("       QUIZ - GRAND THEFT AUTO");
        System.out.println("========================================");
        System.out.println("Responda às 15 perguntas escolhendo A, B, C, D ou E.");
        System.out.println();

        int acertos = 0;

        // Percorrendo todas as questões
        for (Questao questao : questoes) {

            questao.escrevaQuestao();

            String resposta = questao.leiaResposta();

            if (questao.isCorreta(resposta)) {
                acertos++;
            }
        }

        // Calculando o resultado final
        double porcentagem = (acertos * 100.0) / questoes.size();

        System.out.println("========================================");
        System.out.println("           RESULTADO FINAL");
        System.out.println("========================================");
        System.out.println("Total de questões: " + questoes.size());
        System.out.println("Respostas corretas: " + acertos);
        System.out.printf("Porcentagem de acertos: %.2f%%%n", porcentagem);
        System.out.println();
        System.out.println("Obrigado por participar do Quiz GTA!");
        System.out.println("========================================");
    }
}
