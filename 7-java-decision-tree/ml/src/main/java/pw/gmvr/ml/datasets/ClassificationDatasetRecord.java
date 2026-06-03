package pw.gmvr.ml.datasets;

public interface ClassificationDatasetRecord extends Iterable<Object> {
  public double[] features();

  public double feature(int featureIndex);

  public int label();
}
