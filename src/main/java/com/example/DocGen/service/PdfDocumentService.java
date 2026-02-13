package com.example.DocGen.service;

import com.example.DocGen.entity.PdfDocument;
import com.example.DocGen.repository.PdfDocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PdfDocumentService {

    private final PdfDocumentRepository repository;

    public void saveSuccessfulDownload(String documentName, String companyName) {

        PdfDocument pdf = PdfDocument.builder()
                .documentName(documentName)
                .companyName(companyName)
                .downloadedAt(LocalDateTime.now())
                .build();

        repository.save(pdf);
    }

    public long getTotalDownloads() {
        return repository.count();
    }

    public long getCompanyDownloadCount(String companyName) {
        return repository.countByCompanyName(companyName);
    }
}
