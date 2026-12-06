
public class Questao06 {

    public static void main(String[] args) {

        try {
            try {
                int resultado = 10 / 0;
                System.out.println(resultado);

            } catch (ArithmeticException e) {
                throw new Exception(
                    "Erro ao realizar a operacao!", e
                );
            }

        } catch (Exception e) {
            System.out.println("Nova excecao: " + e.getMessage());

            System.out.println(
                "Causa original: " + e.getCause()
            );
        }
    }
}
