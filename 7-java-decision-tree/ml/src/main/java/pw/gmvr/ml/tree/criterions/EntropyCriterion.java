package pw.gmvr.ml.tree.criterions;

import pw.gmvr.ml.datasets.Distribution;
import pw.gmvr.ml.tree.SplitCriterion;

public class EntropyCriterion implements SplitCriterion {
  private static final double LOG2 = Math.log(2);

  @Override
  public double computeImpurity(Distribution dist) {
    if (dist.total() == 0) return 0.0;

    double entropy = 0.0;
    for (int count : dist) {
      if (count > 0) {
        double p = (double) count / dist.total();
        entropy -= p * Math.log(p) / LOG2;
      }
    }

    return entropy;
  }
}
