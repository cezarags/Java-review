package estaticos;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public class Test {
    public static void main(String[] args) {

        MethodStatic.ExemploStatic.digaOla(); // Não precisa criar um objeto!

        Math.sqrt(9); // O método sqrt da classe Math é estático.

        int maior = Math.max(5, 9); // O método max da classe Math é estático e verifica o maior valor entre dois números.

        List<Integer> lista = Arrays.asList(3, 1, 2);
        Collections.sort(lista);
        System.out.println(lista); // [1, 2, 3] Ordena a lista de inteiros.
    }
}