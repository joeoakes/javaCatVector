import java.util.ArrayList;
import java.util.List;

/*
Each Cat has:
- a name
- a feature vector (float[])

We compare a query vector to each cat using Euclidean distance.
Smaller distance = more similar.
*/

public class CatVectorSimple {

    public static void main(String[] args) {

        // 1️⃣ Store cats in a simple list
        List<Cat> cats = new ArrayList<>();

        cats.add(new Cat("Explorer", new float[]{0.1f, 0.8f, 0.3f, 0.6f}));
        cats.add(new Cat("Alpha",    new float[]{0.5f, 0.2f, 0.3f, 0.3f}));
        cats.add(new Cat("Yoda",     new float[]{0.8f, 0.1f, 0.1f, 0.4f}));

        // 2️⃣ Query vector
        float[] query = {0.15f, 0.75f, 0.35f, 0.55f};

        System.out.println("Query Vector:");
        printVector(query);

        // 3️⃣ Compare query to each cat
        System.out.println("\nSimilarity Results:");
        for (Cat cat : cats) {
            double distance = euclideanDistance(query, cat.vector);
            System.out.printf("Cat: %s, Distance: %.4f%n",
                    cat.name, distance);
        }

        System.out.println("\nSmaller distance = more similar");
    }

    // ---------------- Helper Methods ----------------

    // Euclidean distance between two vectors
    private static double euclideanDistance(float[] a, float[] b) {
        double sum = 0.0;
        for (int i = 0; i < a.length; i++) {
            double diff = a[i] - b[i];
            sum += diff * diff;
        }
        return Math.sqrt(sum);
    }

    private static void printVector(float[] v) {
        System.out.print("[ ");
        for (float x : v) {
            System.out.printf("%.2f ", x);
        }
        System.out.println("]");
    }

    // ---------------- Data Class ----------------

    static class Cat {
        String name;
        float[] vector;

        Cat(String name, float[] vector) {
            this.name = name;
            this.vector = vector;
        }
    }
}
