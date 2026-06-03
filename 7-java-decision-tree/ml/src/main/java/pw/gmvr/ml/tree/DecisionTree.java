package pw.gmvr.ml.tree;

import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import pw.gmvr.ml.datasets.*;

public class DecisionTree {
  private final DecisionTreeConfig config;
  private DecisionTreeNode root;
  private final ExecutorService executor;
  private int numLeafs = -1;

  public DecisionTree(DecisionTreeConfig config) {
    this.config = config;
    this.executor = Executors.newFixedThreadPool(config.nJobs());
  }

  public void fit(ClassificationDataset dataset) {
    Queue<DecisionTreeBuildContextNode> queue = new LinkedList<>();
    queue.add(new DecisionTreeBuildContextNode(dataset, Optional.empty(), 0));

    int numLeafs = 0;
    while (!queue.isEmpty()) {
      DecisionTreeBuildContextNode context = queue.poll();

      boolean isInner =
          numLeafs < config.maxLeafNodes()
              && context.depth < config.maxDepth()
              && context.dataset.size() >= config.minSamplesToSplit()
              && context.dataset.distribution().supportSize() >= 2;

      if (isInner) {
        Optional<SplitResult> split = findBestSplit(context.dataset);

        if (split.isPresent()) {
          DecisionTreeInnerNode node = context.replaceWithInner(split.get());
          queue.add((DecisionTreeBuildContextNode) node.left);
          queue.add((DecisionTreeBuildContextNode) node.right);

          numLeafs++;

          if (root == null) root = node;
        } else isInner = false;
      }

      if (!isInner) {
        context.replaceWithLeaf();
      }
    }

    this.numLeafs = numLeafs;
  }

  private Optional<SplitResult> findBestSplit(ClassificationDataset data) {
    List<Future<Optional<SplitResult>>> futures = new ArrayList<>();

    for (int featureIdx = 0; featureIdx < data.numFeatures(); featureIdx++) {
      final int idx = featureIdx;
      futures.add(executor.submit(() -> findBestSplitForFeature(data, idx)));
    }

    Optional<SplitResult> bestSplit = Optional.empty();
    for (Future<Optional<SplitResult>> future : futures) {
      try {
        Optional<SplitResult> split = future.get();

        if (!split.isPresent()) continue;
        if (bestSplit.isPresent() && split.get().gain() > bestSplit.get().gain()) continue;

        bestSplit = split;
      } catch (InterruptedException | ExecutionException e) {
        e.printStackTrace();
      }
    }

    return bestSplit;
  }

  private Optional<SplitResult> findBestSplitForFeature(
      ClassificationDataset dataset, int featureIndex) {
    int n = dataset.size();

    List<ClassificationDatasetRecord> sorted =
        dataset.stream()
            .sorted(Comparator.comparingDouble(example -> example.feature(featureIndex)))
            .collect(Collectors.toList());

    Distribution parentDist = dataset.distribution();
    Distribution leftDist = new Distribution(dataset.numClasses());
    Distribution rightDist = parentDist.clone();

    int bestSplitIndex = -1;
    double bestGain = Double.NEGATIVE_INFINITY;

    for (int i = 0; i < n - 1; i++) {
      ClassificationDatasetRecord example = sorted.get(i);
      int label = example.label();

      leftDist.add(label);
      rightDist.delete(label);

      if (sorted.get(i).feature(featureIndex) == sorted.get(i + 1).feature(featureIndex)) {
        continue;
      }

      if (leftDist.total() < config.minSamplesToLeaf()
          || rightDist.total() < config.minSamplesToLeaf()) {
        continue;
      }

      double gain = config.criterion().computeGain(leftDist, rightDist, parentDist);

      if (gain > bestGain) {
        bestGain = gain;
        bestSplitIndex = i;
      }
    }

    if (bestSplitIndex == -1) return Optional.empty();

    double leftValue = sorted.get(bestSplitIndex).feature(featureIndex);
    double rightValue = sorted.get(bestSplitIndex + 1).feature(featureIndex);
    double threshold = (leftValue + rightValue) / 2;

    return Optional.of(new SplitResult(featureIndex, threshold, bestGain));
  }

  public int predict(double[] x) {
    if (root == null) {
      throw new IllegalStateException("Model not trained");
    }

    DecisionTreeNode node = root;
    while (true) {
      switch (node) {
        case DecisionTreeInnerNode inner:
          node = inner.predict(x);
          break;
        case DecisionTreeLeafNode leaf:
          return leaf.label;
        default:
          throw new IllegalStateException("Unexpected node type");
      }
    }
  }

  public int[] predict(double[][] features) {
    return IntStream.range(0, features.length).parallel().map(i -> predict(features[i])).toArray();
  }

  public double[] predictProbabilities(double[] x) {
    if (root == null) {
      throw new IllegalStateException("Model not trained");
    }

    DecisionTreeNode node = root;
    while (true) {
      switch (node) {
        case DecisionTreeInnerNode inner:
          node = inner.predict(x);
          break;
        case DecisionTreeLeafNode leaf:
          return leaf.probabilities.clone();
        default:
          throw new IllegalStateException("Model not trained");
      }
    }
  }

  public void shutdown() {
    executor.shutdown();
  }

  public int numLeafs() {
    return numLeafs;
  }
}
