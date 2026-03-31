package com.resumeforge.controller;

import com.resumeforge.dto.ResumeDTO;
import com.resumeforge.service.PdfExportService;
import com.resumeforge.service.WordExportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 简历导出控制器
 * 提供 PDF 和 Word 格式的简历导出接口
 */
@RestController
@RequestMapping("/api/resume")
@CrossOrigin(origins = "*")
public class ResumeController {

    @Autowired
    private PdfExportService pdfExportService;

    @Autowired
    private WordExportService wordExportService;

    /**
     * 导出简历为 PDF
     */
    @PostMapping("/export/pdf")
    public ResponseEntity<byte[]> exportPdf(@RequestBody ResumeDTO resume) {
        try {
            byte[] pdfBytes = pdfExportService.exportToPdf(resume);
            
            // 生成文件名
            String fileName = "resume_" + System.currentTimeMillis() + ".pdf";
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", fileName);
            headers.setContentLength(pdfBytes.length);
            
            return ResponseEntity.ok()
                    .headers(headers)
                    .body(pdfBytes);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * 导出简历为 Word
     */
    @PostMapping("/export/word")
    public ResponseEntity<byte[]> exportWord(@RequestBody ResumeDTO resume) {
        try {
            byte[] wordBytes = wordExportService.exportToWord(resume);
            
            // 生成文件名
            String fileName = "resume_" + System.currentTimeMillis() + ".docx";
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.parseMediaType(
                    "application/vnd.openxmlformats-officedocument.wordprocessingml.document"));
            headers.setContentDispositionFormData("attachment", fileName);
            headers.setContentLength(wordBytes.length);
            
            return ResponseEntity.ok()
                    .headers(headers)
                    .body(wordBytes);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * 健康检查接口
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("ResumeForge is running!");
    }
}
