package pw.gmvr.ml.datasets;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class Distribution implements Iterable<Integer> {
  public static Distribution fromArray(int[] arr) {
    var dist = new Distribution();

    dist.data = arr.clone();
    dist.total = Arrays.stream(dist.data()).reduce(0, (acc, cur) -> acc + cur);
    for (var labelSize : dist.data) if (labelSize != 0) dist.supportSize++;

    return dist;
  }

  private int[] data = null;
  private int total = 0;
  private int supportSize = 0;

  public Distribution(int numLabels) {
    this.data = new int[numLabels];
  }

  private Distribution() {}

  public int[] data() {
    return data.clone();
  }

  public int of(int label) {
    if (label < 0 || label >= this.data.length) return 0;
    return data[label];
  }

  public int total() {
    return total;
  }

  public int size() {
    return data.length;
  }

  public int supportSize() {
    return supportSize;
  }

  public void add(int label) {
    if (label < 0 || label >= data.length) return;

    data[label]++;
    total++;
    if (data[label] == 1) supportSize++;
  }

  public void delete(int label) {
    if (label < 0 || label >= this.data.length) return;
    if (data[label] == 0) return;

    data[label]--;
    total--;
    if (data[label] == 0) supportSize--;
  }

  @Override
  public Distribution clone() {
    var dist = new Distribution();

    dist.data = data.clone();
    dist.total = total;
    dist.supportSize = supportSize;

    return dist;
  }

  @Override
  public Iterator<Integer> iterator() {
    return new DistributionIterator();
  }

  private class DistributionIterator implements Iterator<Integer> {
    private int currentIndex = 0;

    @Override
    public boolean hasNext() {
      return currentIndex < data.length;
    }

    @Override
    public Integer next() {
      if (!hasNext()) throw new NoSuchElementException();
      return data[currentIndex++];
    }
  }
}
