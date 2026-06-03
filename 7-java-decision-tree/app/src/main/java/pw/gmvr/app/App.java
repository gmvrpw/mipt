package pw.gmvr.app;

import java.util.Arrays;
import java.util.Random;
import pw.gmvr.ml.datasets.*;
import pw.gmvr.ml.tree.*;
import pw.gmvr.ml.tree.criterions.*;

public class App {
  public static void main(String[] args) {
    try {
      var random = new Random(42);

      var dataset = new TitanicDataset();

      System.out.printf("Total samples: %d%n", dataset.size());
      System.out.printf("Features: %s%n", Arrays.toString(dataset.featureNames()));
      System.out.printf("Class distribution: %s%n", Arrays.toString(dataset.distribution().data()));

      var splitted = dataset.split(sample -> random.nextDouble() < 0.8);
      var train = splitted.left;
      var test = splitted.right;

      System.out.printf(
          "Train size: %d, Train distribution: %s%n",
          train.size(), Arrays.toString(train.distribution().data()));
      System.out.printf(
          "Test size: %d, Test distribution: %s%n%n",
          test.size(), Arrays.toString(test.distribution().data()));

      System.out.println("=== Training with Gini criterion ===");
      trainAndEvaluate(
          train,
          test,
          new DecisionTreeConfig.Builder()
              .criterion(new GiniCriterion())
              .maxDepth(10)
              .maxLeafNodes(100)
              .nJobs(Runtime.getRuntime().availableProcessors())
              .build());

      System.out.println("\n=== Training with Entropy criterion ===");
      trainAndEvaluate(
          train,
          test,
          new DecisionTreeConfig.Builder()
              .criterion(new EntropyCriterion())
              .maxDepth(10)
              .maxLeafNodes(100)
              .nJobs(Runtime.getRuntime().availableProcessors())
              .build());
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  private static void trainAndEvaluate(
      ClassificationDataset trainSet, ClassificationDataset testSet, DecisionTreeConfig config) {
    DecisionTree tree = new DecisionTree(config);

    long startTime = System.currentTimeMillis();
    tree.fit(trainSet);
    long trainTime = System.currentTimeMillis() - startTime;

    System.out.printf("Training time: %d ms%n", trainTime);
    System.out.printf("Number of leafs: %d%n", tree.numLeafs());

    double trainAccuracy = score(tree, trainSet);
    double testAccuracy = score(tree, testSet);

    System.out.printf("Train accuracy: %.4f%n", trainAccuracy);
    System.out.printf("Test accuracy: %.4f%n", testAccuracy);

    tree.shutdown();
  }

  private static double score(DecisionTree tree, ClassificationDataset dataset) {
    return (double)
            dataset.stream()
                .parallel()
                .map(testCase -> tree.predict(testCase.features()) == testCase.label() ? 1 : 0)
                .reduce(0, Integer::sum)
        / dataset.size();
  }
}
