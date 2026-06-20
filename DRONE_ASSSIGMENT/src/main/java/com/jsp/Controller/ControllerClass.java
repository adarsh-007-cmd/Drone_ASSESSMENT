package com.jsp.Controller;


import org.springframework.stereotype.Controller;
import com.jsp.Service.ServiceClass;


import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ControllerClass {

	
	private final ServiceClass service;

    public ControllerClass(ServiceClass service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute(
                "drones",
                service.getAllModelClasss());

        return "drone_list";
    }

    @GetMapping("/drone/{id}")
    public String details(
            @PathVariable String id,
            Model model) {

        model.addAttribute(
                "drone",
                service.getModelClass(id));

        return "drone_detail";
    }

    @GetMapping("/search")
    public String search(
            @RequestParam String keyword,
            Model model) {

        model.addAttribute(
                "drones",
                service.search(keyword));

        return "drone_list";
    }

    @GetMapping("/filter")
    public String filter(
            @RequestParam String status,
            Model model) {

        model.addAttribute(
                "drones",
                service.filter(status));

        return "drone_list";
    }

    @GetMapping("/sort/high")
    public String sortHigh(Model model) {

        model.addAttribute(
                "drones",
                service.sortBatteryHighToLow());

        return "drone_list";
    }

    @GetMapping("/sort/low")
    public String sortLow(Model model) {

        model.addAttribute(
                "drones",
                service.sortBatteryLowToHigh());

        return "drone_list";
}
}
