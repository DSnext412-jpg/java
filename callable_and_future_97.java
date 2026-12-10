import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class Concept97 {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        try {
            Future<Integer> future = executor.submit(new Callable<Integer>() {
                @Override
                public Integer call() {
                    int sum = 0;
                    for (int i = 1; i <= 100; i++) sum += i;
                    return sum;
                }
            });
            System.out.println("Main thread can work while Callable runs");
            System.out.println("Sum 1..100 from Future: " + future.get());
        } finally {
            executor.shutdown();
        }
    }
}
