package pw.gmvr.ml.tree;

import pw.gmvr.ml.tree.criterions.GiniCriterion;

public record DecisionTreeConfig(
    int maxDepth,
    int minSamplesToSplit,
    int minSamplesToLeaf,
    int maxLeafNodes,
    double pruningAlpha,
    SplitCriterion criterion,
    int nJobs) {

  public static class Builder {
    int maxDepth = Integer.MAX_VALUE;
    int minSamplesSplit = 2;
    int minSamplesLeaf = 1;
    int maxLeafNodes = Integer.MAX_VALUE;
    double pruningAlpha = 0.0;
    SplitCriterion criterion = null;
    int nJobs = Runtime.getRuntime().availableProcessors();

    public Builder maxDepth(int maxDepth) {
      this.maxDepth = maxDepth;
      return this;
    }

    public Builder minSamplesSplit(int minSamplesSplit) {
      this.minSamplesSplit = minSamplesSplit;
      return this;
    }

    public Builder minSamplesLeaf(int minSamplesLeaf) {
      this.minSamplesLeaf = minSamplesLeaf;
      return this;
    }

    public Builder maxLeafNodes(int maxLeafNodes) {
      this.maxLeafNodes = maxLeafNodes;
      return this;
    }

    public Builder pruningAlpha(double alpha) {
      this.pruningAlpha = alpha;
      return this;
    }

    public Builder criterion(SplitCriterion criterion) {
      this.criterion = criterion;
      return this;
    }

    public Builder nJobs(int nJobs) {
      this.nJobs = nJobs;
      return this;
    }

    public DecisionTreeConfig build() {
      if (this.criterion == null) {
        this.criterion = new GiniCriterion();
      }
      return new DecisionTreeConfig(
          maxDepth, minSamplesSplit, minSamplesLeaf, maxLeafNodes, pruningAlpha, criterion, nJobs);
    }
  }
}
