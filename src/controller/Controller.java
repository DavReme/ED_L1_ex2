package controller;

public class Controller {
    public int findLesser(int[] vector, int length) {
        /*
            CONDIÇÃO DE PARADA:
                Caso a variável "length" seja == 0 retorna o valor do vetor contido no índice da variável.

            RELAÇÃO DE CHAMADA DOS PASSOS:
                Copia-se o valor no último índice para a variável "aux" utilizando a recursividade. O valor de "aux" será comparado com
                    o valor no índice em que "length" se refere na última chamada da função presente na stack. Caso seja menor, retornará o
                    valor na própria "aux" para a função anterior na stack, onde será comparada novamente; caso seja maior, retornará o
                    valor no índice em que "length" se refere nesta chamada da função para a chamada anterior como aux. 
        */


        if (length == 0) {
            return vector[length];
        }
        
        int aux = findLesser(vector, --length);
        if (vector[length] < aux) {
            return vector[length];
        }
        return aux;
    }
}