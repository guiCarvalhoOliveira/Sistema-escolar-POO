package Educacao;

import java.util.ArrayList;
import java.util.Scanner;

public class Escola {

        ArrayList<Aluno> alunos = new ArrayList<Aluno>();


        Scanner input = new Scanner(System.in);

        public void menu() {

            int escolha;
            do {
                System.out.println("1 - Cadastro de alunos");
                System.out.println("2 - Listar alunos");
                System.out.println("3 - Mostrar Aprovados");
                System.out.println("4 - Inserir nota");
                System.out.println("5 - Sair");
                System.out.println();
                System.out.print("Escolha: ");

                escolha = input.nextInt();
                input.nextLine();
                switch (escolha) {
                    case 1:
                        cadastrarAluno();
                        break;
                    case 2:
                        listarAluno();
                        break;
                    case 3:
                        mostrarAprovados();
                        break;
                    case 4:
                        inserirNota();
                        break;
                    default:

                }
            } while (escolha != 5);
        }


    private void cadastrarAluno(){
        System.out.print("Digite o nome do aluno: ");
        String nome = input.nextLine();
        while(nome.isEmpty()){
            System.out.print("Insira um nome: ");
            nome = input.nextLine();
        }
        System.out.print("Digite a matrícula do aluno: ");
        int matricula = input.nextInt();
        while(matricula < 0){
            System.out.print("Insira uma matrícula maior que 0: ");
            matricula = input.nextInt();
        }
        Aluno aluno = new Aluno(nome, matricula,0,0 );
        System.out.println("Aluno cadastrado!");
        System.out.println();
        alunos.add(aluno);
    }
    private void listarAluno(){
        System.out.println("Lista Alunos: ");
        for(Aluno aluno : alunos){
            System.out.println(aluno.toString());
        }
        System.out.println();
    }


    private void inserirNota(){

        System.out.print("Matrícula do aluno: ");
        int matricula = input.nextInt();
        boolean existe = false;
        for(Aluno aluno : alunos){


            if(aluno.getMatricula() == matricula){

                System.out.print("Nota 1: ");
                double nota1 = input.nextDouble();

                System.out.print("Nota 2: ");
                double nota2 = input.nextDouble();
                input.nextLine();

                aluno.setNota1(nota1);
                aluno.setNota2(nota2);

                System.out.println("Notas inseridas!");
                existe = true;
            }

        }

        if(!existe){
            System.out.println("Aluno não encontrado.");

        }

    }

        private void mostrarAprovados(){
          System.out.println("Alunos Aprovados: ");

          for(Aluno aluno : alunos){
              if(aluno.calcularMedia() >= 6){
                  System.out.println(aluno.getNome()+ " foi aprovado!");
              }else {
                  System.out.println(aluno.getNome()+ " não foi aprovado!");
              }
           }
        }






}
