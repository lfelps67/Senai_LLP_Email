import java.util.HashSet;
import java.util.Set;

public class main {

    public static int numUniqueEmails(String[] emails) {
        Set<String> emailsUnicos = new HashSet<>();

        for (String email : emails) {
            int posicaoArroba = email.indexOf('@');
            String nomeLocal = email.substring(0, posicaoArroba);
            String dominio = email.substring(posicaoArroba);

            if (nomeLocal.contains("+")) {
                int posicaoMais = nomeLocal.indexOf('+');
                nomeLocal = nomeLocal.substring(0, posicaoMais);
            }

            nomeLocal = nomeLocal.replace(".", "");

            String emailFormatado = nomeLocal + dominio;
            emailsUnicos.add(emailFormatado);
        }

        return emailsUnicos.size();
    }

    public static void main(String[] args) {
        String[] listaExemplo1 = {
            "test.email+alex@leetcode.com",
            "test.e.mail+bob.cathy@leetcode.com",
            "testemail+david@lee.tcode.com"
        };
        System.out.println("Resultado Exemplo 1: " + numUniqueEmails(listaExemplo1));

        String[] listaExemplo2 = {
            "a@leetcode.com",
            "b@leetcode.com",
            "c@leetcode.com"
        };
        System.out.println("Resultado Exemplo 2: " + numUniqueEmails(listaExemplo2));
    }
}