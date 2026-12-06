
class IdadeInvalidaException extends Exception {
    public IdadeInvalidaException(String mensagem) {
        super(mensagem);
    }
}

public class Questao05 {

    public static void verificarIdade(int idade)
            throws IdadeInvalidaException {

        if (idade < 0 || idade > 150) {
            throw new IdadeInvalidaException(
                "Idade invalida! Informe uma idade entre 0 e 150."
            );
        }

        System.out.println("Idade valida: " + idade);
    }

    public static void main(String[] args) {
        try {
            verificarIdade(180);
        } catch (IdadeInvalidaException e) {
            System.out.println(e.getMessage());
        }
    }
}
