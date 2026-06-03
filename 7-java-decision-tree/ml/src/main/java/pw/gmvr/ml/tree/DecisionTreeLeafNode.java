package pw.gmvr.ml.tree;

import pw.gmvr.ml.datasets.Distribution;

public final class DecisionTreeLeafNode extends DecisionTreeNode {
  public final int label;
  public final double[] probabilities;

  public DecisionTreeLeafNode(Distribution dist) {
    probabilities = new double[dist.size()];

    int bestLabel = 0;
    for (int label = 0; label < dist.size(); label++) {
      probabilities[label] = (double) dist.of(label) / dist.total();
      if (probabilities[label] > probabilities[bestLabel]) {
        bestLabel = label;
      }
    }

    this.label = bestLabel;
  }
}
