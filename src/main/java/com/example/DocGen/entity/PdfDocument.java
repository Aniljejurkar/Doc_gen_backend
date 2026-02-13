package com.example.DocGen.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "pdf_documents")
public class PdfDocument {
    @Id
    private String id;

    private String documentName;
    private String companyName;
    private LocalDateTime downloadedAt;
}
