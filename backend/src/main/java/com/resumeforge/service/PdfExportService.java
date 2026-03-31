package com.resumeforge.service;

import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.borders.Border;
import com.itextpdf.layout.borders.SolidBorder;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Div;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import com.resumeforge.dto.*;
import com.resumeforge.util.ResumeHelper;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;

/**
 * PDF导出服务
 * 使用iText7生成专业简历PDF
 * 支持经典、现代、简约三种模板样式
 */
@Service
public class PdfExportService {

    // 经典模板颜色
    private static final DeviceRgb CLASSIC_PRIMARY = new DeviceRgb(0, 0, 0);
    private static final DeviceRgb CLASSIC_SECONDARY = new DeviceRgb(100, 100, 100);
    
    // 现代模板颜色
    private static final DeviceRgb MODERN_PRIMARY = new DeviceRgb(41, 98, 255);
    private static final DeviceRgb MODERN_SIDEBAR = new DeviceRgb(41, 98, 255);
    
    // 简约模板颜色
    private static final DeviceRgb MINIMAL_PRIMARY = new DeviceRgb(60, 60, 60);

    /**
     * 导出简历为PDF字节数组
     */
    public byte[] exportToPdf(ResumeDTO resume) throws Exception {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(baos);
        PdfDocument pdf = new PdfDocument(writer);
        
        Document document = new Document(pdf, PageSize.A4);
        document.setMargins(40, 40, 40, 40);

        // 创建中文字体
        PdfFont font = PdfFontFactory.createFont("STSong-Light", "UniGB-UCS2-H");
        PdfFont boldFont = PdfFontFactory.createFont("STSong-Light", "UniGB-UCS2-H");

        String template = resume.getTemplate();
        if ("modern".equals(template)) {
            renderModernTemplate(document, resume, font, boldFont);
        } else if ("minimal".equals(template)) {
            renderMinimalTemplate(document, resume, font, boldFont);
        } else {
            renderClassicTemplate(document, resume, font, boldFont);
        }

        document.close();
        return baos.toByteArray();
    }

    // ========== 经典模板 ==========
    private void renderClassicTemplate(Document document, ResumeDTO resume, 
                                        PdfFont font, PdfFont boldFont) throws Exception {
        // 姓名
        if (resume.getBasicInfo() != null && !ResumeHelper.isEmpty(resume.getBasicInfo().getName())) {
            Paragraph name = new Paragraph(resume.getBasicInfo().getName())
                    .setFont(boldFont).setFontSize(24).setFontColor(CLASSIC_PRIMARY)
                    .setTextAlignment(TextAlignment.CENTER).setMarginBottom(5);
            document.add(name);
        }

        renderClassicBasicInfo(document, resume, font);

        if (ResumeHelper.isSectionEnabled(resume, "education") && !ResumeHelper.isEmpty(resume.getEducations())) {
            renderClassicSectionTitle(document, "教育经历", boldFont);
            for (Education edu : resume.getEducations()) {
                renderClassicEducation(edu, document, font, boldFont);
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "work") && !ResumeHelper.isEmpty(resume.getWorkExperiences())) {
            renderClassicSectionTitle(document, "工作经历", boldFont);
            for (WorkExperience work : resume.getWorkExperiences()) {
                renderClassicWorkExperience(work, document, font, boldFont);
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "project") && !ResumeHelper.isEmpty(resume.getProjectExperiences())) {
            renderClassicSectionTitle(document, "项目经历", boldFont);
            for (ProjectExperience project : resume.getProjectExperiences()) {
                renderClassicProject(project, document, font, boldFont);
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "skills") && resume.getSkills() != null) {
            renderClassicSectionTitle(document, "技能特长", boldFont);
            renderClassicSkills(resume.getSkills(), document, font);
        }

        if (ResumeHelper.isSectionEnabled(resume, "awards") && !ResumeHelper.isEmpty(resume.getAwards())) {
            renderClassicSectionTitle(document, "荣誉奖项", boldFont);
            for (Award award : resume.getAwards()) {
                renderClassicAward(award, document, font);
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "selfEvaluation") && !ResumeHelper.isEmpty(resume.getSelfEvaluation())) {
            renderClassicSectionTitle(document, "自我评价", boldFont);
            document.add(new Paragraph(resume.getSelfEvaluation())
                    .setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY).setMarginLeft(20).setMarginBottom(10));
        }

        if (ResumeHelper.isSectionEnabled(resume, "certificates") && !ResumeHelper.isEmpty(resume.getCertificates())) {
            renderClassicSectionTitle(document, "证书资质", boldFont);
            for (Certificate cert : resume.getCertificates()) {
                renderClassicCertificate(cert, document, font);
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "hobbies") && !ResumeHelper.isEmpty(resume.getHobbies())) {
            renderClassicSectionTitle(document, "兴趣爱好", boldFont);
            document.add(new Paragraph(resume.getHobbies())
                    .setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY).setMarginLeft(20).setMarginBottom(10));
        }

        if (ResumeHelper.isSectionEnabled(resume, "socialLinks") && resume.getSocialLinks() != null) {
            renderClassicSectionTitle(document, "社交链接", boldFont);
            renderClassicSocialLinks(resume.getSocialLinks(), document, font);
        }
    }

    private void renderClassicBasicInfo(Document document, ResumeDTO resume, PdfFont font) {
        BasicInfo basic = resume.getBasicInfo();
        if (basic == null) return;

        Div infoDiv = new Div().setTextAlignment(TextAlignment.CENTER).setMarginBottom(15);
        StringBuilder sb = new StringBuilder();
        if (!ResumeHelper.isEmpty(basic.getGender())) sb.append(basic.getGender()).append(" | ");
        if (!ResumeHelper.isEmpty(basic.getAge())) sb.append(basic.getAge()).append("岁 | ");
        if (!ResumeHelper.isEmpty(basic.getCity())) sb.append(basic.getCity()).append(" | ");
        if (!ResumeHelper.isEmpty(basic.getPhone())) sb.append(basic.getPhone()).append(" | ");
        if (!ResumeHelper.isEmpty(basic.getEmail())) sb.append(basic.getEmail());
        
        if (sb.length() > 0) {
            infoDiv.add(new Paragraph(sb.toString())
                    .setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY));
        }
        if (!ResumeHelper.isEmpty(basic.getTargetPosition())) {
            infoDiv.add(new Paragraph("求职意向：" + basic.getTargetPosition())
                    .setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY));
        }
        document.add(infoDiv);
    }

    private void renderClassicSectionTitle(Document document, String title, PdfFont boldFont) {
        document.add(new Paragraph(title)
                .setFont(boldFont).setFontSize(14).setFontColor(CLASSIC_PRIMARY)
                .setMarginTop(12).setMarginBottom(8)
                .setBorderBottom(new SolidBorder(CLASSIC_PRIMARY, 1)).setPaddingBottom(5));
    }

    private void renderClassicEducation(Education edu, Document document, PdfFont font, PdfFont boldFont) {
        Div eduDiv = new Div().setMarginLeft(20).setMarginBottom(8);
        String header = edu.getSchoolName() + " | " + ResumeHelper.getDegreeText(edu.getDegree()) + 
                        " | " + ResumeHelper.safeString(edu.getMajor());
        if (!ResumeHelper.isEmpty(edu.getStartDate())) {
            header += " | " + edu.getStartDate() + " - " + ResumeHelper.safeString(edu.getEndDate());
        }
        eduDiv.add(new Paragraph(header).setFont(boldFont).setFontSize(11).setMarginBottom(3));
        if (!ResumeHelper.isEmpty(edu.getGpa())) {
            eduDiv.add(new Paragraph("GPA/排名：" + edu.getGpa()).setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY));
        }
        if (!ResumeHelper.isEmpty(edu.getCourses())) {
            eduDiv.add(new Paragraph("主修课程：" + edu.getCourses()).setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY));
        }
        if (!ResumeHelper.isEmpty(edu.getAwards())) {
            eduDiv.add(new Paragraph("获奖情况：" + edu.getAwards()).setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY));
        }
        document.add(eduDiv);
    }

    private void renderClassicWorkExperience(WorkExperience work, Document document, PdfFont font, PdfFont boldFont) {
        Div workDiv = new Div().setMarginLeft(20).setMarginBottom(8);
        String header = work.getCompanyName() + " | " + ResumeHelper.safeString(work.getPosition());
        if (!ResumeHelper.isEmpty(work.getStartDate())) {
            header += " | " + work.getStartDate() + " - " + ResumeHelper.safeString(work.getEndDate());
        }
        workDiv.add(new Paragraph(header).setFont(boldFont).setFontSize(11).setMarginBottom(3));
        if (!ResumeHelper.isEmpty(work.getDescription())) {
            workDiv.add(new Paragraph("工作描述：" + work.getDescription()).setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY));
        }
        if (!ResumeHelper.isEmpty(work.getAchievements())) {
            workDiv.add(new Paragraph("主要成就：" + work.getAchievements()).setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY));
        }
        document.add(workDiv);
    }

    private void renderClassicProject(ProjectExperience project, Document document, PdfFont font, PdfFont boldFont) {
        Div projDiv = new Div().setMarginLeft(20).setMarginBottom(8);
        String header = project.getProjectName() + " | " + ResumeHelper.safeString(project.getRole());
        if (!ResumeHelper.isEmpty(project.getStartDate())) {
            header += " | " + project.getStartDate() + " - " + ResumeHelper.safeString(project.getEndDate());
        }
        projDiv.add(new Paragraph(header).setFont(boldFont).setFontSize(11).setMarginBottom(3));
        if (!ResumeHelper.isEmpty(project.getTechStack())) {
            projDiv.add(new Paragraph("技术栈：" + project.getTechStack()).setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY));
        }
        if (!ResumeHelper.isEmpty(project.getDescription())) {
            projDiv.add(new Paragraph("项目描述：" + project.getDescription()).setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY));
        }
        if (!ResumeHelper.isEmpty(project.getResults())) {
            projDiv.add(new Paragraph("项目成果：" + project.getResults()).setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY));
        }
        document.add(projDiv);
    }

    private void renderClassicSkills(Skills skills, Document document, PdfFont font) {
        Div skillsDiv = new Div().setMarginLeft(20).setMarginBottom(10);
        if (skills.getItems() != null) {
            for (SkillItem item : skills.getItems()) {
                skillsDiv.add(new Paragraph(item.getName() + "（" + ResumeHelper.getSkillLevelText(item.getLevel()) + "）")
                        .setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY));
            }
        }
        if (skills.getLanguages() != null && !skills.getLanguages().isEmpty()) {
            StringBuilder langSb = new StringBuilder("语言能力：");
            for (LanguageSkill lang : skills.getLanguages()) {
                langSb.append(lang.getLanguage()).append("（").append(lang.getLevel()).append("）");
                if (skills.getLanguages().indexOf(lang) < skills.getLanguages().size() - 1) {
                    langSb.append("、");
                }
            }
            skillsDiv.add(new Paragraph(langSb.toString()).setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY));
        }
        document.add(skillsDiv);
    }

    private void renderClassicAward(Award award, Document document, PdfFont font) {
        String text = award.getAwardName();
        if (!ResumeHelper.isEmpty(award.getOrganization())) text += " | " + award.getOrganization();
        if (!ResumeHelper.isEmpty(award.getDate())) text += " | " + award.getDate();
        document.add(new Paragraph(text).setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY)
                .setMarginLeft(20).setMarginBottom(5));
    }

    private void renderClassicCertificate(Certificate cert, Document document, PdfFont font) {
        String text = cert.getCertName();
        if (!ResumeHelper.isEmpty(cert.getOrganization())) text += " | " + cert.getOrganization();
        if (!ResumeHelper.isEmpty(cert.getDate())) text += " | " + cert.getDate();
        document.add(new Paragraph(text).setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY)
                .setMarginLeft(20).setMarginBottom(5));
    }

    private void renderClassicSocialLinks(SocialLinks links, Document document, PdfFont font) {
        Div linksDiv = new Div().setMarginLeft(20).setMarginBottom(10);
        if (!ResumeHelper.isEmpty(links.getGithub())) linksDiv.add(new Paragraph("GitHub: " + links.getGithub()).setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY));
        if (!ResumeHelper.isEmpty(links.getLinkedin())) linksDiv.add(new Paragraph("LinkedIn: " + links.getLinkedin()).setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY));
        if (!ResumeHelper.isEmpty(links.getBlog())) linksDiv.add(new Paragraph("博客: " + links.getBlog()).setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY));
        if (!ResumeHelper.isEmpty(links.getJuejin())) linksDiv.add(new Paragraph("掘金: " + links.getJuejin()).setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY));
        document.add(linksDiv);
    }

    // ========== 现代模板 ==========
    private void renderModernTemplate(Document document, ResumeDTO resume, PdfFont font, PdfFont boldFont) throws Exception {
        float[] columnWidths = {1.5f, 3.5f};
        Table mainTable = new Table(UnitValue.createPercentLayout(columnWidths)).useAllAvailableWidth();

        // 左侧栏
        Cell sidebarCell = new Cell().setBackgroundColor(MODERN_SIDEBAR).setBorder(Border.NO_BORDER).setPadding(15);
        Div sidebarContent = new Div();
        
        if (resume.getBasicInfo() != null) {
            BasicInfo basic = resume.getBasicInfo();
            if (!ResumeHelper.isEmpty(basic.getName())) {
                sidebarContent.add(new Paragraph(basic.getName()).setFont(boldFont).setFontSize(18).setFontColor(ColorConstants.WHITE).setMarginBottom(10));
            }
            if (!ResumeHelper.isEmpty(basic.getPhone())) sidebarContent.add(new Paragraph("📱 " + basic.getPhone()).setFont(font).setFontSize(9).setFontColor(ColorConstants.WHITE));
            if (!ResumeHelper.isEmpty(basic.getEmail())) sidebarContent.add(new Paragraph("✉ " + basic.getEmail()).setFont(font).setFontSize(9).setFontColor(ColorConstants.WHITE));
            if (!ResumeHelper.isEmpty(basic.getCity())) sidebarContent.add(new Paragraph("📍 " + basic.getCity()).setFont(font).setFontSize(9).setFontColor(ColorConstants.WHITE));
            if (!ResumeHelper.isEmpty(basic.getTargetPosition())) {
                sidebarContent.add(new Paragraph("\n求职意向").setFont(boldFont).setFontSize(11).setFontColor(ColorConstants.WHITE));
                sidebarContent.add(new Paragraph(basic.getTargetPosition()).setFont(font).setFontSize(9).setFontColor(ColorConstants.WHITE));
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "skills") && resume.getSkills() != null) {
            sidebarContent.add(new Paragraph("\n技能特长").setFont(boldFont).setFontSize(11).setFontColor(ColorConstants.WHITE));
            Skills skills = resume.getSkills();
            if (skills.getItems() != null) {
                for (SkillItem item : skills.getItems()) {
                    sidebarContent.add(new Paragraph("• " + item.getName() + " " + ResumeHelper.getSkillLevelText(item.getLevel()))
                            .setFont(font).setFontSize(9).setFontColor(ColorConstants.WHITE));
                }
            }
            if (skills.getLanguages() != null) {
                for (LanguageSkill lang : skills.getLanguages()) {
                    sidebarContent.add(new Paragraph("• " + lang.getLanguage() + ": " + lang.getLevel()).setFont(font).setFontSize(9).setFontColor(ColorConstants.WHITE));
                }
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "socialLinks") && resume.getSocialLinks() != null) {
            sidebarContent.add(new Paragraph("\n社交链接").setFont(boldFont).setFontSize(11).setFontColor(ColorConstants.WHITE));
            SocialLinks links = resume.getSocialLinks();
            if (!ResumeHelper.isEmpty(links.getGithub())) sidebarContent.add(new Paragraph("GitHub").setFont(font).setFontSize(9).setFontColor(ColorConstants.WHITE));
            if (!ResumeHelper.isEmpty(links.getLinkedin())) sidebarContent.add(new Paragraph("LinkedIn").setFont(font).setFontSize(9).setFontColor(ColorConstants.WHITE));
        }

        sidebarCell.add(sidebarContent);
        mainTable.addCell(sidebarCell);

        // 右侧内容
        Cell contentCell = new Cell().setBorder(Border.NO_BORDER).setPadding(15);
        Div contentDiv = new Div();

        if (ResumeHelper.isSectionEnabled(resume, "education") && !ResumeHelper.isEmpty(resume.getEducations())) {
            contentDiv.add(renderModernSectionTitle("教育经历", boldFont));
            for (Education edu : resume.getEducations()) {
                contentDiv.add(renderModernEducation(edu, font, boldFont));
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "work") && !ResumeHelper.isEmpty(resume.getWorkExperiences())) {
            contentDiv.add(renderModernSectionTitle("工作经历", boldFont));
            for (WorkExperience work : resume.getWorkExperiences()) {
                contentDiv.add(renderModernWorkExperience(work, font, boldFont));
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "project") && !ResumeHelper.isEmpty(resume.getProjectExperiences())) {
            contentDiv.add(renderModernSectionTitle("项目经历", boldFont));
            for (ProjectExperience project : resume.getProjectExperiences()) {
                contentDiv.add(renderModernProject(project, font, boldFont));
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "awards") && !ResumeHelper.isEmpty(resume.getAwards())) {
            contentDiv.add(renderModernSectionTitle("荣誉奖项", boldFont));
            for (Award award : resume.getAwards()) {
                contentDiv.add(renderModernAward(award, font));
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "selfEvaluation") && !ResumeHelper.isEmpty(resume.getSelfEvaluation())) {
            contentDiv.add(renderModernSectionTitle("自我评价", boldFont));
            contentDiv.add(new Paragraph(resume.getSelfEvaluation()).setFont(font).setFontSize(10).setMarginLeft(10).setMarginBottom(10));
        }

        if (ResumeHelper.isSectionEnabled(resume, "certificates") && !ResumeHelper.isEmpty(resume.getCertificates())) {
            contentDiv.add(renderModernSectionTitle("证书资质", boldFont));
            for (Certificate cert : resume.getCertificates()) {
                contentDiv.add(renderModernCertificate(cert, font));
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "hobbies") && !ResumeHelper.isEmpty(resume.getHobbies())) {
            contentDiv.add(renderModernSectionTitle("兴趣爱好", boldFont));
            contentDiv.add(new Paragraph(resume.getHobbies()).setFont(font).setFontSize(10).setMarginLeft(10).setMarginBottom(10));
        }

        contentCell.add(contentDiv);
        mainTable.addCell(contentCell);
        document.add(mainTable);
    }

    private Div renderModernSectionTitle(String title, PdfFont boldFont) {
        Div titleDiv = new Div().setMarginTop(10).setMarginBottom(5)
                .setBorderLeft(new SolidBorder(MODERN_PRIMARY, 3)).setPaddingLeft(8);
        titleDiv.add(new Paragraph(title).setFont(boldFont).setFontSize(13).setFontColor(MODERN_PRIMARY));
        return titleDiv;
    }

    private Div renderModernEducation(Education edu, PdfFont font, PdfFont boldFont) {
        Div eduDiv = new Div().setMarginLeft(10).setMarginBottom(8);
        String header = edu.getSchoolName() + " | " + ResumeHelper.getDegreeText(edu.getDegree()) + " | " + ResumeHelper.safeString(edu.getMajor());
        if (!ResumeHelper.isEmpty(edu.getStartDate())) header += " | " + edu.getStartDate() + " - " + ResumeHelper.safeString(edu.getEndDate());
        eduDiv.add(new Paragraph(header).setFont(boldFont).setFontSize(10));
        if (!ResumeHelper.isEmpty(edu.getGpa())) eduDiv.add(new Paragraph("GPA/排名: " + edu.getGpa()).setFont(font).setFontSize(9));
        return eduDiv;
    }

    private Div renderModernWorkExperience(WorkExperience work, PdfFont font, PdfFont boldFont) {
        Div workDiv = new Div().setMarginLeft(10).setMarginBottom(8);
        String header = work.getCompanyName() + " | " + ResumeHelper.safeString(work.getPosition());
        if (!ResumeHelper.isEmpty(work.getStartDate())) header += " | " + work.getStartDate() + " - " + ResumeHelper.safeString(work.getEndDate());
        workDiv.add(new Paragraph(header).setFont(boldFont).setFontSize(10));
        if (!ResumeHelper.isEmpty(work.getDescription())) workDiv.add(new Paragraph(work.getDescription()).setFont(font).setFontSize(9));
        if (!ResumeHelper.isEmpty(work.getAchievements())) workDiv.add(new Paragraph("成就: " + work.getAchievements()).setFont(font).setFontSize(9));
        return workDiv;
    }

    private Div renderModernProject(ProjectExperience project, PdfFont font, PdfFont boldFont) {
        Div projDiv = new Div().setMarginLeft(10).setMarginBottom(8);
        String header = project.getProjectName() + " | " + ResumeHelper.safeString(project.getRole());
        if (!ResumeHelper.isEmpty(project.getStartDate())) header += " | " + project.getStartDate() + " - " + ResumeHelper.safeString(project.getEndDate());
        projDiv.add(new Paragraph(header).setFont(boldFont).setFontSize(10));
        if (!ResumeHelper.isEmpty(project.getTechStack())) projDiv.add(new Paragraph("技术栈: " + project.getTechStack()).setFont(font).setFontSize(9));
        if (!ResumeHelper.isEmpty(project.getDescription())) projDiv.add(new Paragraph(project.getDescription()).setFont(font).setFontSize(9));
        if (!ResumeHelper.isEmpty(project.getResults())) projDiv.add(new Paragraph("成果: " + project.getResults()).setFont(font).setFontSize(9));
        return projDiv;
    }

    private Paragraph renderModernAward(Award award, PdfFont font) {
        String text = award.getAwardName();
        if (!ResumeHelper.isEmpty(award.getDate())) text += " | " + award.getDate();
        return new Paragraph(text).setFont(font).setFontSize(10).setMarginLeft(10).setMarginBottom(3);
    }

    private Paragraph renderModernCertificate(Certificate cert, PdfFont font) {
        String text = cert.getCertName();
        if (!ResumeHelper.isEmpty(cert.getOrganization())) text += " | " + cert.getOrganization();
        if (!ResumeHelper.isEmpty(cert.getDate())) text += " | " + cert.getDate();
        return new Paragraph(text).setFont(font).setFontSize(10).setMarginLeft(10).setMarginBottom(3);
    }

    // ========== 简约模板 ==========
    private void renderMinimalTemplate(Document document, ResumeDTO resume, PdfFont font, PdfFont boldFont) throws Exception {
        document.setMargins(60, 80, 60, 80);

        if (resume.getBasicInfo() != null && !ResumeHelper.isEmpty(resume.getBasicInfo().getName())) {
            document.add(new Paragraph(resume.getBasicInfo().getName())
                    .setFont(boldFont).setFontSize(28).setFontColor(MINIMAL_PRIMARY)
                    .setTextAlignment(TextAlignment.CENTER).setMarginBottom(20));
        }

        if (resume.getBasicInfo() != null) {
            BasicInfo basic = resume.getBasicInfo();
            Div contactDiv = new Div().setTextAlignment(TextAlignment.CENTER).setMarginBottom(30);
            StringBuilder contact = new StringBuilder();
            if (!ResumeHelper.isEmpty(basic.getCity())) contact.append(basic.getCity()).append("  ·  ");
            if (!ResumeHelper.isEmpty(basic.getPhone())) contact.append(basic.getPhone()).append("  ·  ");
            if (!ResumeHelper.isEmpty(basic.getEmail())) contact.append(basic.getEmail());
            if (contact.length() > 0) contactDiv.add(new Paragraph(contact.toString()).setFont(font).setFontSize(11).setFontColor(CLASSIC_SECONDARY));
            if (!ResumeHelper.isEmpty(basic.getTargetPosition())) {
                contactDiv.add(new Paragraph(basic.getTargetPosition()).setFont(font).setFontSize(11).setFontColor(MODERN_PRIMARY).setMarginTop(5));
            }
            document.add(contactDiv);
        }

        if (ResumeHelper.isSectionEnabled(resume, "education") && !ResumeHelper.isEmpty(resume.getEducations())) {
            renderMinimalSectionTitle(document, "Education", boldFont);
            for (Education edu : resume.getEducations()) renderMinimalEducation(edu, document, font, boldFont);
        }

        if (ResumeHelper.isSectionEnabled(resume, "work") && !ResumeHelper.isEmpty(resume.getWorkExperiences())) {
            renderMinimalSectionTitle(document, "Experience", boldFont);
            for (WorkExperience work : resume.getWorkExperiences()) renderMinimalWorkExperience(work, document, font, boldFont);
        }

        if (ResumeHelper.isSectionEnabled(resume, "project") && !ResumeHelper.isEmpty(resume.getProjectExperiences())) {
            renderMinimalSectionTitle(document, "Projects", boldFont);
            for (ProjectExperience project : resume.getProjectExperiences()) renderMinimalProject(project, document, font, boldFont);
        }

        if (ResumeHelper.isSectionEnabled(resume, "skills") && resume.getSkills() != null) {
            renderMinimalSectionTitle(document, "Skills", boldFont);
            renderMinimalSkills(resume.getSkills(), document, font);
        }

        if (ResumeHelper.isSectionEnabled(resume, "awards") && !ResumeHelper.isEmpty(resume.getAwards())) {
            renderMinimalSectionTitle(document, "Awards", boldFont);
            for (Award award : resume.getAwards()) renderMinimalAward(award, document, font);
        }

        if (ResumeHelper.isSectionEnabled(resume, "selfEvaluation") && !ResumeHelper.isEmpty(resume.getSelfEvaluation())) {
            renderMinimalSectionTitle(document, "About Me", boldFont);
            document.add(new Paragraph(resume.getSelfEvaluation()).setFont(font).setFontSize(11).setFontColor(CLASSIC_SECONDARY).setMarginBottom(20));
        }

        if (ResumeHelper.isSectionEnabled(resume, "certificates") && !ResumeHelper.isEmpty(resume.getCertificates())) {
            renderMinimalSectionTitle(document, "Certifications", boldFont);
            for (Certificate cert : resume.getCertificates()) renderMinimalCertificate(cert, document, font);
        }

        if (ResumeHelper.isSectionEnabled(resume, "hobbies") && !ResumeHelper.isEmpty(resume.getHobbies())) {
            renderMinimalSectionTitle(document, "Interests", boldFont);
            document.add(new Paragraph(resume.getHobbies()).setFont(font).setFontSize(11).setFontColor(CLASSIC_SECONDARY).setMarginBottom(20));
        }
    }

    private void renderMinimalSectionTitle(Document document, String title, PdfFont boldFont) {
        document.add(new Paragraph(title).setFont(boldFont).setFontSize(14).setFontColor(MINIMAL_PRIMARY)
                .setMarginTop(25).setMarginBottom(15).setTextAlignment(TextAlignment.LEFT));
    }

    private void renderMinimalEducation(Education edu, Document document, PdfFont font, PdfFont boldFont) {
        Div eduDiv = new Div().setMarginBottom(12);
        String header = edu.getSchoolName() + "  ·  " + ResumeHelper.getDegreeText(edu.getDegree());
        if (!ResumeHelper.isEmpty(edu.getStartDate())) header += "  ·  " + edu.getStartDate() + " - " + ResumeHelper.safeString(edu.getEndDate());
        eduDiv.add(new Paragraph(header).setFont(boldFont).setFontSize(11).setFontColor(MINIMAL_PRIMARY));
        eduDiv.add(new Paragraph(ResumeHelper.safeString(edu.getMajor())).setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY));
        document.add(eduDiv);
    }

    private void renderMinimalWorkExperience(WorkExperience work, Document document, PdfFont font, PdfFont boldFont) {
        Div workDiv = new Div().setMarginBottom(12);
        String header = ResumeHelper.safeString(work.getPosition()) + "  ·  " + work.getCompanyName();
        if (!ResumeHelper.isEmpty(work.getStartDate())) header += "  ·  " + work.getStartDate() + " - " + ResumeHelper.safeString(work.getEndDate());
        workDiv.add(new Paragraph(header).setFont(boldFont).setFontSize(11).setFontColor(MINIMAL_PRIMARY));
        if (!ResumeHelper.isEmpty(work.getDescription())) workDiv.add(new Paragraph(work.getDescription()).setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY).setMarginTop(3));
        if (!ResumeHelper.isEmpty(work.getAchievements())) workDiv.add(new Paragraph(work.getAchievements()).setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY).setMarginTop(3));
        document.add(workDiv);
    }

    private void renderMinimalProject(ProjectExperience project, Document document, PdfFont font, PdfFont boldFont) {
        Div projDiv = new Div().setMarginBottom(12);
        String header = project.getProjectName();
        if (!ResumeHelper.isEmpty(project.getRole())) header += "  ·  " + project.getRole();
        if (!ResumeHelper.isEmpty(project.getStartDate())) header += "  ·  " + project.getStartDate() + " - " + ResumeHelper.safeString(project.getEndDate());
        projDiv.add(new Paragraph(header).setFont(boldFont).setFontSize(11).setFontColor(MINIMAL_PRIMARY));
        if (!ResumeHelper.isEmpty(project.getTechStack())) projDiv.add(new Paragraph(project.getTechStack()).setFont(font).setFontSize(10).setFontColor(MODERN_PRIMARY).setMarginTop(2));
        if (!ResumeHelper.isEmpty(project.getDescription())) projDiv.add(new Paragraph(project.getDescription()).setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY).setMarginTop(3));
        document.add(projDiv);
    }

    private void renderMinimalSkills(Skills skills, Document document, PdfFont font) {
        Div skillsDiv = new Div().setMarginBottom(20);
        if (skills.getItems() != null) {
            StringBuilder skillsText = new StringBuilder();
            for (SkillItem item : skills.getItems()) {
                if (skillsText.length() > 0) skillsText.append("  ·  ");
                skillsText.append(item.getName());
            }
            if (skillsText.length() > 0) {
                skillsDiv.add(new Paragraph(skillsText.toString()).setFont(font).setFontSize(11).setFontColor(CLASSIC_SECONDARY));
            }
        }
        if (skills.getLanguages() != null) {
            StringBuilder langText = new StringBuilder();
            for (LanguageSkill lang : skills.getLanguages()) {
                if (langText.length() > 0) langText.append("  ·  ");
                langText.append(lang.getLanguage()).append(": ").append(lang.getLevel());
            }
            if (langText.length() > 0) {
                skillsDiv.add(new Paragraph(langText.toString()).setFont(font).setFontSize(10).setFontColor(CLASSIC_SECONDARY));
            }
        }
        document.add(skillsDiv);
    }

    private void renderMinimalAward(Award award, Document document, PdfFont font) {
        String text = award.getAwardName();
        if (!ResumeHelper.isEmpty(award.getDate())) text += "  ·  " + award.getDate();
        if (!ResumeHelper.isEmpty(award.getOrganization())) text += "  ·  " + award.getOrganization();
        document.add(new Paragraph(text).setFont(font).setFontSize(11).setFontColor(CLASSIC_SECONDARY).setMarginBottom(5));
    }

    private void renderMinimalCertificate(Certificate cert, Document document, PdfFont font) {
        String text = cert.getCertName();
        if (!ResumeHelper.isEmpty(cert.getDate())) text += "  ·  " + cert.getDate();
        if (!ResumeHelper.isEmpty(cert.getOrganization())) text += "  ·  " + cert.getOrganization();
        document.add(new Paragraph(text).setFont(font).setFontSize(11).setFontColor(CLASSIC_SECONDARY).setMarginBottom(5));
    }
}
