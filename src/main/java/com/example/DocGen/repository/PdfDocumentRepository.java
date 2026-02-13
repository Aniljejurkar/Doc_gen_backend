package com.example.DocGen.repository;

import com.example.DocGen.entity.PdfDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PdfDocumentRepository extends MongoRepository<PdfDocument, String> {

    long countByCompanyName(String companyName);
}
