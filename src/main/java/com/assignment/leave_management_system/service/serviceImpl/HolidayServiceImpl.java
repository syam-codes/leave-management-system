package com.assignment.leave_management_system.service.serviceImpl;

import com.assignment.leave_management_system.dto.HolidayDTO;
import com.assignment.leave_management_system.entity.Holiday;
import com.assignment.leave_management_system.repository.HolidayRepository;
import com.assignment.leave_management_system.service.HolidayService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class HolidayServiceImpl implements HolidayService {

    @Autowired
    private HolidayRepository holidayRepository;

    @Override
    public HolidayDTO addHoliday(HolidayDTO dto) {

        Holiday holiday = new Holiday();

        holiday.setHolidayDate(dto.getHolidayDate());
        holiday.setDescription(dto.getDescription());

        holidayRepository.save(holiday);

        return dto;
    }

    @Override
    public List<HolidayDTO> getAllHolidays() {

        return holidayRepository.findAll()
                .stream()
                .map(h -> {

                    HolidayDTO dto = new HolidayDTO();

                    dto.setHolidayDate(h.getHolidayDate());
                    dto.setDescription(h.getDescription());

                    return dto;

                }).collect(Collectors.toList());
    }
}