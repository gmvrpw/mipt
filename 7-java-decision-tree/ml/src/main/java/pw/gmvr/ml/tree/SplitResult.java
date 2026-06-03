package pw.gmvr.ml.tree;

public record SplitResult(int featureIndex, double threshold, double gain) {}
