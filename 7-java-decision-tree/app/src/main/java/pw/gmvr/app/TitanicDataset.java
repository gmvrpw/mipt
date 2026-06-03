package pw.gmvr.app;

import java.io.*;
import java.net.URL;
import java.util.*;
import java.util.function.Function;
import pw.gmvr.ml.datasets.*;

public class TitanicDataset implements ClassificationDataset {

  private static final String TITANIC_URL =
      "https://raw.githubusercontent.com/datasciencedojo/datasets/master/titanic.csv";

  private static final String[] FEATURE_NAMES = {
    "Pclass", "Sex", "Age", "SibSp", "Parch", "Fare", "Embarked"
  };

  private static final int NUM_CLASSES = 2;

  private final List<TitanicRecord> records;
  private final Distribution distribution;

  public TitanicDataset() throws IOException {
    this.records = new ArrayList<>();
    this.distribution = new Distribution(NUM_CLASSES);
    loadAndPreprocess();
  }

  private TitanicDataset(List<TitanicRecord> records, Distribution distribution) {
    this.records = records;
    this.distribution = distribution;
  }

  private void loadAndPreprocess() throws IOException {
    String csvContent = downloadCsv();
    parseCsv(csvContent);
  }

  private String downloadCsv() throws IOException {
    URL url = new URL(TITANIC_URL);
    try (BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream()))) {
      StringBuilder content = new StringBuilder();
      String line;
      while ((line = reader.readLine()) != null) {
        content.append(line).append("\n");
      }
      return content.toString();
    }
  }

  private void parseCsv(String csvContent) {
    String[] lines = csvContent.split("\n");

    double sumAge = 0, countAge = 0;
    double sumFare = 0, countFare = 0;

    for (int i = 1; i < lines.length; i++) {
      String[] fields = parseCsvLine(lines[i]);
      if (fields.length < 12) continue;

      String ageStr = fields[5].trim();
      String fareStr = fields[9].trim();

      if (!ageStr.isEmpty()) {
        sumAge += Double.parseDouble(ageStr);
        countAge++;
      }
      if (!fareStr.isEmpty()) {
        sumFare += Double.parseDouble(fareStr);
        countFare++;
      }
    }

    double meanAge = countAge > 0 ? sumAge / countAge : 30.0;
    double meanFare = countFare > 0 ? sumFare / countFare : 32.0;

    for (int i = 1; i < lines.length; i++) {
      String[] fields = parseCsvLine(lines[i]);
      if (fields.length < 12) continue;

      try {
        TitanicRecord record = createRecord(fields, meanAge, meanFare);
        if (record != null) {
          records.add(record);
          distribution.add(record.label());
        }
      } catch (Exception e) {
        // Skip if incorrect
      }
    }
  }

  private String[] parseCsvLine(String line) {
    List<String> fields = new ArrayList<>();
    StringBuilder current = new StringBuilder();
    boolean inQuotes = false;

    for (char c : line.toCharArray()) {
      if (c == '"') {
        inQuotes = !inQuotes;
      } else if (c == ',' && !inQuotes) {
        fields.add(current.toString());
        current = new StringBuilder();
      } else {
        current.append(c);
      }
    }
    fields.add(current.toString());

    return fields.toArray(new String[0]);
  }

  private TitanicRecord createRecord(String[] fields, double meanAge, double meanFare) {

    int survived = Integer.parseInt(fields[1].trim());
    double pclass = Double.parseDouble(fields[2].trim());

    double sex = fields[4].trim().equalsIgnoreCase("male") ? 1.0 : 0.0;

    String ageStr = fields[5].trim();
    double age = ageStr.isEmpty() ? meanAge : Double.parseDouble(ageStr);

    double sibSp = Double.parseDouble(fields[6].trim());
    double parch = Double.parseDouble(fields[7].trim());

    String fareStr = fields[9].trim();
    double fare = fareStr.isEmpty() ? meanFare : Double.parseDouble(fareStr);

    String embarkedStr = fields[11].trim();
    double embarked;
    switch (embarkedStr.toUpperCase()) {
      case "C":
        embarked = 1.0;
        break;
      case "Q":
        embarked = 2.0;
        break;
      default:
        embarked = 0.0;
        break;
    }

    double[] features = {pclass, sex, age, sibSp, parch, fare, embarked};
    return new TitanicRecord(features, survived);
  }

  @Override
  public int numClasses() {
    return NUM_CLASSES;
  }

  @Override
  public Distribution distribution() {
    return distribution.clone();
  }

  @Override
  public Splitted<ClassificationDataset> split(
      Function<ClassificationDatasetRecord, Boolean> splitter) {

    List<TitanicRecord> leftRecords = new ArrayList<>();
    List<TitanicRecord> rightRecords = new ArrayList<>();
    Distribution leftDist = new Distribution(NUM_CLASSES);
    Distribution rightDist = new Distribution(NUM_CLASSES);

    for (TitanicRecord record : records) {
      if (splitter.apply(record)) {
        leftRecords.add(record);
        leftDist.add(record.label());
      } else {
        rightRecords.add(record);
        rightDist.add(record.label());
      }
    }

    return new Splitted<>(
        new TitanicDataset(leftRecords, leftDist), new TitanicDataset(rightRecords, rightDist));
  }

  @Override
  public int numFeatures() {
    return FEATURE_NAMES.length;
  }

  @Override
  public String[] featureNames() {
    return FEATURE_NAMES.clone();
  }

  @Override
  public int size() {
    return records.size();
  }

  @Override
  public boolean isEmpty() {
    return records.isEmpty();
  }

  @Override
  public boolean contains(Object o) {
    return records.contains(o);
  }

  @Override
  public Iterator<ClassificationDatasetRecord> iterator() {
    return new Iterator<ClassificationDatasetRecord>() {
      private final Iterator<TitanicRecord> it = records.iterator();

      @Override
      public boolean hasNext() {
        return it.hasNext();
      }

      @Override
      public ClassificationDatasetRecord next() {
        return it.next();
      }
    };
  }

  @Override
  public Object[] toArray() {
    return records.toArray();
  }

  @Override
  public <T> T[] toArray(T[] a) {
    return records.toArray(a);
  }

  @Override
  public boolean add(ClassificationDatasetRecord record) {
    throw new UnsupportedOperationException("Dataset is immutable");
  }

  @Override
  public boolean remove(Object o) {
    throw new UnsupportedOperationException("Dataset is immutable");
  }

  @Override
  public boolean containsAll(Collection<?> c) {
    return records.containsAll(c);
  }

  @Override
  public boolean addAll(Collection<? extends ClassificationDatasetRecord> c) {
    throw new UnsupportedOperationException("Dataset is immutable");
  }

  @Override
  public boolean removeAll(Collection<?> c) {
    throw new UnsupportedOperationException("Dataset is immutable");
  }

  @Override
  public boolean retainAll(Collection<?> c) {
    throw new UnsupportedOperationException("Dataset is immutable");
  }

  @Override
  public void clear() {
    throw new UnsupportedOperationException("Dataset is immutable");
  }

  private static class TitanicRecord implements ClassificationDatasetRecord {
    private final double[] features;
    private final int label;

    public TitanicRecord(double[] features, int label) {
      this.features = features;
      this.label = label;
    }

    @Override
    public double[] features() {
      return features.clone();
    }

    @Override
    public double feature(int featureIndex) {
      if (featureIndex < 0 || featureIndex >= features.length) {
        throw new IndexOutOfBoundsException("Feature index: " + featureIndex);
      }
      return features[featureIndex];
    }

    @Override
    public int label() {
      return label;
    }

    @Override
    public Iterator<Object> iterator() {
      return new Iterator<Object>() {
        private int index = 0;

        @Override
        public boolean hasNext() {
          return index < features.length + 1;
        }

        @Override
        public Object next() {
          if (!hasNext()) {
            throw new NoSuchElementException();
          }
          if (index < features.length) {
            return features[index++];
          } else {
            index++;
            return label;
          }
        }
      };
    }
  }
}
