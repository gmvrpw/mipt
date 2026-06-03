package pw.gmvr.ml.tree.criterions;

import pw.gmvr.ml.datasets.Distribution;
import pw.gmvr.ml.tree.SplitCriterion;

public class GiniCriterion implements SplitCriterion {
  @Override
  public double computeImpurity(Distribution dist) {
    if (dist.total() == 0) return 0.0;

    double gini = 1.0;
    for (int count : dist) {
      double p = (double) count / dist.total();
      gini -= p * p;
    }

    return gini;
  }
}
