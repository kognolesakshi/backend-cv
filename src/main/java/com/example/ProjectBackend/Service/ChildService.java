package com.example.ProjectBackend.Service;

import com.example.ProjectBackend.Entity.Child;
import com.example.ProjectBackend.Entity.Customer;
import com.example.ProjectBackend.Repository.ChildRepository;

import com.example.ProjectBackend.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChildService {
    @Autowired
    private ChildRepository childRepository;

    @Autowired
    private CustomerRepository customerRepository;


    public Child addChild(Child child, Long customerId) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        child.setCustomer(customer);
        return childRepository.save(child);
    }
    public List<Child> getAllChildren() {
        return childRepository.findAll();
    }
    public Child getChildById(Long id) {
        return childRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Child not found"));
    }
    public List<Child> getChildrenByCustomer(Long customerId) {
        return childRepository.findByCustomerId(customerId);
    }
    public Child updateChild(Long id, Child updated) {
        Child child = getChildById(id);

        child.setName(updated.getName());
        child.setBirthDate(updated.getBirthDate());
        child.setAge(updated.getAge());
        child.setWeight(updated.getWeight());
        child.setHeight(updated.getHeight());
        child.setMedicalHistory(updated.getMedicalHistory());

        return childRepository.save(child);
    }
    public void deleteChild(Long id) {
        childRepository.deleteById(id);
    }

}



