package com.jsp.Service;



import org.springframework.stereotype.Service;

import com.jsp.Repository.RepositoryClass;
import com.jsp.ViewModel.ModelClass;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ServiceClass {
	
	private final RepositoryClass repository;

    public ServiceClass(RepositoryClass repository) {
        this.repository = repository;
    }

    public List<ModelClass> getAllModelClasss() {
        return repository.getAllModelClasss();
    }

    public ModelClass getModelClass(String id) {

        return repository.getAllModelClasss()
                .stream().filter(d -> d.getDroneId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<ModelClass> search(String keyword) {

        return repository.getAllModelClasss()
                .stream()
                .filter(d ->
                        d.getDroneId().toLowerCase().contains(keyword.toLowerCase()) ||
                        d.getDroneName().toLowerCase().contains(keyword.toLowerCase()) ||
                        d.getLocation().toLowerCase().contains(keyword.toLowerCase())
                )
                .collect(Collectors.toList());
    }

    public List<ModelClass> filter(String status) {

        return repository.getAllModelClasss()
                .stream()
                .filter(d -> d.getStatus().equalsIgnoreCase(status))
                .collect(Collectors.toList());
    }

    public List<ModelClass> sortBatteryHighToLow() {

        return repository.getAllModelClasss()
                .stream()
                .sorted(Comparator.comparingInt(ModelClass::getBattery).reversed())
                .collect(Collectors.toList());
    }

    public List<ModelClass> sortBatteryLowToHigh() {

        return repository.getAllModelClasss()
                .stream()
                .sorted(Comparator.comparingInt(ModelClass::getBattery))
                .collect(Collectors.toList());
    }
    
    
	}

