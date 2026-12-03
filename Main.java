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
        q3.pergunta = "3. Qual destes personagens é um dos protagonistas de GTA V?";
        q3.opcaoA = "A) Franklin Clinton";
        q3.opcaoB = "B) Niko Bellic";
        q3.opcaoC = "C) Tommy Vercetti";
        q3.opcaoD = "D) Carl Johnson";
        q3.opcaoE = "E) Claude";
        q3.correta = "A";
        questoes.add(q3);

        // Questão 4 - GTA VI
        Questao q4 = new Questao();
        q4.pergunta = "4. Em qual estado fictício se passa GTA VI?";
        q4.opcaoA = "A) San Andreas";
        q4.opcaoB = "B) Liberty";
        q4.opcaoC = "C) Leonida";
        q4.opcaoD = "D) Alderney";
        q4.opcaoE = "E) North Yankton";
        q4.correta = "C";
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
        q6.pergunta = "6. Qual é o nome do bairro onde CJ mora no início de GTA San Andreas?";
        q6.opcaoA = "A) Vice Point";
        q6.opcaoB = "B) Starfish Island";
        q6.opcaoC = "C) Broker";
        q6.opcaoD = "D) Ganton";
        q6.opcaoE = "E) Downtown";
        q6.correta = "D";
        questoes.add(q6);

        // Questão 7
        Questao q7 = new Questao();
        q7.pergunta = "7. Qual personagem é um dos protagonistas de GTA V?";
        q7.opcaoA = "A) Sweet";
        q7.opcaoB = "B) Roman Bellic";
        q7.opcaoC = "C) Michael De Santa";
        q7.opcaoD = "D) Ryder";
        q7.opcaoE = "E) Woozie";
        q7.correta = "C";
        questoes.add(q7);

        // Questão 8
        Questao q8 = new Questao();
        q8.pergunta = "8. Em qual cidade se passa GTA IV?";
        q8.opcaoA = "A) Los Santos";
        q8.opcaoB = "B) Vice City";
        q8.opcaoC = "C) San Fierro";
        q8.opcaoD = "D) Las Venturas";
        q8.opcaoE = "E) Liberty City";
        q8.correta = "E";
        questoes.add(q8);

        // Questão 9
        Questao q9 = new Questao();
        q9.pergunta = "9. Qual personagem de GTA V é conhecido por seu comportamento explosivo?";
        q9.opcaoA = "A) Franklin";
        q9.opcaoB = "B) Trevor";
        q9.opcaoC = "C) Michael";
        q9.opcaoD = "D) Lamar";
        q9.opcaoE = "E) Lester";
        q9.correta = "B";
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
        q11.pergunta = "11. Qual é o protagonista de GTA Vice City?";
        q11.opcaoA = "A) Tommy Vercetti";
        q11.opcaoB = "B) Carl Johnson";
        q11.opcaoC = "C) Niko Bellic";
        q11.opcaoD = "D) Michael De Santa";
        q11.opcaoE = "E) Claude";
        q11.correta = "A";
        questoes.add(q11);

        // Questão 12
        Questao q12 = new Questao();
        q12.pergunta = "12. Qual é o nome do filho de Michael em GTA V?";
        q12.opcaoA = "A) Franklin";
        q12.opcaoB = "B) Jimmy";
        q12.opcaoC = "C) Lamar";
        q12.opcaoD = "D) Dave";
        q12.opcaoE = "E) Trevor";
        q12.correta = "B";
        questoes.add(q12);

        // Questão 13 - GTA VI
        Questao q13 = new Questao();
        q13.pergunta = "13. Qual é o nome da protagonista feminina de GTA VI?";
        q13.opcaoA = "A) Amanda";
        q13.opcaoB = "B) Catalina";
        q13.opcaoC = "C) Lucia Caminos";
        q13.opcaoD = "D) Ashley";
        q13.opcaoE = "E) Mercedes";
        q13.correta = "C";
        questoes.add(q13);

        // Questão 14
        Questao q14 = new Questao();
        q14.pergunta = "14. Qual é o nome do cachorro de Franklin em GTA V?";
        q14.opcaoA = "A) Chop";
        q14.opcaoB = "B) Bullet";
        q14.opcaoC = "C) Rex";
        q14.opcaoD = "D) Buddy";
        q14.opcaoE = "E) Max";
        q14.correta = "A";
        questoes.add(q14);

        // Questão 15
        Questao q15 = new Questao();
        q15.pergunta = "15. Qual é o nome do protagonista de GTA III?";
        q15.opcaoA = "A) Tommy";
        q15.opcaoB = "B) Niko";
        q15.opcaoC = "C) CJ";
        q15.opcaoD = "D) Claude";
        q15.opcaoE = "E) Trevor";
        q15.correta = "D";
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