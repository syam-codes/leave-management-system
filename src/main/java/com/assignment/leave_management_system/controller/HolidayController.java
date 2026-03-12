package com.assignment.leave_management_system.controller;


import com.assignment.leave_management_system.dto.HolidayDTO;
import com.assignment.leave_management_system.service.HolidayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/holidays")
public class HolidayController {

    @Autowired
    private HolidayService holidayService;

    @PostMapping
    public HolidayDTO addHoliday(@RequestBody HolidayDTO dto) {
        return holidayService.addHoliday(dto);
    }

    @GetMapping
    public List<HolidayDTO> getAllHolidays() {
        return holidayService.getAllHolidays();
    }

}
