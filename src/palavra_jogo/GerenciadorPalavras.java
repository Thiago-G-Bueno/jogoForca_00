package palavra_jogo;

import java.util.Random;

public class GerenciadorPalavras {
    private String[] palavras;
    private Random random;
    private String palavraAtual;
    private char[] palavraOculta;

    public GerenciadorPalavras() {
        this.palavras = new String[] {
                "JAVA", "PROGRAMACAO", "COMPUTADOR", "ALGORITMO",
                "VARIAVEL", "FUNCAO", "OBJETO", "CLASSE",
                "DESENVOLVIMENTO", "APLICATIVO", "INTERFACE",
                "BANCO_DADOS", "FRAMEWORK", "COMPILADOR",
                "HERANCA", "POLIMORFISMO", "ENCAPSULAMENTO"
        };
        this.random = new Random();
        sortearPalavra();
    }

    public void sortearPalavra() {
        int indice = random.nextInt(palavras.length);
        this.palavraAtual = palavras[indice].toUpperCase();
        this.palavraOculta = new char[palavraAtual.length()];

        for (int i = 0; i < palavraOculta.length; i++) {
            palavraOculta[i] = '_';
        }
    }

    public boolean tentarLetra(char letra) {
        letra = Character.toUpperCase(letra);
        boolean acertou = false;

        for (int i = 0; i < palavraAtual.length(); i++) {
            if (palavraAtual.charAt(i) == letra) {
                palavraOculta[i] = letra;
                acertou = true;
            }
        }

        return acertou;
    }

    public String getPalavraOculta() {
        StringBuilder sb = new StringBuilder();
        for (char c : palavraOculta) {
            sb.append(c).append(" ");
        }
        return sb.toString().trim();
    }

    public String getPalavraAtual() {
        return palavraAtual;
    }

    public boolean palavraCompleta() {
        for (char c : palavraOculta) {
            if (c == '_') {
                return false;
            }
        }
        return true;
    }

    public int getTamanhoPalavra() {
        return palavraAtual.length();
    }
}