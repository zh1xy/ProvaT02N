package Objeto;

import java.util.ArrayList;
import java.util.Scanner;

public class Personagem {

    static ArrayList<Personagem> personagens = new ArrayList<>();

    public int id;
    public String nome;
    public String classe;
    public int nivel;
    public boolean vivo;

    public Personagem(int id, String nome, String classe, int nivel, boolean vivo) {

        setId(id);
        setNome(nome);
        setClasse(classe);
        setNivel(nivel);
        setVivo(vivo);

    }

    public static void cadastrarPersonagem(int id, String nome, String classe, int nivel, boolean vivo) {

        Personagem personagem = new Personagem(id, nome, classe, nivel, vivo);
        personagens.add(personagem);

    }

    public static void idPersonagens() {

        for (Personagem personagem : personagens) {

            System.out.println("-----_______-----");
            System.out.println(personagem.getId() + " - " + personagem.getNome());

        }
    }

    public static void listarPersonagens() {

        if (personagens.isEmpty()) {
            System.out.println("Nenhum personagem cadastrado.");
            return;
        }

        for (Personagem personagem : personagens) {

            System.out.println("-----_______-----");
            System.out.println("Id: " + personagem.getId() + " | Nome: " + personagem.getNome() + " | Classe: " + personagem.getClasse() + " | Nivel: " + personagem.getNivel() + " | Vivo: " + personagem.isVivo());

        }
    }

    public static Personagem buscarPersonagem(int id) {

        for (Personagem personagem : personagens) {

            if (personagem.getId() != id) {
                System.out.println("Nenhum personagem com esse ID cadastrado.");
                 return null;

            }

            if (personagem.getId() == id) {
                return personagem;

            }
        }
        return null;

    }

    public static void atualizarPersonagem(Scanner scanner, int id) {

        Personagem personagem = buscarPersonagem(id);

        if (personagem == null) {
            System.out.println("Nenhum personagem com esse ID cadastrado.");
            return;

        }
        personagem.menuPersonagem(scanner);

    }

    public static void removerPersonagem(int id) {

        Personagem personagem = buscarPersonagem(id);

        if (personagem == null) {
            System.out.println("Nenhum personagem com esse ID cadastrado.");
            return;

        }

        if (personagem != null) {
            System.out.println("Você removeu o personagem: " + personagem.getNome());
            personagens.remove(personagem);
        }
    }

    // ============ GETTERS ============

    public int getId() { return id; }

    public String getNome() { return nome; }

    public String getClasse() { return classe; }

    public int getNivel() { return nivel; }

    public boolean isVivo() { return vivo; }

    // ============ SETTERS ============

    public void setId(int id) {

        if (id > 0) this.id = id;

    }

    public void setNome(String nome) {

        if (nome != null && !nome.isBlank()) this.nome = nome;

    }

    public void setClasse(String classe) {

        if (classe != null && !classe.isBlank()) this.classe = classe;

    }

    public void setNivel(int nivel) {

        if (nivel >= 0) this.nivel = nivel;

    }

    public void setVivo(boolean vivo) {

        if (vivo) this.vivo = true;

    }

    // ==================================

    private void menuPersonagem(Scanner scanner) {

        int opcao = 777;

        do {

            System.out.println("----- 👾 MENU PERSONAGEM 👾 -----");
            System.out.println("0 - Sair");
            System.out.println("1 - Atualizar id");
            System.out.println("2 - Atualizar nome");
            System.out.println("3 - Atualizar classe");
            System.out.println("4 - Atualizar nivel");
            System.out.println("5 - Atualizar Status");
            opcao = scanner.nextInt();

            switch (opcao) {

                case 0: break;
                case 1:
                    System.out.println("Insira um ID novo");
                    setId(scanner.nextInt());
                    System.out.println("Você alterou o id para: " + getId());
                    break;
                case 2:
                    System.out.println("Insira um novo nome");
                    setNome(scanner.next());
                    System.out.println("Você alterou o nome para: " + getNome());
                    break;
                case 3:
                    System.out.println("Insira uma nova classe");
                    setClasse(scanner.next());
                    System.out.println("Você alterou a classe para: " + getClasse());
                    break;
                case 4:
                    System.out.println("Insira um nivel");
                    setNivel(scanner.nextInt());
                    System.out.println("Você alterou p nível para: " + getNivel());
                    break;
                case 5:
                    System.out.println("Insira um status (true/false)");
                    setVivo(scanner.nextBoolean());
                    System.out.println("Você alterou o status (vivo) para: " + isVivo());
                    break;
                default:
                    System.out.println("Selecione uma opção válida.");
                    break;

            }
        } while (opcao != 0);
    }
}