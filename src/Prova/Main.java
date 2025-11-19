package Prova;

import Objeto.Personagem;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        menu(scanner);

    }

    public static void menu(Scanner scanner) {

        int opcao = 777;

        do {

            System.out.println();
            System.out.println("----- ♠️ MENU PRINCIPAL ♠️ -----");
            System.out.println("0 - Sair");
            System.out.println("1 - Cadastrar personagem");
            System.out.println("2 - Listar personagens");
            System.out.println("3 - Atualizar personagem");
            System.out.println("4 - Remover personagem");
            opcao = scanner.nextInt();

            switch (opcao) {

                case 0: break;
                case 1:
                    System.out.println("Digite o id, nome, classe, nivel e status do personagem");
                    Personagem.cadastrarPersonagem(scanner.nextInt(), scanner.next(), scanner.next(), scanner.nextInt(), scanner.nextBoolean());
                    break;
                case 2:
                    Personagem.listarPersonagens();
                    break;
                case 3:
                    System.out.println("Informe o ID do personagem você quer atualizar");
                    Personagem.idPersonagens();
                    Personagem.atualizarPersonagem(scanner, scanner.nextInt());
                    break;
                case 4:
                    System.out.println("Informe o ID do personagem você quer remover");
                    Personagem.idPersonagens();
                    Personagem.removerPersonagem(scanner.nextInt());
                    break;
                default:
                    System.out.println("Selecione uma opção válida");
                    break;

            }

        } while (opcao != 0);
    }
}