package pw.gmvr;

import java.util.ArrayList;
import java.util.List;

public class Utils {
    public interface FunctionToRetry<T> {
        T exec();
    }

    public static <T> List<T> doWithSyncRetry(FunctionToRetry<T> function, int count) {
        List<T> results = new ArrayList<>();
        for (int i = 0; i < count; ++i) {
            results.add(function.exec());
        }
        return results;
    }
}
