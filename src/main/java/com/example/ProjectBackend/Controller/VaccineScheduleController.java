package com.example.ProjectBackend.Controller;

import com.example.ProjectBackend.Entity.VaccineSchedule;
import com.example.ProjectBackend.Service.VaccineScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/Schedule")
public class VaccineScheduleController {
    @Autowired
    private VaccineScheduleService scheduleService;

    @PostMapping("/add/{vaccineId}")
    public VaccineSchedule addSchedule(@RequestBody VaccineSchedule schedule,
                                       @PathVariable Long vaccineId) {
        return scheduleService.addSchedule(schedule, vaccineId);
    }
    @GetMapping("/all")
    public List<VaccineSchedule> getAll() {
        return scheduleService.getAllSchedules();
    }
    @GetMapping("/{id}")
    public VaccineSchedule getById(@PathVariable Long id) {
        return scheduleService.getScheduleById(id);
    }
    @GetMapping("/vaccine/{vaccineId}")
    public List<VaccineSchedule> getByVaccine(@PathVariable Long vaccineId) {
        return scheduleService.getSchedulesByVaccine(vaccineId);
    }
    @PutMapping("/update/{id}")
    public VaccineSchedule update(@PathVariable Long id,
                                  @RequestBody VaccineSchedule schedule) {
        return scheduleService.updateSchedule(id, schedule);
    }
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        scheduleService.deleteSchedule(id);
        return "Schedule deleted successfully";
    }



}
