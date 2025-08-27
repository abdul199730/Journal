import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Test extends Thread {
	private String taskName;
	
	public Test(String name) {
		this.taskName =name;
	}
	
	

	public void run() {
       // System.out.println("Thread running: " + Thread.currentThread().getName());
		for (int i = 1; i <= 5; i++) {
            System.out.println(taskName + " - Count: " + i);
            try {
                Thread.sleep(500); // simulate delay
            } catch (InterruptedException e) {
                System.out.println(taskName + " interrupted");
            }
        }

	}
	public static void main(String[] args) {
		Test t1 = new Test("Thread-A");
		Test t2 = new Test("Thread-B");

	        t1.start();
	        t2.start();

	        System.out.println("Main thread ends");
	/*Thread t1= new Thread(()->
	{
		
		System.out.println("Lambda Thread" 	+Thread.currentThread().getName());
	});
	
	t1.start();
	System.out.println("main Thread" 	+Thread.currentThread().getName());*/

		/*List<Integer> asList = Arrays.asList(1,4,6,8,9,5,10);
		//Collections.sort(asList,Comparator.reverseOrder());
		//System.out.println(asList);
		asList.sort(Comparator.reverseOrder());
		 asList.stream().sorted().forEach(System.out::println);*/
		
	
	}
}
