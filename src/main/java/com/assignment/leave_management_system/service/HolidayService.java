package com.assignment.leave_management_system.service;

import com.assignment.leave_management_system.dto.HolidayDTO;
import java.util.List;

public interface HolidayService {

    HolidayDTO addHoliday(HolidayDTO dto);

    List<HolidayDTO> getAllHolidays();

}