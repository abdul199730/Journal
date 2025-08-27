import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FoundDuplicateFromArray {
public static void main(String[] args) {
	int arr[]= {1,3,5,7,9,3};
	//for missing number 
	
	
	List<Integer> uniqulist = Arrays.stream(arr).boxed().distinct().collect(Collectors.toList());
	System.out.println("finding duplicate arry:" +uniqulist);
	/*Set<Integer> findMissingNumber=new HashSet();
	//for faster lookup
	for(int add:arr) {
		findMissingNumber.add(add);
	}
	
	int min =arr[0];
	int max =arr[arr.length-1];
	
	for(int i=min; i<max; i++) {
		if(!findMissingNumber.contains(i)) {
			System.out.println("found missing number" +i);
		}
	}
	
	System.out.println("Not found missing number" );*/
	/*List<Integer> duplicate = Arrays.stream(arr)
	.boxed().collect(Collectors.groupingBy
			(Function.identity(), Collectors.counting()))
	   .entrySet().stream()
	   .filter(e ->e.getValue() >1)
	   .map(Map.Entry::getKey)
	   .collect(Collectors.toList());
	System.out.println("Duplicate values::"  + duplicate);*/
	//first approach for finding duplicate element from array
	boolean isDuplicate =false;
	for(int i=0; i<arr.length; i++) {
		
		for(int j=i+1; j<arr.length; j++) {
			if(arr[i]==arr[j]) {
				System.out.println("Found the duplicate element:" +arr[i]);
				isDuplicate =true;
				
			}
			
		}
	}
	if(isDuplicate==false) {
		System.out.println("Not found duplicate element");
	}
	
	
	//second approch finding duplicate from array
	
	Set<Integer> findDuplicate=new HashSet<>();
	
	for(int values:arr) {
	
		if(	findDuplicate.add(values)==false) {
			System.out.println("found duplicate element with" +values);
		}
	}
	
	List<Integer> list = Arrays.asList(1,2,4,5,78,78);
	
Set<Integer> set =new HashSet<>();

 List<Integer> arraList = list.stream().filter(num ->!set.add(num)).collect(Collectors.toList());
 
	
System.out.println(arraList);

	
}
}
