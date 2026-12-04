package numerico;

/**
 * Método da bisseção para encontrar raízes de f(x) = x³ − 9x + 3.
 *
 * Dado um intervalo [a, b] em que f troca de sinal, o intervalo é dividido ao meio
 * repetidamente, mantendo sempre a metade que contém a raiz, até que seu tamanho
 * seja menor que a tolerância.
 */
public class MetodoBissecao {

    /** Função cuja raiz será procurada. */
    public static double f(double x) {
        return Math.pow(x, 3) - 9 * x + 3;
    }

    /**
     * @param a          extremo esquerdo do intervalo
     * @param b          extremo direito do intervalo
     * @param tolerancia tamanho máximo aceito para o intervalo final
     * @return raiz aproximada, ou {@code NaN} se f(a) e f(b) tiverem o mesmo sinal
     */
    public static double bissecao(double a, double b, double tolerancia) {

        if (f(a) * f(b) >= 0) {
            System.out.println("Erro: O intervalo [A, B] não garante a existência de uma raiz (f(A) e f(B) tem o mesmo sinal).");
            return Double.NaN;
        }

        double x = a;
        double erroCalculado = Math.abs(b - a);

        while (erroCalculado > tolerancia) {
            x = (a + b) / 2.0;

            if (f(x) == 0.0) {
                erroCalculado = 0.0;
                break;
            }

            if (f(a) * f(x) < 0) {
                b = x;
            } else {
                a = x;
            }

            erroCalculado = Math.abs(b - a);
        }

        System.out.println("Erro calculado: " + erroCalculado);

        return (a + b) / 2.0;
    }

    public static void main(String[] args) {
        double a = 0.0;
        double b = 1.0;
        double tolerancia = 0.001;

        System.out.println("Iniciando o método da Bisseção...");
        double raiz = bissecao(a, b, tolerancia);

        System.out.println("Raiz encontrada: " + raiz);
    }
}
