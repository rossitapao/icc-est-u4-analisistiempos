import java.util.Arrays;
import java.util.concurrent.Callable;

import controllers.SortMethods;
import models.Results;

public class App {
    public static void main(String[] args) throws Exception {
       int size = 1000;
       int arreglo [] = generate(size);
       int[] arreglo2 = generate(size);
       int[] arreglo3 = Arrays.copyOf(arreglo, size);
       SortMethods methods = new SortMethods();
           

       Callable<Void> funcionbubble = () -> {
        methods.sortBubble(arreglo2);
           return null;
       };
       Results rBuble = new BenchMarking().medirTiempo(funcionbubble, "Burbuja", size);
       System.out.println(rBuble.getName() + " = "  + rBuble.getTime());
    }
    public static int[] generate (int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            int numero = (int) (Math.random() * 10000);
            array [i] = numero;
            }
            return array;
    }
}
