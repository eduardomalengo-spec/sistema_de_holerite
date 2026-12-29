import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.time.LocalTime;
import java.util.Scanner;

public class HOLERITE_FUN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<Integer, String> d1 = new HashMap<>();
        Map<String, String> d2 = new HashMap<>();
        Map<String, Double> d3 = new HashMap<>();
        Map<String, String> d4 = new HashMap<>();

        System.out.println(" BANCO DE DADOS ");
        System.out.println(" BLOCO 1 ");

        d1.put(1, " Eduardo ");
        d1.put(2, " Julia ");
        d1.put(3, " Alberto ");
        d1.put(4, " Ana ");

        System.out.println("=======================");

        d2.put(" eduardo@gmail.com ", "SENHA: [{SE:*************1}]");
        d2.put(" juliaalmeida@gmail.com ", " SENHA: [{SE:**********2}] ");
        d2.put(" albertosantos23@hotmail.com ", " SENHA: [{SE:*****3}] ");
        d4.put(" anaalmeidasantos@Outlook.com.br ", " SENHA: [{E:********4}] ");

        System.out.println("=======================");

        d3.put(" Eduardo ", 1234.34);
        d3.put(" Julia ", 5678.90);
        d3.put(" Alberto ", 1112.13);
        d3.put(" Ana ", 1415.16);

        System.out.println("=======================");

        d4.put(" Eduardo ", "HS: 08:30 | INT: 10:15 | 11:15 | SAI: 14:30 ");
        d4.put(" Julia ", "HS: 09:00 | INT: 12:00 | 13:00 | SAI: 16:00 ");
        d4.put(" Alberto ", "HS: 10:20 | INT: 13:30 | 14:30 | SAI: 17:00 ");
        d4.put(" Ana ", "HS: 13:30 | INT: 16:30 | 17:30 | SAI: 20:20 ");
        
         System.out.println("=======================");

        String nome = "";
        int id = 0;
        String email = "";
        String senha = "";
        double salario = 0.0;
        String nome1 = "";
        int id2 = 0;
        String email1 = "";
        String minhaSenha = "";
        String nome2 = "";
        int id3 = 0;
        double sal2 = 0.0;

        String novaSenha1 = "";
        String novaSenha2 = "";
        String novaSenha3 = "";
        String novaSenha4 = "";

        System.out.print("ENTRAR | CADASTRAR: ");
        String enter_cad = sc.nextLine();
        if(enter_cad.equals("ENTRAR")) {
            System.out.print("NOME: ");
            nome = sc.nextLine();
            if(nome.equals("Eduardo")) {
                System.out.println(" CORRETO | AGUARDE... ");
            }
            else if(nome.equals("Julia")) {
                System.out.println(" CORRETO | AGUARDE... ");
            }/// perdao kkkkk
            else if(nome.equals("Alberto")) {
                System.out.println(" CORRETO | AGUARDE... ");
            }
            else if(nome.equals("Ana")) {
                System.out.println(" CORRETO | AGUARDE... ");
            }
            else { System.out.println("NOME INCORRETO, FAVOR DIGITE NOVAMENTE OU TENTE MAIS TARDE ! "); }

            System.out.print("ID: ");
            id = sc.nextInt();
            sc.nextLine();
            if(id == 1) {
                System.out.println(" CORRETO | AGUARDE... ");
            }
            else if(id == 2) {
                System.out.println(" CORRETO | AGUARDE... ");
            }
            else if(id == 3) {
                System.out.println(" CORRETO | AGUARDE... ");
            }
            else if(id == 4) {
                System.out.println(" CORRETO | AGUARDE... ");
            }
            else { System.out.println("ID INCORRETO, FAVOR DIGITE NOVAMENTE OU TENTE MAIS TARDE ! "); }

            System.out.print("EMAIL: ");
            email = sc.nextLine();
            if(email.equals("eduardo@gmail.com")) {
                System.out.println(" CORRETO | AGUARDE... ");
            }
            else if(email.equals("juliaalmeida@gmail.com")) {
                System.out.println(" CORRETO | AGUARDE... ");
            }
            else if(email.equals("albertosantos23@hotmail.com")) {
                System.out.println(" CORRETO | AGUARDE... ");
            }
            else if(email.equals("anaalmeidasantos@Outlook.com.br")) {
                System.out.println(" CORRETO | AGUARDE... ");
            }
            else { System.out.println("EMAIL INCORRETO, FAVOR DIGITE NOVAMENTE OU TENTE MAIS TARDE ! "); }

            System.out.print("SENHA: ");
            senha = sc.nextLine();
            if(senha.equals("*************1")) {
                System.out.println(" CORRETO | AGUARDE... ");
            }
            else if(senha.equals("**********2")) {
                System.out.println(" CORRETO | AGUARDE... ");
            }
            else if(senha.equals("*****3")) {
                System.out.println(" CORRETO | AGUARDE... ");
            }
            else if(senha.equals("********4")) {
                System.out.println(" CORRETO | AGUARDE... ");
            }
            else {
                System.out.println("SENHA INCORRETA, FAVOR DIGITE NOVAMENTE OU TENTE MAIS TARDE ! ");
                System.out.print("ESQUECEU A SENHA? ");
                String s_n = sc.nextLine();
                if(s_n.equals("sim")) {
                    System.out.print("SEU EMAIL: ");
                    String novoEmail = sc.nextLine();
                    if(novoEmail.equals("eduardo@gmail.com")) {
                        System.out.print("DIGITE O TOKEN QUE ENVIAMOS PARA ESTE EMAIL: " + novoEmail + " ! ");
                        String token1 = sc.nextLine();
                        if(token1.equals("UU776") || token1.equals("VI*88")) {
                            System.out.print("NOVA SENHA; ");
                            novaSenha1 = sc.nextLine();
                            d2.remove(" SENHA: [{SE:*************1}] ");
                            d2.put(" eduardo@gmail.com ", novaSenha1);
                            System.out.println(d2.values());
                        }
                        else { System.out.print("TOKEN INCORRETO, POR FAVOR, TENTE NOVAMENTE ! "); return;  }
                    }
                    else if(novoEmail.equals("juliaalmeida@gmail.com")) {
                        System.out.print("DIGITE O TOKEN QUE ENVIAMOS PARA ESTE EMAIL: " + novoEmail + " ! ");
                        String token2 = sc.nextLine();
                        if(token2.equals("h5%#9") || token2.equals("mm4455")) {
                            System.out.print("NOVA SENHA; ");
                            novaSenha2 = sc.nextLine();
                            d2.remove("SENHA: [{SE:**********2}]");
                            d2.put(" juliaalmeida@gmail.com ", novaSenha2);
                            System.out.println(d2.values());
                        }
                        else { System.out.print("TOKEN INCORRETO, POR FAVOR, TENTE NOVAMENTE ! "); return;  }
                    }
                    else if(novoEmail.equals("albertosantos23@hotmail.com")) {
                        System.out.print("DIGITE O TOKEN QUE ENVIAMOS PARA ESTE EMAIL: " + novoEmail + " ! ");
                        String token3 = sc.nextLine();
                        if(token3.equals("JMK12") || token3.equals("IN78*0")) {
                            System.out.print("NOVA SENHA; ");
                            novaSenha3 = sc.nextLine();
                            d2.remove(" SENHA: [{SE:*****3}] ");
                            d2.put(" albertosantos23@hotmail.com ", novaSenha3);
                            System.out.println(d2.values());
                        }
                        else { System.out.print("TOKEN INCORRETO, POR FAVOR, TENTE NOVAMENTE ! "); return; }
                    }
                    else if(novoEmail.equals("anaalmeidasantos@Outlook.com.br")) {
                        System.out.print("DIGITE O TOKEN QUE ENVIAMOS PARA ESTE EMAIL: " + novoEmail + " ! ");
                        String token4 = sc.nextLine();
                        if(token4.equals("0P@TWO") || token4.equals("kloMas")) {
                            System.out.print("NOVA SENHA; ");
                            novaSenha4 = sc.nextLine();
                            d2.remove(" SENHA: [{E:********4}] ");
                            d2.put(" anaalmeidasantos@Outlook.com.br ", novaSenha4);
                            System.out.println(d2.values());
                        }
                        else { System.out.print("TOKEN INCORRETO, POR FAVOR, TENTE NOVAMENTE ! "); return ; }
                    }
                    else { System.out.println("EMAIL INVALIDO! DIGITE O EMAIL CORRETO OU TENTE NOVAMENTE MAIS TARDE ! "); return; }
                }
            }
        }
        else if(enter_cad.equals("CADASTRAR")) {
            System.out.print("SEU NOME: ");
            nome1 = sc.nextLine();

            System.out.print("ESCOLHA UM ID: (1,2,3...)");
            id2 = sc.nextInt();
            sc.nextLine();

            System.out.print("SEU EMAIL POR FAVOR: ");
            email1 = sc.nextLine();

            System.out.print("CRIE UMA SENHA: ");
            minhaSenha = sc.nextLine();

            System.out.println(" OBRIGADO ! ");
            System.out.println(" CERREGANDO ! ");
        }
        else { System.out.println(" ERROR | DIGITE NOVAMENTE ! | ERROR-CODE:sintaxErrorMain "); return; }

        System.out.println(" BLOCO 2 ");

        ArrayList<String> dd1 = new ArrayList<>();
        ArrayList<Integer> dd2 = new ArrayList<>();
        ArrayList<Double> dd3 = new ArrayList<>();

        dd1.add("Eduardo");
        dd1.add("Julia");
        dd1.add("Alberto");
        dd1.add("Ana");

        System.out.println("=====================================");

        dd2.add(1);
        dd2.add(2);
        dd2.add(3);
        dd2.add(4);
        
        System.out.println("=====================================");

        dd3.add(1234.34);
        dd3.add(5678.90);
        dd3.add(1112.13);
        dd3.add(1415.16);
        
        System.out.println("=====================================");


        System.out.print("SEU NOME: ");
        nome2 = sc.nextLine();
        if(nome2.equals("Eduardo")) {
            System.out.println(" CORRETO ! AGUARDE PARA A PROXIMA PERGUNTA... ");
        }
        else if(nome2.equals("Julia")) {
            System.out.println(" CORRETO ! AGUARDE PARA A PROXIMA PERGUNTA... ");
        }
        else if(nome2.equals("Alberto")) {
            System.out.println(" CORRETO ! AGUARDE PARA A PROXIMA PERGUNTA... ");
        }
        else if(nome2.equals("Ana")) {
            System.out.println(" CORRETO ! AGUARDE PARA A PROXIMA PERGUNTA... ");
        }
        else { System.out.println(" ERROR | DIGITE NOVAMENTE ! | ERROR-CODE:sintaxErrorMain "); return; }

        System.out.print("SEU ID: ");
        id3 = sc.nextInt();
        sc.nextLine();
        if(id3 == 1) {
            System.out.println(" CORRETO ! AGUARDE PARA A PROXIMA PERGUNTA... ");
        }
        else if(id3 == 2) {
            System.out.println(" CORRETO ! AGUARDE PARA A PROXIMA PERGUNTA... ");
        }
        else if(id3 == 3) {
            System.out.println(" CORRETO ! AGUARDE PARA A PROXIMA PERGUNTA... ");
        }
        else if(id3 == 4) {
            System.out.println(" CORRETO ! AGUARDE PARA A PROXIMA PERGUNTA... ");
        }
        else { System.out.println(" ERROR | DIGITE NOVAMENTE ! | ERROR-CODE:sintaxErrorMain "); return; }

        System.out.print("SALARIO DO FUNCIONARIO " + nome2 + ": ");
        sal2 = sc.nextDouble();
        sc.nextLine();
        if(sal2 == 1234.34) {
            System.out.println(" CONCLUIDO ! AGUARDE... ");
        }
        else if(sal2 == 5678.90) {
            System.out.println(" CONCLUIDO ! AGUARDE... ");
        }
        else if(sal2 == 1112.13) {
            System.out.println(" CONCLUIDO ! AGUARDE... ");
        }
        else if(sal2 == 1415.16) {
            System.out.println(" CONCLUIDO ! AGUARDE... ");
        }
        else { System.out.println(" ERROR | DIGITE NOVAMENTE ! | ERROR-CODE:sintaxErrorMain "); return; }

        System.out.println(" BLOCO 3 ");

        System.out.print("HORARIO ENTRADA 1: ");
        LocalTime h1 = LocalTime.parse(sc.nextLine());

        System.out.print("HORARIO SAIDA 1: ");
        LocalTime s1 = LocalTime.parse(sc.nextLine());

        System.out.print("HOARIO ENTRADA 2: ");
        LocalTime h2 = LocalTime.parse(sc.nextLine());

        System.out.print("HORARIO FINAL 2: ");
        LocalTime s2 = LocalTime.parse(sc.nextLine());

        System.out.println(" BANCO DE DADOS DE HORARIO RELAÇÃO DE DADOS: ");

        LocalTime H_FE1 = LocalTime.parse("08:30");
        LocalTime H_SA1 = LocalTime.parse("14:30");

        LocalTime H_FE2 = LocalTime.parse("09:00");
        LocalTime H_SA2 = LocalTime.parse("16:00");

        LocalTime H_FE3 = LocalTime.parse("10:20");
        LocalTime H_SA3 = LocalTime.parse("17:00");

        LocalTime H_FE4 = LocalTime.parse("13:30");
        LocalTime H_SA4 = LocalTime.parse("20:20");

        if(h1.isAfter(H_FE1) || s2.isAfter(H_SA1)) {
            System.out.println("VOCÊ ESTÁ COM O HORARIO INCORETO ! VERIFIQUE O HORARIO CORRETO COM O RH DE SUA EMPRESA ! ");
            System.out.println(" RELATORIO FINAL:  ");
            System.out.println("FUNCIONARIO: " + nome + " | " + nome1 + " | ID: " + id + " | EMAIL: " + email + " | " + email1 + " | ");
            System.out.println("NOME: " + nome2 + " | ID: " + id3 + " | ");
            System.out.printf("SALARIO: %.2f", sal2 * 10 / 100 - sal2);
        }
        else if(h1.isAfter(H_FE2) || s2.isAfter(H_SA2)) {
            System.out.println("VOCÊ ESTÁ COM O HORARIO INCORETO ! VERIFIQUE O HORARIO CORRETO COM O RH DE SUA EMPRESA ! ");
            System.out.println(" RELATORIO FINAL:  ");
            System.out.println("FUNCIONARIO: " + nome + " | " + nome1 + " | ID: " + id + " | EMAIL: " + email + " | " + email1 + " | ");
            System.out.println("NOME: " + nome2 + " | ID: " + id3 + " | ");
            System.out.printf("SALARIO: %.2f", sal2 * 10 / 100 - sal2);
        }
        else if(h1.isAfter(H_FE3) || s2.isAfter(H_SA3)) {
             System.out.println("VOCÊ ESTÁ COM O HORARIO INCORETO ! VERIFIQUE O HORARIO CORRETO COM O RH DE SUA EMPRESA ! ");
            System.out.println(" RELATORIO FINAL:  ");
            System.out.println("FUNCIONARIO: " + nome + " | " + nome1 + " | ID: " + id + " | EMAIL: " + email + " | " + email1 + " | ");
            System.out.println("NOME: " + nome2 + " | ID: " + id3 + " | ");
            System.out.printf("SALARIO: %.2f", sal2 * 10 / 100 - sal2);
        }
        else if(h1.isAfter(H_FE4) || s2.isAfter(H_SA4)) {
             System.out.println("VOCÊ ESTÁ COM O HORARIO INCORETO ! VERIFIQUE O HORARIO CORRETO COM O RH DE SUA EMPRESA ! ");
            System.out.println(" RELATORIO FINAL:  ");
            System.out.println("FUNCIONARIO: " + nome + " | " + nome1 + " | ID: " + id + " | EMAIL: " + email + " | " + email1 + " | ");
            System.out.println("NOME: " + nome2 + " | ID: " + id3 + " | ");
            System.out.printf("SALARIO: %.2f", sal2 * 10 / 100 - sal2);
        }
        else {
            System.out.println(" | VOCÊ ESTÁ NO PRAZO ! PARABÉNS  " + nome1 + " ! | ");
            System.out.println("FUNCIONARIO: " + nome + " | " + nome1 + " | ID: " + id + " | EMAIL: " + email + " | " + email1 + " | ");
            System.out.println("NOME: " + nome2 + " | ID: " + id3 + " | ");
            System.out.printf("SALARIO: %.2f", sal2, " | ");
            return;
        }
    }

}