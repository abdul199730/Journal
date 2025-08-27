package com.java8;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class InterviewQuestion {
	public static void main(String[] args) {
		List<Employee> empList = new ArrayList<>();
		empList.add(new Employee(1, "abc", 28, 123, "F", "HR", "Blore", 2020));
		empList.add(new Employee(2, "xyz", 29, 120, "F", "HR", "Hyderabad", 2015));
		empList.add(new Employee(3, "efg", 30, 115, "M", "HR", "Chennai", 2014));
		empList.add(new Employee(4, "def", 32, 125, "F", "HR", "Chennai", 2013));
		empList.add(new Employee(5, "ijk", 22, 150, "F", "IT", "Noida", 2013));
		empList.add(new Employee(6, "mno", 27, 140, "M", "IT", "Gurugram", 2017));
		empList.add(new Employee(7, "uvw", 26, 130, "F", "IT", "Pune", 2016));
		empList.add(new Employee(8, "pqr", 23, 145, "M", "IT", "Trivandam", 2015));
		empList.add(new Employee(9, "stv", 25, 160, "M", "IT", "Blore", 2010));
		
		//Group the employee by city if are using only Employee::getCity your are not expecting the desired result
		//using TreeMap which bydefaul gives you asending order means you will get proper order as you expect.
		Map<String, List<Employee>> empByCity = empList.stream().collect(Collectors.groupingBy(Employee::getCity,TreeMap::new,Collectors.toList()));
		System.out.println("Employee Group by city:: \n"+empByCity);
		/*empByCity.forEach((city,employees)->{
			System.out.println("City::"+city);
			employees.forEach(employee ->System.out.println(" " +employee));
		});*/
		
		//group the employee by their age
		empList.stream().collect(null);
		
	}

}
