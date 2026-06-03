package pw.gmvr.ml.tree;

public sealed class DecisionTreeNode
    permits DecisionTreeBuildContextNode, DecisionTreeInnerNode, DecisionTreeLeafNode {}
