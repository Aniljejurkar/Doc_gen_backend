package com.example.DocGen.controller;

import com.example.DocGen.dto.PdfDownloadRequest;
import com.example.DocGen.service.PdfDocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pdf")
@RequiredArgsConstructor
@CrossOrigin
public class PdfDocumentController {
    private final PdfDocumentService service;

    // ✅ FIXED
    @PostMapping("/success")
    public String saveDownload(@RequestBody PdfDownloadRequest request) {

        service.saveSuccessfulDownload(
                request.getDocumentName(),
                request.getCompanyName()
        );

        return "Download counted successfully";
    }

    @GetMapping("/count")
    public long getTotalCount() {
        return service.getTotalDownloads();
    }

    @GetMapping("/count/{companyName}")
    public long getCompanyCount(@PathVariable String companyName) {
        return service.getCompanyDownloadCount(companyName);
    }
}
