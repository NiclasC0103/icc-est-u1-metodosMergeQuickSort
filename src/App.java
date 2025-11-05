public class App {
    public static void main(String[] args) throws Exception {
        int[] numeros = {5, 10, 20, 2, 40, 33, 7, 22, 4, 39, 1 };
        View menu = new View();

        SortMerge metodoMerge = new SortMerge();
        SortQuick metodoQuick = new SortQuick();

        while (true) {
            menu.showMenu();
            menu.steps();

            boolean pasos = (menu.st == 1);            

            switch (menu.metSelec) {
                case 1 -> { // Método Merge
                    System.out.println("Arreglo Original:");
                    metodoMerge.printArray(numeros);

                    metodoMerge.sortMerge(numeros, pasos);

                    System.out.println("Arreglo Ordenado:");
                    metodoMerge.printArray(numeros);
                }
                case 2 -> { // Método Quick
                    System.out.println("Arreglo Original:");
                    metodoQuick.printArray(numeros);

                    metodoQuick.sortQuick(numeros, pasos);

                    System.out.println("Arreglo Ordenado:");
                    metodoQuick.printArray(numeros);
                }
            }

            menu.restart();
            if (menu.sn == 2) {
                break;
            }else{
                numeros = new int[]{10, 0, -5, 5, 15, 2};
            }
        }

    }
}
