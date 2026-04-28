package com.example.ProjectBackend.Controller;

import com.example.ProjectBackend.Entity.Child;
import com.example.ProjectBackend.Service.ChildService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/child")
public class ChildController {
    @Autowired
    private ChildService childService;

    public ChildController(ChildService childService) {
        this.childService = childService;
    }

    @PostMapping("/add/{customerId}")
    public Child addChild(@RequestBody Child child,
                          @PathVariable Long customerId) {
        return childService.addChild(child, customerId);
    }

    @GetMapping("/all")
    public List<Child> getAll() {
        return childService.getAllChildren();
    }

    @GetMapping("/{id}")
    public Child getById(@PathVariable Long id) {
        return childService.getChildById(id);
    }

    @GetMapping("/customer/{customerId}")
    public List<Child> getByCustomer(@PathVariable Long customerId) {
        return childService.getChildrenByCustomer(customerId);
    }

    @PutMapping("/update/{id}")
    public Child update(@PathVariable Long id,
                        @RequestBody Child child) {
        return childService.updateChild(id, child);
    }
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        childService.deleteChild(id);
        return "Child deleted successfully";
    }




}
