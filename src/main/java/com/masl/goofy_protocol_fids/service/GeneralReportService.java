package com.masl.goofy_protocol_fids.service;

import com.masl.goofy_protocol_commons.dto.common.request.GeneralReportDto;
import com.masl.goofy_protocol_commons.exception.common.client.GenericNotFound;
import com.masl.goofy_protocol_fids.entity.GeneralReport;
import com.masl.goofy_protocol_fids.repository.GeneralReportRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Slf4j
@Service
public class GeneralReportService {
    private final GeneralReportRepository generalReportRepository;

    public GeneralReportService(GeneralReportRepository generalReportRepository) {
        this.generalReportRepository = generalReportRepository;
    }

    public void submitReport(GeneralReportDto reportDto, String optHandle) {
        log.info("Received Report: {} from {}", reportDto, optHandle);
        GeneralReport report = new GeneralReport();
        report.setTitle(reportDto.getTitle());
        report.setDescription(reportDto.getDescription());
        report.setContact(reportDto.getContact());
        report.setOptionalHandle(optHandle);
        report.setCreatedAt(Instant.now());
        generalReportRepository.save(report);
    }

    public List<GeneralReport> getAllReports() {
        return generalReportRepository.findAll();
    }

    public List<GeneralReport> getAllUnresolvedReports() {
        return generalReportRepository.findAllByResolvedAtIsNull();
    }

    public GeneralReport getReportById(Long id) throws GenericNotFound {
        return generalReportRepository.findById(id).orElseThrow(() -> new GenericNotFound(id));
    }

    public void deleteReport(Long id) {
        generalReportRepository.deleteById(id);
    }

    public void setResolvedStatus(Long id, boolean resolved) throws GenericNotFound {
        GeneralReport report = generalReportRepository.findById(id)
                .orElseThrow(() -> new GenericNotFound(id));

        report.setResolvedAt(resolved ? Instant.now() : null);
        generalReportRepository.save(report);
    }
}
