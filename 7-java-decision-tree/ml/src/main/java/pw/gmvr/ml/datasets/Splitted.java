package pw.gmvr.ml.datasets;

public class Splitted<T> {
  public final T left;
  public final T right;

  public Splitted(T left, T right) {
    this.left = left;
    this.right = right;
  }
}
