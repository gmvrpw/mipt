package pw.gmvr.ml.datasets;

import java.util.function.Function;

public interface ClassificationDataset extends Dataset<ClassificationDatasetRecord> {
  public int numClasses();

  public Distribution distribution();

  public Splitted<ClassificationDataset> split(
      Function<ClassificationDatasetRecord, Boolean> splitter);
}
