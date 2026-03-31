package com.resumeforge.service;

import com.resumeforge.dto.*;
import com.resumeforge.util.ResumeHelper;
import org.apache.poi.xwpf.usermodel.*;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.util.List;

/**
 * Word导出服务
 * 使用Apache POI生成.docx格式简历
 * 支持经典、现代、简约三种模板样式
 */
@Service
public class WordExportService {

    // 经典模板颜色（RGB）
    private static final String CLASSIC_PRIMARY = "000000";
    private static final String CLASSIC_SECONDARY = "646464";
    
    // 现代模板颜色
    private static final String MODERN_PRIMARY = "2962FF";
    
    // 简约模板颜色
    private static final String MINIMAL_PRIMARY = "3C3C3C";

    /**
     * 导出简历为Word字节数组
     */
    public byte[] exportToWord(ResumeDTO resume) throws Exception {
        XWPFDocument document = new XWPFDocument();
        BigInteger defaultFontSize = BigInteger.valueOf(12);
        
        // 根据模板类型生成
        String template = resume.getTemplate();
        if ("modern".equals(template)) {
            renderModernTemplate(document, resume, defaultFontSize);
        } else if ("minimal".equals(template)) {
            renderMinimalTemplate(document, resume, defaultFontSize);
        } else {
            renderClassicTemplate(document, resume, defaultFontSize);
        }

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        document.write(baos);
        document.close();
        return baos.toByteArray();
    }

    // ========== 经典模板 ==========
    private void renderClassicTemplate(XWPFDocument document, ResumeDTO resume, BigInteger defaultFontSize) {
        // 姓名
        if (resume.getBasicInfo() != null && !ResumeHelper.isEmpty(resume.getBasicInfo().getName())) {
            addHeading(document, resume.getBasicInfo().getName(), 24, CLASSIC_PRIMARY, true);
        }

        renderClassicBasicInfo(document, resume);

        if (ResumeHelper.isSectionEnabled(resume, "education") && !ResumeHelper.isEmpty(resume.getEducations())) {
            addSectionTitle(document, "教育经历");
            for (Education edu : resume.getEducations()) {
                renderClassicEducation(edu, document);
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "work") && !ResumeHelper.isEmpty(resume.getWorkExperiences())) {
            addSectionTitle(document, "工作经历");
            for (WorkExperience work : resume.getWorkExperiences()) {
                renderClassicWorkExperience(work, document);
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "project") && !ResumeHelper.isEmpty(resume.getProjectExperiences())) {
            addSectionTitle(document, "项目经历");
            for (ProjectExperience project : resume.getProjectExperiences()) {
                renderClassicProject(project, document);
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "skills") && resume.getSkills() != null) {
            addSectionTitle(document, "技能特长");
            renderClassicSkills(resume.getSkills(), document);
        }

        if (ResumeHelper.isSectionEnabled(resume, "awards") && !ResumeHelper.isEmpty(resume.getAwards())) {
            addSectionTitle(document, "荣誉奖项");
            for (Award award : resume.getAwards()) {
                renderClassicAward(award, document);
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "selfEvaluation") && !ResumeHelper.isEmpty(resume.getSelfEvaluation())) {
            addSectionTitle(document, "自我评价");
            addNormalParagraph(document, resume.getSelfEvaluation(), CLASSIC_SECONDARY);
        }

        if (ResumeHelper.isSectionEnabled(resume, "certificates") && !ResumeHelper.isEmpty(resume.getCertificates())) {
            addSectionTitle(document, "证书资质");
            for (Certificate cert : resume.getCertificates()) {
                renderClassicCertificate(cert, document);
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "hobbies") && !ResumeHelper.isEmpty(resume.getHobbies())) {
            addSectionTitle(document, "兴趣爱好");
            addNormalParagraph(document, resume.getHobbies(), CLASSIC_SECONDARY);
        }

        if (ResumeHelper.isSectionEnabled(resume, "socialLinks") && resume.getSocialLinks() != null) {
            addSectionTitle(document, "社交链接");
            renderClassicSocialLinks(resume.getSocialLinks(), document);
        }
    }

    private void renderClassicBasicInfo(XWPFDocument document, ResumeDTO resume) {
        BasicInfo basic = resume.getBasicInfo();
        if (basic == null) return;

        StringBuilder sb = new StringBuilder();
        if (!ResumeHelper.isEmpty(basic.getGender())) sb.append(basic.getGender()).append(" | ");
        if (!ResumeHelper.isEmpty(basic.getAge())) sb.append(basic.getAge()).append("岁 | ");
        if (!ResumeHelper.isEmpty(basic.getCity())) sb.append(basic.getCity()).append(" | ");
        if (!ResumeHelper.isEmpty(basic.getPhone())) sb.append(basic.getPhone()).append(" | ");
        if (!ResumeHelper.isEmpty(basic.getEmail())) sb.append(basic.getEmail());

        if (sb.length() > 0) {
            addCenteredParagraph(document, sb.toString(), 10, CLASSIC_SECONDARY);
        }

        if (!ResumeHelper.isEmpty(basic.getTargetPosition())) {
            addCenteredParagraph(document, "求职意向：" + basic.getTargetPosition(), 10, CLASSIC_SECONDARY);
        }
    }

    private void renderClassicEducation(Education edu, XWPFDocument document) {
        String header = edu.getSchoolName() + " | " + ResumeHelper.getDegreeText(edu.getDegree()) + 
                        " | " + ResumeHelper.safeString(edu.getMajor());
        if (!ResumeHelper.isEmpty(edu.getStartDate())) {
            header += " | " + edu.getStartDate() + " - " + ResumeHelper.safeString(edu.getEndDate());
        }
        addBoldParagraph(document, header, 11, CLASSIC_PRIMARY);

        if (!ResumeHelper.isEmpty(edu.getGpa())) {
            addNormalParagraph(document, "GPA/排名：" + edu.getGpa(), 10, CLASSIC_SECONDARY);
        }
        if (!ResumeHelper.isEmpty(edu.getCourses())) {
            addNormalParagraph(document, "主修课程：" + edu.getCourses(), 10, CLASSIC_SECONDARY);
        }
        if (!ResumeHelper.isEmpty(edu.getAwards())) {
            addNormalParagraph(document, "获奖情况：" + edu.getAwards(), 10, CLASSIC_SECONDARY);
        }
    }

    private void renderClassicWorkExperience(WorkExperience work, XWPFDocument document) {
        String header = work.getCompanyName() + " | " + ResumeHelper.safeString(work.getPosition());
        if (!ResumeHelper.isEmpty(work.getStartDate())) {
            header += " | " + work.getStartDate() + " - " + ResumeHelper.safeString(work.getEndDate());
        }
        addBoldParagraph(document, header, 11, CLASSIC_PRIMARY);

        if (!ResumeHelper.isEmpty(work.getDescription())) {
            addNormalParagraph(document, "工作描述：" + work.getDescription(), 10, CLASSIC_SECONDARY);
        }
        if (!ResumeHelper.isEmpty(work.getAchievements())) {
            addNormalParagraph(document, "主要成就：" + work.getAchievements(), 10, CLASSIC_SECONDARY);
        }
    }

    private void renderClassicProject(ProjectExperience project, XWPFDocument document) {
        String header = project.getProjectName() + " | " + ResumeHelper.safeString(project.getRole());
        if (!ResumeHelper.isEmpty(project.getStartDate())) {
            header += " | " + project.getStartDate() + " - " + ResumeHelper.safeString(project.getEndDate());
        }
        addBoldParagraph(document, header, 11, CLASSIC_PRIMARY);

        if (!ResumeHelper.isEmpty(project.getTechStack())) {
            addNormalParagraph(document, "技术栈：" + project.getTechStack(), 10, CLASSIC_SECONDARY);
        }
        if (!ResumeHelper.isEmpty(project.getDescription())) {
            addNormalParagraph(document, "项目描述：" + project.getDescription(), 10, CLASSIC_SECONDARY);
        }
        if (!ResumeHelper.isEmpty(project.getResults())) {
            addNormalParagraph(document, "项目成果：" + project.getResults(), 10, CLASSIC_SECONDARY);
        }
    }

    private void renderClassicSkills(Skills skills, XWPFDocument document) {
        if (skills.getItems() != null) {
            for (SkillItem item : skills.getItems()) {
                addNormalParagraph(document, item.getName() + "（" + ResumeHelper.getSkillLevelText(item.getLevel()) + "）", 
                        10, CLASSIC_SECONDARY);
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
            addNormalParagraph(document, langSb.toString(), 10, CLASSIC_SECONDARY);
        }
    }

    private void renderClassicAward(Award award, XWPFDocument document) {
        String text = award.getAwardName();
        if (!ResumeHelper.isEmpty(award.getOrganization())) text += " | " + award.getOrganization();
        if (!ResumeHelper.isEmpty(award.getDate())) text += " | " + award.getDate();
        addNormalParagraph(document, text, 10, CLASSIC_SECONDARY);
    }

    private void renderClassicCertificate(Certificate cert, XWPFDocument document) {
        String text = cert.getCertName();
        if (!ResumeHelper.isEmpty(cert.getOrganization())) text += " | " + cert.getOrganization();
        if (!ResumeHelper.isEmpty(cert.getDate())) text += " | " + cert.getDate();
        addNormalParagraph(document, text, 10, CLASSIC_SECONDARY);
    }

    private void renderClassicSocialLinks(SocialLinks links, XWPFDocument document) {
        if (!ResumeHelper.isEmpty(links.getGithub())) {
            addNormalParagraph(document, "GitHub: " + links.getGithub(), 10, CLASSIC_SECONDARY);
        }
        if (!ResumeHelper.isEmpty(links.getLinkedin())) {
            addNormalParagraph(document, "LinkedIn: " + links.getLinkedin(), 10, CLASSIC_SECONDARY);
        }
        if (!ResumeHelper.isEmpty(links.getBlog())) {
            addNormalParagraph(document, "博客: " + links.getBlog(), 10, CLASSIC_SECONDARY);
        }
        if (!ResumeHelper.isEmpty(links.getJuejin())) {
            addNormalParagraph(document, "掘金: " + links.getJuejin(), 10, CLASSIC_SECONDARY);
        }
    }

    // ========== 现代模板 ==========
    private void renderModernTemplate(XWPFDocument document, ResumeDTO resume, BigInteger defaultFontSize) {
        // 姓名
        if (resume.getBasicInfo() != null && !ResumeHelper.isEmpty(resume.getBasicInfo().getName())) {
            addHeading(document, resume.getBasicInfo().getName(), 22, MODERN_PRIMARY, true);
        }

        // 左侧栏信息（用表格模拟）
        if (resume.getBasicInfo() != null) {
            BasicInfo basic = resume.getBasicInfo();
            if (!ResumeHelper.isEmpty(basic.getPhone())) {
                addNormalParagraph(document, "📱 " + basic.getPhone(), 10, MODERN_PRIMARY);
            }
            if (!ResumeHelper.isEmpty(basic.getEmail())) {
                addNormalParagraph(document, "✉ " + basic.getEmail(), 10, MODERN_PRIMARY);
            }
            if (!ResumeHelper.isEmpty(basic.getCity())) {
                addNormalParagraph(document, "📍 " + basic.getCity(), 10, MODERN_PRIMARY);
            }
            if (!ResumeHelper.isEmpty(basic.getTargetPosition())) {
                addNormalParagraph(document, "求职意向: " + basic.getTargetPosition(), 10, MODERN_PRIMARY);
            }
        }

        addHorizontalLine(document);

        if (ResumeHelper.isSectionEnabled(resume, "skills") && resume.getSkills() != null) {
            addSectionTitle(document, "技能特长");
            renderModernSkills(resume.getSkills(), document);
        }

        if (ResumeHelper.isSectionEnabled(resume, "education") && !ResumeHelper.isEmpty(resume.getEducations())) {
            addSectionTitle(document, "教育经历");
            for (Education edu : resume.getEducations()) {
                renderModernEducation(edu, document);
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "work") && !ResumeHelper.isEmpty(resume.getWorkExperiences())) {
            addSectionTitle(document, "工作经历");
            for (WorkExperience work : resume.getWorkExperiences()) {
                renderModernWorkExperience(work, document);
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "project") && !ResumeHelper.isEmpty(resume.getProjectExperiences())) {
            addSectionTitle(document, "项目经历");
            for (ProjectExperience project : resume.getProjectExperiences()) {
                renderModernProject(project, document);
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "awards") && !ResumeHelper.isEmpty(resume.getAwards())) {
            addSectionTitle(document, "荣誉奖项");
            for (Award award : resume.getAwards()) {
                renderModernAward(award, document);
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "selfEvaluation") && !ResumeHelper.isEmpty(resume.getSelfEvaluation())) {
            addSectionTitle(document, "自我评价");
            addNormalParagraph(document, resume.getSelfEvaluation(), 10, CLASSIC_SECONDARY);
        }

        if (ResumeHelper.isSectionEnabled(resume, "certificates") && !ResumeHelper.isEmpty(resume.getCertificates())) {
            addSectionTitle(document, "证书资质");
            for (Certificate cert : resume.getCertificates()) {
                renderModernCertificate(cert, document);
            }
        }
    }

    private void renderModernEducation(Education edu, XWPFDocument document) {
        String header = edu.getSchoolName() + " | " + ResumeHelper.getDegreeText(edu.getDegree()) + 
                        " | " + ResumeHelper.safeString(edu.getMajor());
        if (!ResumeHelper.isEmpty(edu.getStartDate())) {
            header += " | " + edu.getStartDate() + " - " + ResumeHelper.safeString(edu.getEndDate());
        }
        addBoldParagraph(document, header, 11, MODERN_PRIMARY);
        if (!ResumeHelper.isEmpty(edu.getGpa())) {
            addNormalParagraph(document, "GPA/排名: " + edu.getGpa(), 10, CLASSIC_SECONDARY);
        }
    }

    private void renderModernWorkExperience(WorkExperience work, XWPFDocument document) {
        String header = work.getCompanyName() + " | " + ResumeHelper.safeString(work.getPosition());
        if (!ResumeHelper.isEmpty(work.getStartDate())) {
            header += " | " + work.getStartDate() + " - " + ResumeHelper.safeString(work.getEndDate());
        }
        addBoldParagraph(document, header, 11, MODERN_PRIMARY);
        if (!ResumeHelper.isEmpty(work.getDescription())) {
            addNormalParagraph(document, work.getDescription(), 10, CLASSIC_SECONDARY);
        }
        if (!ResumeHelper.isEmpty(work.getAchievements())) {
            addNormalParagraph(document, "成就: " + work.getAchievements(), 10, CLASSIC_SECONDARY);
        }
    }

    private void renderModernProject(ProjectExperience project, XWPFDocument document) {
        String header = project.getProjectName() + " | " + ResumeHelper.safeString(project.getRole());
        if (!ResumeHelper.isEmpty(project.getStartDate())) {
            header += " | " + project.getStartDate() + " - " + ResumeHelper.safeString(project.getEndDate());
        }
        addBoldParagraph(document, header, 11, MODERN_PRIMARY);
        if (!ResumeHelper.isEmpty(project.getTechStack())) {
            addNormalParagraph(document, "技术栈: " + project.getTechStack(), 10, CLASSIC_SECONDARY);
        }
        if (!ResumeHelper.isEmpty(project.getDescription())) {
            addNormalParagraph(document, project.getDescription(), 10, CLASSIC_SECONDARY);
        }
        if (!ResumeHelper.isEmpty(project.getResults())) {
            addNormalParagraph(document, "成果: " + project.getResults(), 10, CLASSIC_SECONDARY);
        }
    }

    private void renderModernSkills(Skills skills, XWPFDocument document) {
        if (skills.getItems() != null) {
            for (SkillItem item : skills.getItems()) {
                addNormalParagraph(document, "• " + item.getName() + " " + ResumeHelper.getSkillLevelText(item.getLevel()), 
                        10, MODERN_PRIMARY);
            }
        }
        if (skills.getLanguages() != null) {
            for (LanguageSkill lang : skills.getLanguages()) {
                addNormalParagraph(document, "• " + lang.getLanguage() + ": " + lang.getLevel(), 10, MODERN_PRIMARY);
            }
        }
    }

    private void renderModernAward(Award award, XWPFDocument document) {
        String text = award.getAwardName();
        if (!ResumeHelper.isEmpty(award.getDate())) text += " | " + award.getDate();
        addNormalParagraph(document, text, 10, CLASSIC_SECONDARY);
    }

    private void renderModernCertificate(Certificate cert, XWPFDocument document) {
        String text = cert.getCertName();
        if (!ResumeHelper.isEmpty(cert.getOrganization())) text += " | " + cert.getOrganization();
        if (!ResumeHelper.isEmpty(cert.getDate())) text += " | " + cert.getDate();
        addNormalParagraph(document, text, 10, CLASSIC_SECONDARY);
    }

    // ========== 简约模板 ==========
    private void renderMinimalTemplate(XWPFDocument document, ResumeDTO resume, BigInteger defaultFontSize) {
        // 姓名
        if (resume.getBasicInfo() != null && !ResumeHelper.isEmpty(resume.getBasicInfo().getName())) {
            addCenteredHeading(document, resume.getBasicInfo().getName(), 28, MINIMAL_PRIMARY, true);
        }

        // 联系信息
        if (resume.getBasicInfo() != null) {
            BasicInfo basic = resume.getBasicInfo();
            StringBuilder contact = new StringBuilder();
            if (!ResumeHelper.isEmpty(basic.getCity())) contact.append(basic.getCity()).append("  ·  ");
            if (!ResumeHelper.isEmpty(basic.getPhone())) contact.append(basic.getPhone()).append("  ·  ");
            if (!ResumeHelper.isEmpty(basic.getEmail())) contact.append(basic.getEmail());
            if (contact.length() > 0) {
                addCenteredParagraph(document, contact.toString(), 11, CLASSIC_SECONDARY);
            }
            if (!ResumeHelper.isEmpty(basic.getTargetPosition())) {
                addCenteredParagraph(document, basic.getTargetPosition(), 11, MODERN_PRIMARY);
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "education") && !ResumeHelper.isEmpty(resume.getEducations())) {
            addMinimalSectionTitle(document, "Education");
            for (Education edu : resume.getEducations()) {
                renderMinimalEducation(edu, document);
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "work") && !ResumeHelper.isEmpty(resume.getWorkExperiences())) {
            addMinimalSectionTitle(document, "Experience");
            for (WorkExperience work : resume.getWorkExperiences()) {
                renderMinimalWorkExperience(work, document);
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "project") && !ResumeHelper.isEmpty(resume.getProjectExperiences())) {
            addMinimalSectionTitle(document, "Projects");
            for (ProjectExperience project : resume.getProjectExperiences()) {
                renderMinimalProject(project, document);
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "skills") && resume.getSkills() != null) {
            addMinimalSectionTitle(document, "Skills");
            renderMinimalSkills(resume.getSkills(), document);
        }

        if (ResumeHelper.isSectionEnabled(resume, "awards") && !ResumeHelper.isEmpty(resume.getAwards())) {
            addMinimalSectionTitle(document, "Awards");
            for (Award award : resume.getAwards()) {
                renderMinimalAward(award, document);
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "selfEvaluation") && !ResumeHelper.isEmpty(resume.getSelfEvaluation())) {
            addMinimalSectionTitle(document, "About Me");
            addNormalParagraph(document, resume.getSelfEvaluation(), 11, CLASSIC_SECONDARY);
        }

        if (ResumeHelper.isSectionEnabled(resume, "certificates") && !ResumeHelper.isEmpty(resume.getCertificates())) {
            addMinimalSectionTitle(document, "Certifications");
            for (Certificate cert : resume.getCertificates()) {
                renderMinimalCertificate(cert, document);
            }
        }

        if (ResumeHelper.isSectionEnabled(resume, "hobbies") && !ResumeHelper.isEmpty(resume.getHobbies())) {
            addMinimalSectionTitle(document, "Interests");
            addNormalParagraph(document, resume.getHobbies(), 11, CLASSIC_SECONDARY);
        }
    }

    private void renderMinimalEducation(Education edu, XWPFDocument document) {
        String header = edu.getSchoolName() + "  ·  " + ResumeHelper.getDegreeText(edu.getDegree());
        if (!ResumeHelper.isEmpty(edu.getStartDate())) {
            header += "  ·  " + edu.getStartDate() + " - " + ResumeHelper.safeString(edu.getEndDate());
        }
        addBoldParagraph(document, header, 11, MINIMAL_PRIMARY);
        addNormalParagraph(document, ResumeHelper.safeString(edu.getMajor()), 10, CLASSIC_SECONDARY);
    }

    private void renderMinimalWorkExperience(WorkExperience work, XWPFDocument document) {
        String header = ResumeHelper.safeString(work.getPosition()) + "  ·  " + work.getCompanyName();
        if (!ResumeHelper.isEmpty(work.getStartDate())) {
            header += "  ·  " + work.getStartDate() + " - " + ResumeHelper.safeString(work.getEndDate());
        }
        addBoldParagraph(document, header, 11, MINIMAL_PRIMARY);
        if (!ResumeHelper.isEmpty(work.getDescription())) {
            addNormalParagraph(document, work.getDescription(), 10, CLASSIC_SECONDARY);
        }
        if (!ResumeHelper.isEmpty(work.getAchievements())) {
            addNormalParagraph(document, work.getAchievements(), 10, CLASSIC_SECONDARY);
        }
    }

    private void renderMinimalProject(ProjectExperience project, XWPFDocument document) {
        String header = project.getProjectName();
        if (!ResumeHelper.isEmpty(project.getRole())) header += "  ·  " + project.getRole();
        if (!ResumeHelper.isEmpty(project.getStartDate())) {
            header += "  ·  " + project.getStartDate() + " - " + ResumeHelper.safeString(project.getEndDate());
        }
        addBoldParagraph(document, header, 11, MINIMAL_PRIMARY);
        if (!ResumeHelper.isEmpty(project.getTechStack())) {
            addNormalParagraph(document, project.getTechStack(), 10, MODERN_PRIMARY);
        }
        if (!ResumeHelper.isEmpty(project.getDescription())) {
            addNormalParagraph(document, project.getDescription(), 10, CLASSIC_SECONDARY);
        }
    }

    private void renderMinimalSkills(Skills skills, XWPFDocument document) {
        if (skills.getItems() != null) {
            StringBuilder skillsText = new StringBuilder();
            for (SkillItem item : skills.getItems()) {
                if (skillsText.length() > 0) skillsText.append("  ·  ");
                skillsText.append(item.getName());
            }
            if (skillsText.length() > 0) {
                addNormalParagraph(document, skillsText.toString(), 11, CLASSIC_SECONDARY);
            }
        }
        if (skills.getLanguages() != null) {
            StringBuilder langText = new StringBuilder();
            for (LanguageSkill lang : skills.getLanguages()) {
                if (langText.length() > 0) langText.append("  ·  ");
                langText.append(lang.getLanguage()).append(": ").append(lang.getLevel());
            }
            if (langText.length() > 0) {
                addNormalParagraph(document, langText.toString(), 10, CLASSIC_SECONDARY);
            }
        }
    }

    private void renderMinimalAward(Award award, XWPFDocument document) {
        String text = award.getAwardName();
        if (!ResumeHelper.isEmpty(award.getDate())) text += "  ·  " + award.getDate();
        if (!ResumeHelper.isEmpty(award.getOrganization())) text += "  ·  " + award.getOrganization();
        addNormalParagraph(document, text, 11, CLASSIC_SECONDARY);
    }

    private void renderMinimalCertificate(Certificate cert, XWPFDocument document) {
        String text = cert.getCertName();
        if (!ResumeHelper.isEmpty(cert.getDate())) text += "  ·  " + cert.getDate();
        if (!ResumeHelper.isEmpty(cert.getOrganization())) text += "  ·  " + cert.getOrganization();
        addNormalParagraph(document, text, 11, CLASSIC_SECONDARY);
    }

    // ========== 辅助方法 ==========
    
    private void addHeading(XWPFDocument document, String text, int fontSize, String color, boolean centered) {
        XWPFParagraph paragraph = document.createParagraph();
        if (centered) {
            paragraph.setAlignment(ParagraphAlignment.CENTER);
        }
        XWPFRun run = paragraph.createRun();
        run.setText(text);
        run.setFontSize(fontSize);
        run.setColor(color);
        run.setBold(true);
    }

    private void addCenteredHeading(XWPFDocument document, String text, int fontSize, String color, boolean bold) {
        XWPFParagraph paragraph = document.createParagraph();
        paragraph.setAlignment(ParagraphAlignment.CENTER);
        XWPFRun run = paragraph.createRun();
        run.setText(text);
        run.setFontSize(fontSize);
        run.setColor(color);
        run.setBold(bold);
    }

    private void addCenteredParagraph(XWPFDocument document, String text, int fontSize, String color) {
        XWPFParagraph paragraph = document.createParagraph();
        paragraph.setAlignment(ParagraphAlignment.CENTER);
        XWPFRun run = paragraph.createRun();
        run.setText(text);
        run.setFontSize(fontSize);
        run.setColor(color);
    }

    private void addSectionTitle(XWPFDocument document, String title) {
        XWPFParagraph paragraph = document.createParagraph();
        paragraph.setSpacingBefore(200);
        paragraph.setSpacingAfter(100);
        XWPFRun run = paragraph.createRun();
        run.setText(title);
        run.setFontSize(14);
        run.setBold(true);
    }

    private void addMinimalSectionTitle(XWPFDocument document, String title) {
        XWPFParagraph paragraph = document.createParagraph();
        paragraph.setSpacingBefore(300);
        paragraph.setSpacingAfter(150);
        XWPFRun run = paragraph.createRun();
        run.setText(title);
        run.setFontSize(14);
        run.setBold(true);
    }

    private void addBoldParagraph(XWPFDocument document, String text, int fontSize, String color) {
        XWPFParagraph paragraph = document.createParagraph();
        XWPFRun run = paragraph.createRun();
        run.setText(text);
        run.setFontSize(fontSize);
        run.setColor(color);
        run.setBold(true);
    }

    private void addNormalParagraph(XWPFDocument document, String text, int fontSize, String color) {
        XWPFParagraph paragraph = document.createParagraph();
        XWPFRun run = paragraph.createRun();
        run.setText(text);
        run.setFontSize(fontSize);
        run.setColor(color);
    }

    private void addHorizontalLine(XWPFDocument document) {
        XWPFParagraph paragraph = document.createParagraph();
        XWPFRun run = paragraph.createRun();
        run.setText("");
        paragraph.setBorderBottom(Borders.SINGLE);
    }
}
