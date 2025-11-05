public class SortQuick {

    public void sortQuick(int[] numeros, boolean pasos) {
        int n = numeros.length;
        if (n <= 1)
            return;

        int pivote = numeros[n - 1];
        int menores = 0;

        for (int i = 0; i < n - 1; i++) {
            if (pasos)
                System.out.println("Compara numeros[" + i + "]: " + numeros[i] + " con pivote: " + pivote);

            if (numeros[i] <= pivote) {
                int temp = numeros[i];
                numeros[i] = numeros[menores];
                numeros[menores] = temp;
                menores++;
                if (pasos) {
                    System.out.println("Intercambia numeros[" + i + "] con numeros[" + (menores - 1) + "]");
                    printArray(numeros);
                }
            }
        }

        int temp = numeros[menores];
        numeros[menores] = numeros[n - 1];
        numeros[n - 1] = temp;

        if (pasos) {
            System.out.println("Coloca pivote en posición correcta (" + pivote + ")");
            printArray(numeros);
        }

        int[] izquierda = new int[menores];
        int[] derecha = new int[n - menores - 1];

        System.arraycopy(numeros, 0, izquierda, 0, menores);

        for (int i = menores + 1; i < n; i++)
            derecha[i - (menores + 1)] = numeros[i];

        if (izquierda.length > 1)
            sortQuick(izquierda, pasos);

        if (derecha.length > 1)
            sortQuick(derecha, pasos);

        System.arraycopy(izquierda, 0, numeros, 0, izquierda.length);

        numeros[izquierda.length] = pivote;

        for (int i = 0; i < derecha.length; i++)
            numeros[i + izquierda.length + 1] = derecha[i];

        if (pasos) {
            System.out.println("Paso final de esta división:");
            printArray(numeros);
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
