public class SortMerge {

    int pasoMerge = 1; 

    public void sortMerge(int[] numeros, boolean pasos) {
        int n = numeros.length;

        if (n < 2)
            return;

        int medio = n / 2;
        int[] izquierda = new int[medio];
        int[] derecha = new int[n - medio];

        System.arraycopy(numeros, 0, izquierda, 0, medio);

        for (int i = medio; i < n; i++) {
            derecha[i - medio] = numeros[i];
        }

        sortMerge(izquierda, pasos);
        sortMerge(derecha, pasos);

        int i = 0, j = 0, k = 0;
        while (i < izquierda.length && j < derecha.length) {
            if (izquierda[i] <= derecha[j]) {
                numeros[k++] = izquierda[i++];
            } else {
                numeros[k++] = derecha[j++];
            }
        }

        while (i < izquierda.length) {
            numeros[k++] = izquierda[i++];
        }

        while (j < derecha.length) {
            numeros[k++] = derecha[j++];
        }

        if (pasos) {
            System.out.print("Paso " + pasoMerge + ": ");
            printArray(numeros);
            pasoMerge++;
        }
    }


    public void printArray(int[] numeros) {
        int len = numeros.length;
        for (int i = 0; i < len; i++) {
            if (i == 0) {
                System.out.print("[" + numeros[i] + ",");
            } else if (i == len - 1) {
                System.out.println(numeros[i] + "]");
            } else {
                System.out.print(numeros[i] + ",");
            }
        }
    }
}
