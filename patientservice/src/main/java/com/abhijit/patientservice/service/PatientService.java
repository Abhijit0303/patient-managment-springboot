package com.abhijit.patientservice.service;

import com.abhijit.patientservice.dto.PatientResponseDTO;
import com.abhijit.patientservice.mapper.PatientMapper;
import com.abhijit.patientservice.model.Patient;
import com.abhijit.patientservice.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PatientService {
    private PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public List<PatientResponseDTO> getPatients() {
        List<Patient> patients = patientRepository.findAll();

        List<PatientResponseDTO> patientResponseDTOS = patients.stream()
                .map(patient -> PatientMapper.toDTO(patient)).toList();

        return patientResponseDTOS;

    }
}
