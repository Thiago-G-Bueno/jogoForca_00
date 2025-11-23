import jogo_stcki.Sticki;
import jogo_stcki.Cabeca;
import jogo_stcki.Corpo;
import jogo_stcki.Bracos;
import jogo_stcki.Pernas;
import palavra_jogo.GerenciadorPalavras;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Sticki sticki = new Sticki();
        GerenciadorPalavras gerenciador = new GerenciadorPalavras();

        char[] letrasTentadas = new char[26];
        int tentativas = 0;

        System.out.println("🎯 === JOGO DA FORCA ===");
        System.out.println("Bem-vindo ao jogo!");
        System.out.println("A palavra tem " + gerenciador.getTamanhoPalavra() + " letras.");
        System.out.println();

        // Demonstração de como chamar cada parte individualmente
        System.out.println("=== DEMONSTRAÇÃO DAS PARTES ===");
        Sticki.desenharParte(1); // Cabeça
        Sticki.desenharParte(2); // Corpo
        Sticki.desenharParte(3); // Braço esquerdo
        Sticki.desenharParte(4); // Braços completos
        Sticki.desenharParte(5); // Perna esquerda
        Sticki.desenharParte(6); // Pernas completas
        System.out.println("===============================");
        System.out.println();

        // Jogo principal
        while (true) {
            System.out.println("📝 Palavra: " + gerenciador.getPalavraOculta());
            System.out.println();

            sticki.desenharForca();

            if (sticki.jogoAcabou()) {
                System.out.println("💀 GAME OVER! Você foi enforcado!");
                System.out.println("🔍 A palavra era: " + gerenciador.getPalavraAtual());
                break;
            }

            if (gerenciador.palavraCompleta()) {
                System.out.println("🎉 PARABÉNS! Você acertou a palavra!");
                System.out.println("🏆 Palavra: " + gerenciador.getPalavraAtual());
                break;
            }

            if (tentativas > 0) {
                System.out.print("📋 Letras tentadas: ");
                for (int i = 0; i < tentativas; i++) {
                    System.out.print(letrasTentadas[i] + " ");
                }
                System.out.println();
            }

            System.out.print("🔤 Digite uma letra: ");
            String input = scanner.nextLine().toUpperCase();

            if (input.isEmpty()) {
                System.out.println("❌ Por favor, digite uma letra!");
                continue;
            }

            char letra = input.charAt(0);

            if (!Character.isLetter(letra)) {
                System.out.println("❌ Por favor, digite apenas uma letra válida!");
                continue;
            }

            boolean letraJaTentada = false;
            for (int i = 0; i < tentativas; i++) {
                if (letrasTentadas[i] == letra) {
                    letraJaTentada = true;
                    break;
                }
            }

            if (letraJaTentada) {
                System.out.println("⚠️  Você já tentou esta letra!");
                continue;
            }

            letrasTentadas[tentativas] = letra;
            tentativas++;

            boolean acertou = gerenciador.tentarLetra(letra);

            if (acertou) {
                System.out.println("✅ Letra correta!");
            } else {
                System.out.println("❌ Letra incorreta!");
                sticki.adicionarParte();
            }

            System.out.println();
            System.out.println("=" .repeat(40));
            System.out.println();
        }

        scanner.close();
        System.out.println();
        System.out.println("👋 Obrigado por jogar!");
    }
}