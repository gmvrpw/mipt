package pw.gmvr.ml.tree;

import java.util.Optional;
import pw.gmvr.ml.datasets.ClassificationDataset;

public final class DecisionTreeBuildContextNode extends DecisionTreeNode {
  public final ClassificationDataset dataset;
  public final Optional<DecisionTreeInnerNode> parent;
  public final int depth;

  public DecisionTreeBuildContextNode(
      ClassificationDataset dataset, Optional<DecisionTreeInnerNode> parent, int depth) {
    this.dataset = dataset;
    this.parent = parent;
    this.depth = depth;
  }

  public DecisionTreeInnerNode replaceWithInner(SplitResult split) {
    var featureIndex = split.featureIndex();
    var threshold = split.threshold();

    var node = new DecisionTreeInnerNode(featureIndex, threshold, null, null);

    var splitted = dataset.split((example) -> example.feature(featureIndex) <= threshold);

    var left = new DecisionTreeBuildContextNode(splitted.left, Optional.of(node), depth + 1);
    var right = new DecisionTreeBuildContextNode(splitted.right, Optional.of(node), depth + 1);

    node.left = left;
    node.right = right;

    if (parent.isPresent()) parent.get().replaceChild(this, node);

    return node;
  }

  public DecisionTreeLeafNode replaceWithLeaf() {
    var node = new DecisionTreeLeafNode(dataset.distribution());

    if (parent.isPresent()) parent.get().replaceChild(this, node);

    return node;
  }
}
