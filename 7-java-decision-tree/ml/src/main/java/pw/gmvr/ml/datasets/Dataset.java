package pw.gmvr.ml.datasets;

import java.util.Collection;

public interface Dataset<T extends Iterable<Object>> extends Collection<T> {
  public int numFeatures();

  public String[] featureNames();

  public int size();
}
