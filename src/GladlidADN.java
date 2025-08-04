import java.util.HashMap;
import java.util.Scanner;

import edu.duke.FileResource;

public class GladlidADN {

    private HashMap<String, Integer> adn;

    public GladlidADN() {
        adn = new HashMap<>();
    }

    // Construye un HashMap donde cada clave es un codón
    // y cada valor es la cantidad de veces que ese codón aparece en el String dna.
    public void buildCodonMap(int start, String dna) {
        adn.clear();

        for (int i = start; i <= dna.length() - 3; i += 3) {
            String codon = dna.substring(i, i + 3);
            adn.put(codon, adn.getOrDefault(codon, 0) + 1);
        }
    }

    // Identifica qué codón tiene el valor más alto, es decir, el que aparece más
    // veces en el ADN
    public String getMostCommonCodon() {
        String mostCommonCodon = null;
        int maxCount = 0;

        for (HashMap.Entry<String, Integer> entry : adn.entrySet()) {
            if (entry.getValue() > maxCount) {
                mostCommonCodon = entry.getKey();
                maxCount = entry.getValue();
            }

        }
        return "y el codón más común es " + mostCommonCodon + " con recuento " + maxCount;
    }

    // Imprime todos los codones del mapa junto con su número de apariciones,
    // siempre que el número esté entre start y end (inclusive).
    public void printCodonCounts(int start, int end) {

        for (HashMap.Entry<String, Integer> entry : adn.entrySet()) {
            int count = entry.getValue();
            if (count >= start && count <= end) {
                System.out.println(entry.getKey() + ": " + count);
            }
        }
    }

    public void testADN() {
        FileResource file = new FileResource(
                "C:\\Users\\nathaniel\\OneDrive\\Documentos\\JAVA\\UNVofCalifornia\\GladLib\\gladlid\\__MACOSX\\PracticeGladLibsData\\dnaMystery2");
        String aDN = file.asString().toUpperCase().trim();
        int marcoDeLectura = 0;
        int start = 5;
        int end = 8;

        buildCodonMap(marcoDeLectura, aDN);
        System.out.println("\n El marco de lectura que empieza por " + marcoDeLectura + " da lugar a " + adn.size()
                + " codones únicos");
        System.out.println(getMostCommonCodon());
        System.out.println("Los recuentos de codones entre " + start + " y " + end + " inclusive son: ");
        printCodonCounts(start, end);

        /* 
        System.out.println("---------------------------------------------------------------------------");
        for (HashMap.Entry<String, Integer> entry : adn.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
            */

    }

    public static void main(String[] args) {

        GladlidADN objGladLib = new GladlidADN();
        objGladLib.testADN();
    }
}
