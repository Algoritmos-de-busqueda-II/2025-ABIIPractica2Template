import es.urjc.grafo.ABII.Algorithms.Algorithm;
import es.urjc.grafo.ABII.Model.Evaluator;
import es.urjc.grafo.ABII.Model.Instance;
import es.urjc.grafo.ABII.Model.Solution;
import org.junit.jupiter.api.Assertions;

import java.io.File;
import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

public class AlgorithmGeneralTest {

    private static Map<String, Double> expectedQuality = new HashMap<>();

    private static void fillMap(){
        expectedQuality.put("instancia1.txt", 7038.0);
        expectedQuality.put("instancia4.txt", 8003.0);
        expectedQuality.put("instancia7.txt", 6590.0);
        expectedQuality.put("instancia8.txt", 8366.0);
        expectedQuality.put("instancia10.txt", 141.0);
        expectedQuality.put("instancia16.txt", 1531.0);
        expectedQuality.put("instancia20.txt", 2264.0);
        expectedQuality.put("instancia23.txt", 2760.0);
        expectedQuality.put("instancia24.txt", 2599.0);
        expectedQuality.put("instancia28.txt", 3434.0);
        expectedQuality.put("instancia30.txt", 5736.0);
        expectedQuality.put("instancia31.txt", 5754.0);
    }

    public static void generalTest(String instancePath, Algorithm algorithm, long maxTimePerInstance) {
        try {
            fillMap();
            File folder = new File(instancePath);
            long numberOfInstances = 0;
            Instant instant = Instant.now();
            for (File fileEntry : folder.listFiles()) {
                numberOfInstances++;
                Instance instance = new Instance(instancePath + File.separator + fileEntry.getName());
                Solution solution = algorithm.run(instance);
                Assertions.assertTrue(Evaluator.isFeasible(solution, instance), "La solución no es factible");
                double score = Evaluator.evaluate(solution, instance);
                System.out.println("Para la instancia " + fileEntry.getName() +
                        ", la calidad de la solución generada por el algoritmo "
                        + algorithm.toString() + " es " + score);
                Assertions.assertTrue(
                        score >= expectedQuality.getOrDefault(fileEntry.getName(), 0.0),
                        "La calidad  de la solución es menor que la esperada para la instancia "
                                + fileEntry.getName() + ". Obtenida: " + score
                                + ", esperada: " + expectedQuality.getOrDefault(fileEntry.getName(), 0.0));
            }
            Duration elapsedTime = Duration.between(instant, Instant.now());
            Assertions.assertTrue(elapsedTime.getSeconds() <= (maxTimePerInstance * numberOfInstances),
                    "El algoritmo ha tardado más de un minuto de media");
        }
        catch (UnsupportedOperationException e) {
            Assertions.fail(algorithm.toString() + " no está implementado");
        }
        catch (Exception e) {
            Assertions.fail("Error en la ejecución del algoritmo");
        }
    }
}
