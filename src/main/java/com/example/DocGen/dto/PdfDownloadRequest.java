package com.example.DocGen.dto;

import lombok.Data;

@Data
public class PdfDownloadRequest {
    private String documentName;
    private String companyName;
}
