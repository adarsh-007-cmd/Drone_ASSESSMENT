package com.jsp.Repository;



import org.springframework.stereotype.Repository;
import com.jsp.ViewModel.ModelClass;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
@Repository
@Setter
@Getter
public class RepositoryClass {

	public List<ModelClass> getAllModelClasss() {
		
		List<ModelClass> ModelClasss = new ArrayList<>();

        ModelClasss.add(new ModelClass("GA-001","Survey ModelClass",85,"Flying","Mysore",120,40,"10:15 AM"));
        ModelClasss.add(new ModelClass("GA-002","Spray ModelClass",42,"Idle","Mandya",0,0,"10:10 AM"));
        ModelClasss.add(new ModelClass("GA-003","Mapping ModelClass",18,"Charging","Bangalore",0,0,"10:05 AM"));
        ModelClasss.add(new ModelClass("GA-004","Inspection ModelClass",67,"Flying","Tumkur",140,35,"10:20 AM"));
        ModelClasss.add(new ModelClass("GA-005","Agriculture ModelClass",95,"Idle","Hassan",0,0,"10:00 AM"));

		return ModelClasss;
	}
}
