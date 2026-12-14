import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class Concept98 {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        try {
            List<Callable<Integer>> tasks = new ArrayList<Callable<Integer>>();
            for (int i = 1; i <= 5; i++) {
                final int number = i;
                tasks.add(new Callable<Integer>() {
                    @Override
                    public Integer call() {
                        return number * number;
                    }
                });
            }
            List<Future<Integer>> results = executor.invokeAll(tasks);
            for (int i = 0; i < results.size(); i++) {
                System.out.println("Square of " + (i + 1) + " = " + results.get(i).get());
            }
        } finally {
            executor.shutdown();
        }
    }
}
