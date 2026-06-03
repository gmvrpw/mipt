package pw.gmvr.ml.tree;

import pw.gmvr.ml.datasets.Distribution;

public interface SplitCriterion {
  /**
   * Вычисляет impurity для распределения классов
   *
   * @param classCounts количество объектов каждого класса
   * @param totalSamples общее количество объектов
   * @return значение impurity
   */
  double computeImpurity(Distribution dist);

  /** Вычисляет улучшение от разбиения */
  default double computeGain(
      Distribution leftDist, Distribution rightDist, Distribution parentDist) {
    double parentImpurity = computeImpurity(parentDist);
    double leftImpurity = computeImpurity(leftDist);
    double rightImpurity = computeImpurity(rightDist);

    double leftWeight = (double) leftDist.total() / parentDist.total();
    double rightWeight = (double) rightDist.total() / parentDist.total();

    return parentImpurity - leftWeight * leftImpurity - rightWeight * rightImpurity;
  }
}
