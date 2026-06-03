package pw.gmvr.ml.tree;

public final class DecisionTreeInnerNode extends DecisionTreeNode {
  public final int featureIndex;
  public final double threshold;
  public DecisionTreeNode left;
  public DecisionTreeNode right;

  public DecisionTreeInnerNode(
      int featureIndex, double threshold, DecisionTreeNode left, DecisionTreeNode right) {
    this.featureIndex = featureIndex;
    this.threshold = threshold;
    this.left = left;
    this.right = right;
  }

  public void replaceChild(DecisionTreeNode child, DecisionTreeNode node) {
    if (left == child) left = node;
    if (right == child) right = node;
  }

  public DecisionTreeNode predict(double[] x) {
    if (featureIndex >= x.length) {}
    return x[featureIndex] <= threshold ? left : right;
  }
}
