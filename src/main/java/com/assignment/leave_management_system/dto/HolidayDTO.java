package com.assignment.leave_management_system.dto;

import java.time.LocalDate;

public class HolidayDTO {

    private LocalDate holidayDate;
    private String description;

    public LocalDate getHolidayDate() {
        return holidayDate;
    }

    public void setHolidayDate(LocalDate holidayDate) {
        this.holidayDate = holidayDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
