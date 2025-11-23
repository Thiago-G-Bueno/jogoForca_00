package jogo_stcki;

public class Sticki {
    private int partesDesenhadas;

    public Sticki() {
        this.partesDesenhadas = 0;
    }

    public void adicionarParte() {
        if (partesDesenhadas < 6) {
            partesDesenhadas++;
        }
    }

    public int getPartesDesenhadas() {
        return partesDesenhadas;
    }

    public boolean jogoAcabou() {
        return partesDesenhadas >= 6;
    }

    public void desenharForca() {
        System.out.println("  _______");
        System.out.println("  |     |");

        switch (partesDesenhadas) {
            case 0:
                System.out.println("  |");
                System.out.println("  |");
                System.out.println("  |");
                System.out.println("  |");
                break;
            case 1:
                Cabeca.desenhar();
                break;
            case 2:
                Corpo.desenhar();
                break;
            case 3:
                Bracos.desenharBracoEsquerdo();
                break;
            case 4:
                Bracos.desenharBracosCompletos();
                break;
            case 5:
                Pernas.desenharPernaEsquerda();
                break;
            case 6:
                Pernas.desenharPernasCompletas();
                break;
        }

        System.out.println("__|__");
        System.out.println();
    }

    // Métodos para chamar partes específicas
    public static void desenharParte(int parte) {
        System.out.println("  _______");
        System.out.println("  |     |");

        switch (parte) {
            case 1:
                Cabeca.desenhar();
                break;
            case 2:
                Corpo.desenhar();
                break;
            case 3:
                Bracos.desenharBracoEsquerdo();
                break;
            case 4:
                Bracos.desenharBracosCompletos();
                break;
            case 5:
                Pernas.desenharPernaEsquerda();
                break;
            case 6:
                Pernas.desenharPernasCompletas();
                break;
            default:
                System.out.println("  |");
                System.out.println("  |");
                System.out.println("  |");
                System.out.println("  |");
                break;
        }

        System.out.println("__|__");
        System.out.println();
    }
}