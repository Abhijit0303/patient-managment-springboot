package com.abhijit.patientservice.mapper;

import com.abhijit.patientservice.dto.PatientResponseDTO;
import com.abhijit.patientservice.model.Patient;

public class PatientMapper {
    public static PatientResponseDTO toDTO(Patient p) {
        PatientResponseDTO dto = new PatientResponseDTO();
        dto.setId(p.getId().toString());
        dto.setName(p.getName());
        dto.setAddress(p.getAddress());
        dto.setEmail(p.getEmail());
        dto.setDateOfBirth(p.getDateOfBirth().toString());

        return dto;
    }
}
