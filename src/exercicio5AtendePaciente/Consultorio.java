package exercicio5AtendePaciente;

import filas.FilaString;

import java.util.Scanner;

public class Consultorio {
    public static void main(String[] args) {
        Scanner le = new Scanner(System.in);
        FilaString fila = new FilaString();
        fila.init();
        int opcao;
        do {
            System.out.println("1- Insere paciente na fila");
            System.out.println("2- Atende 1 paciente");
            System.out.println("3- Encerra atendimento");
            opcao = le.nextInt();
            switch (opcao) {
                case 1:
                    System.out.print("Informe Nome: ");
                    String nome = le.next();
                    fila.enqueue(nome);
                    break;
                case 2:
                    if (fila.isEmpty()){
                        System.out.println("Não há pacientes aguardando na fila");
                    } else{
                        System.out.println("Paciente: "+ fila.dequeue()+ " será atendido agora");
                    }
                    break;
                case 3:
                    if(!fila.isEmpty()){
                        System.out.println("Há paciente aguardando na fila");
                        opcao = 0;
                    }
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        } while (opcao != 3);
    }
}
