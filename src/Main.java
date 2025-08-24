import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Lutador> lutadores = Arrays.asList(
                new Eduardo(new Espada()),
                new Ronan(new Arco()),
                new Francisco(new Cajado()),
                new Matheus(new Espada()),
                new Jaine(new Cajado())
        );

        System.out.println("Lutadores disponíveis:");
        for (int i = 0; i < lutadores.size(); i++)
            System.out.println(i + " - " + lutadores.get(i).getNome());

        System.out.print("Escolha o primeiro lutador: ");
        int id1 = sc.nextInt();
        System.out.print("Escolha o segundo lutador: ");
        int id2 = sc.nextInt();

        Lutador lutador1 = lutadores.get(id1);
        Lutador lutador2 = lutadores.get(id2);

        // --- LOJA ---
        System.out.println("\n--- LOJA ---");
        System.out.println(lutador1.nome + " Você tem " + lutador1.pontosDisponiveis + " pontos para gastar.");
        loja(sc, lutador1);
        System.out.println(lutador2.nome + " Você tem " + lutador2.pontosDisponiveis + " pontos para gastar.");
        loja(sc, lutador2);

        // Ordenar por Agilidade para definir quem começa
        List<Lutador> turno = new ArrayList<>();
        if (lutador1.AGI > lutador2.AGI) turno.addAll(Arrays.asList(lutador1, lutador2));
        else turno.addAll(Arrays.asList(lutador2, lutador1));

        // --- BATALHA ---
        boolean fugiu = false;
        while (lutador1.estaVivo() && lutador2.estaVivo() && !fugiu) {
            for (Lutador l : turno) {
                if (!l.estaVivo()) continue;
                Lutador alvo = l == lutador1 ? lutador2 : lutador1;
                System.out.println("\nTurno de " + l.getNome());
                l.mostrarAtributos();
                System.out.println("Escolha ação: 1-Atacar 2-Poder Especial 3-Defender 4-Fugir");
                int acao = sc.nextInt();
                switch (acao) {
                    case 1 -> l.atacar(alvo);
                    case 2 -> l.usarPoder(alvo);
                    case 3 -> l.defender();
                    case 4 -> {
                        System.out.println(l.getNome() + " fugiu da batalha!");
                        fugiu = true;
                        break;
                    }
                }
                l.resetDefesa();
                if (fugiu) break;
            }
        }

        if (fugiu) {
            System.out.println("\n🎉 O vencedor é " + (lutador1.estaVivo() ? lutador1.getNome() : lutador2.getNome()) + " por fuga!");
        } else {
            System.out.println("\n🎉 O vencedor é " + (lutador1.estaVivo() ? lutador1.getNome() : lutador2.getNome()) + "!");
        }

        sc.close();
    }

    public static void loja(Scanner sc, Lutador l) {
        boolean sair = false;
        while (!sair && l.pontosDisponiveis > 0) {
            System.out.println("\nPontos disponíveis: " + l.pontosDisponiveis);
            System.out.println("1 - Comprar Espada (50 pontos, +5 ataque)");
            System.out.println("2 - Comprar Arco (30 pontos, +3 ataque)");
            System.out.println("3 - Comprar Cajado (70 pontos, +7 ataque)");
            System.out.println("4 - Melhorar Habilidade Especial (+10 valor, 20 pontos)");
            System.out.println("5 - Sair da loja");
            int escolha = sc.nextInt();
            switch (escolha) {
                case 1 -> {
                    if (l.pontosDisponiveis >= 50) { l.arma = new Espada(); l.pontosDisponiveis -= 50; System.out.println("Comprou Espada!"); }
                    else System.out.println("Pontos insuficientes!");
                }
                case 2 -> {
                    if (l.pontosDisponiveis >= 30) { l.arma = new Arco(); l.pontosDisponiveis -= 30; System.out.println("Comprou Arco!"); }
                    else System.out.println("Pontos insuficientes!");
                }
                case 3 -> {
                    if (l.pontosDisponiveis >= 70) { l.arma = new Cajado(); l.pontosDisponiveis -= 70; System.out.println("Comprou Cajado!"); }
                    else System.out.println("Pontos insuficientes!");
                }
                case 4 -> {
                    if (l.pontosDisponiveis >= 20) { l.poderValor += 10; l.pontosDisponiveis -= 20; System.out.println("Habilidade especial aumentada!"); }
                    else System.out.println("Pontos insuficientes!");
                }
                case 5 -> sair = true;
                default -> System.out.println("Opção inválida!");
            }
        }
    }
}
