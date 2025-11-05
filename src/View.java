import java.util.Scanner;

public class View {
    private final Scanner scanner;
    int metSelec;
    int sn;
    int st;
    public View(){
        System.out.println("****BIENVENIDO AL SELECTOR DE METODOS DE ORDENAMIENTO****");
        scanner = new Scanner(System.in);
    }

    public void showMenu(){
        System.out.println("Seleccione el método de ordenamiento:");
        System.out.println("1. MergeSort");
        System.out.println("2. QuickSort");
        System.out.print("Respuesta: ");
        metSelec=scanner.nextInt();
        while (metSelec<1 || metSelec>2) { 
            System.err.println("Se ingresó un número invalido - Ingrese Nuevamente");
            System.out.println("Seleccione el método de ordenamiento:");
            System.out.println("1. MergeSort");
            System.out.println("2. QuickSort");
            System.out.print("Respuesta: ");
            metSelec=scanner.nextInt();
        } 
    }
    
    public void steps(){
        System.out.println("Desea Visualizar los pasos del ordenamiento?");
        System.out.println("1. SI");
        System.out.println("2. NO");
        System.out.print("Respuesta: ");
        st=scanner.nextInt();
        while (st<1 || st>2) { 
            System.err.println("Se ingresó un número invalido - Ingrese Nuevamente");
            System.out.println("Desea Visualizar los pasos del ordenamiento?");
            System.out.println("1. SI");
            System.out.println("2. NO");
            System.out.print("Respuesta: ");
            st=scanner.nextInt();
        }
    }

    public void restart(){
        System.out.println("Desea Regresar al Menú?");
        System.out.println("1. SI");
        System.out.println("2. NO");
        System.out.print("Respuesta: ");
        sn=scanner.nextInt();
        while (sn<1 || sn>2) { 
            System.err.println("Se ingresó un número invalido - Ingrese Nuevamente");
            System.out.println("Desea Regresar al Menú?");
            System.out.println("1. SI");
            System.out.println("2. NO");
            System.out.print("Respuesta: ");
            sn=scanner.nextInt();
        }
    }
}
