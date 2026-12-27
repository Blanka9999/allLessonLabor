package hu.webler.bebasics.basics20261209.error.heap;

// importok kellettek a 9. sor működéséhez
import java.util.ArrayList;
import java.util.List;

public class OutOfMemory {
    static void main() {
        final List<int[]> rizs = new ArrayList<>();

        try {
            while (true) {
                rizs.add(new int[256 * 1024]);
                System.out.println("Memória foglalás: " + rizs.size());
            }
        } catch (OutOfMemoryError egerke) {
            rizs.clear();
            System.out.println("Elfogyott a memória: " + egerke.getMessage());
            //System.exit(1);
            //Így exit code 0 lesz, mert a Java le tudja vezényelni a túlcsordulást a tisztításnak köszönhetően.
        }
        // Exception in thread "main" java.lang.OutOfMemoryError: Java heap space
        // Process finished with exit code 1
    }
}
