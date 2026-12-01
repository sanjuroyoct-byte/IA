package com.example.data.curriculum

import com.example.domain.model.QuestionItem
import com.example.domain.model.QuestionType
import com.example.domain.model.Subject

object CmAndFmtQuestions {

    private fun q(
        id: String,
        subject: Subject,
        chapter: String,
        type: QuestionType,
        title: String,
        mins: Int,
        highYield: Boolean = false
    ) = QuestionItem(
        id = id,
        subject = subject,
        chapter = chapter,
        type = type,
        title = title,
        estimatedMinutes = mins,
        isHighYield = highYield
    )

    val communityMedicine: List<QuestionItem> = listOf(
        // Concept of Health & Disease
        q("cm_hd_1", Subject.CM, "Concept of Health & Disease", QuestionType.LAQ, "Natural history of disease with diagram & example", 40, highYield = true),
        q("cm_hd_2", Subject.CM, "Concept of Health & Disease", QuestionType.LAQ, "Levels of prevention & modes of intervention with examples", 45, highYield = true),
        q("cm_hd_3", Subject.CM, "Concept of Health & Disease", QuestionType.LAQ, "Define health, changing concepts & dimensions of health", 35),
        q("cm_hd_4", Subject.CM, "Concept of Health & Disease", QuestionType.LAQ, "Indicators of health & PQLI", 35),
        q("cm_hd_5", Subject.CM, "Concept of Health & Disease", QuestionType.SAQ, "DALY & PQLI", 20, highYield = true),
        q("cm_hd_6", Subject.CM, "Concept of Health & Disease", QuestionType.SAQ, "HDI", 15),
        q("cm_hd_7", Subject.CM, "Concept of Health & Disease", QuestionType.SAQ, "Reservoir & sources of infection", 20),
        q("cm_hd_8", Subject.CM, "Concept of Health & Disease", QuestionType.SAQ, "Iceberg phenomenon", 15, highYield = true),
        q("cm_hd_9", Subject.CM, "Concept of Health & Disease", QuestionType.SAQ, "Standard of living", 15),
        q("cm_hd_10", Subject.CM, "Concept of Health & Disease", QuestionType.SAQ, "Socioeconomic classification", 20),
        q("cm_hd_11", Subject.CM, "Concept of Health & Disease", QuestionType.SAQ, "Determinants of health", 20),
        q("cm_hd_12", Subject.CM, "Concept of Health & Disease", QuestionType.SAQ, "Impairment, disability & handicap", 20, highYield = true),
        q("cm_hd_13", Subject.CM, "Concept of Health & Disease", QuestionType.SAQ, "Multifactorial causation", 15),
        q("cm_hd_14", Subject.CM, "Concept of Health & Disease", QuestionType.SAQ, "Ecology of health", 15),
        q("cm_hd_15", Subject.CM, "Concept of Health & Disease", QuestionType.SAQ, "Rehabilitation types", 15),
        q("cm_hd_16", Subject.CM, "Concept of Health & Disease", QuestionType.SAQ, "Web of causation", 15),
        q("cm_hd_17", Subject.CM, "Concept of Health & Disease", QuestionType.SAQ, "Sentinel surveillance", 20),
        q("cm_hd_18", Subject.CM, "Concept of Health & Disease", QuestionType.SAQ, "Concept of essential medicine", 15),

        // Epidemiology
        q("cm_ep_1", Subject.CM, "Epidemiology", QuestionType.LAQ, "Define epidemiology, classify studies, Case-Control & Cohort study (steps, advantages, disadvantages, examples)", 50, highYield = true),
        q("cm_ep_2", Subject.CM, "Epidemiology", QuestionType.LAQ, "Define epidemic, endemic, pandemic, sporadic & steps in investigation of an epidemic", 45, highYield = true),
        q("cm_ep_3", Subject.CM, "Epidemiology", QuestionType.LAQ, "Types & steps of RCT", 40, highYield = true),
        q("cm_ep_4", Subject.CM, "Epidemiology", QuestionType.LAQ, "Modes of transmission & preventive measures", 35),
        q("cm_ep_5", Subject.CM, "Epidemiology", QuestionType.SAQ, "Randomisation", 15),
        q("cm_ep_6", Subject.CM, "Epidemiology", QuestionType.SAQ, "Berksonian bias", 15),
        q("cm_ep_7", Subject.CM, "Epidemiology", QuestionType.SAQ, "Case-control vs Cohort", 25, highYield = true),
        q("cm_ep_8", Subject.CM, "Epidemiology", QuestionType.SAQ, "Quarantine vs Isolation", 15, highYield = true),
        q("cm_ep_9", Subject.CM, "Epidemiology", QuestionType.SAQ, "Cold chain", 25, highYield = true),
        q("cm_ep_10", Subject.CM, "Epidemiology", QuestionType.SAQ, "Open vial policy & NIS", 25, highYield = true),
        q("cm_ep_11", Subject.CM, "Epidemiology", QuestionType.SAQ, "Bias", 20),
        q("cm_ep_12", Subject.CM, "Epidemiology", QuestionType.SAQ, "Rate, ratio & proportion", 15),
        q("cm_ep_13", Subject.CM, "Epidemiology", QuestionType.SAQ, "Incidence vs Prevalence", 20, highYield = true),
        q("cm_ep_14", Subject.CM, "Epidemiology", QuestionType.SAQ, "Live vs Killed vaccines", 20),
        q("cm_ep_15", Subject.CM, "Epidemiology", QuestionType.SAQ, "Secondary attack rate", 15),
        q("cm_ep_16", Subject.CM, "Epidemiology", QuestionType.SAQ, "Spot map", 15),
        q("cm_ep_17", Subject.CM, "Epidemiology", QuestionType.SAQ, "AEFI", 20),
        q("cm_ep_18", Subject.CM, "Epidemiology", QuestionType.SAQ, "Herd immunity & VVM", 20, highYield = true),

        // Screening
        q("cm_sc_1", Subject.CM, "Screening", QuestionType.LAQ, "Define screening, criteria for disease & screening test, measures to evaluate screening test", 45, highYield = true),
        q("cm_sc_2", Subject.CM, "Screening", QuestionType.SAQ, "Screening vs Diagnostic test", 20, highYield = true),
        q("cm_sc_3", Subject.CM, "Screening", QuestionType.SAQ, "Lead time", 15),
        q("cm_sc_4", Subject.CM, "Screening", QuestionType.SAQ, "Specificity & Sensitivity", 25, highYield = true),

        // Biostatistics
        q("cm_bs_1", Subject.CM, "Biostatistics", QuestionType.SAQ, "Measures of dispersion", 20),
        q("cm_bs_2", Subject.CM, "Biostatistics", QuestionType.SAQ, "Measures of central tendency", 20),
        q("cm_bs_3", Subject.CM, "Biostatistics", QuestionType.SAQ, "Normal distribution curve", 25, highYield = true),
        q("cm_bs_4", Subject.CM, "Biostatistics", QuestionType.SAQ, "Sampling methods & errors", 25, highYield = true),
        q("cm_bs_5", Subject.CM, "Biostatistics", QuestionType.SAQ, "Bar chart, pie chart, spot map, histogram, Chi-square test", 30),
        q("cm_bs_6", Subject.CM, "Biostatistics", QuestionType.SAQ, "Census", 15),
        q("cm_bs_7", Subject.CM, "Biostatistics", QuestionType.SAQ, "SRS & CRS", 20),
        q("cm_bs_8", Subject.CM, "Biostatistics", QuestionType.SAQ, "Correlation & regression", 20),

        // Environment & Nutrition
        q("cm_en_1", Subject.CM, "Environment & Nutrition", QuestionType.LAQ, "Safe & wholesome water, large-scale & household water purification, microbiological indicators", 45, highYield = true),
        q("cm_en_2", Subject.CM, "Environment & Nutrition", QuestionType.LAQ, "Air pollution causes, effects & control", 35),
        q("cm_en_3", Subject.CM, "Environment & Nutrition", QuestionType.LAQ, "PEM classification, causes, clinical features & prevention", 40, highYield = true),
        q("cm_en_4", Subject.CM, "Environment & Nutrition", QuestionType.LAQ, "Nutritional anaemia & Anaemia Mukt Bharat", 40, highYield = true),
        q("cm_en_5", Subject.CM, "Environment & Nutrition", QuestionType.SAQ, "Slow vs Rapid sand filter", 25, highYield = true),
        q("cm_en_6", Subject.CM, "Environment & Nutrition", QuestionType.SAQ, "Oxidation pond", 15),
        q("cm_en_7", Subject.CM, "Environment & Nutrition", QuestionType.SAQ, "Break-point chlorination", 20, highYield = true),
        q("cm_en_8", Subject.CM, "Environment & Nutrition", QuestionType.SAQ, "Solid waste disposal", 20),
        q("cm_en_9", Subject.CM, "Environment & Nutrition", QuestionType.SAQ, "IVCM", 20),
        q("cm_en_10", Subject.CM, "Environment & Nutrition", QuestionType.SAQ, "Sanitary latrine (RCA) & Septic tank", 25),
        q("cm_en_11", Subject.CM, "Environment & Nutrition", QuestionType.SAQ, "Horrocks test", 15),
        q("cm_en_12", Subject.CM, "Environment & Nutrition", QuestionType.SAQ, "Midday meal program", 20),
        q("cm_en_13", Subject.CM, "Environment & Nutrition", QuestionType.SAQ, "Fluorosis", 20),
        q("cm_en_14", Subject.CM, "Environment & Nutrition", QuestionType.SAQ, "Xerophthalmia", 20, highYield = true),
        q("cm_en_15", Subject.CM, "Environment & Nutrition", QuestionType.SAQ, "IDD", 20),
        q("cm_en_16", Subject.CM, "Environment & Nutrition", QuestionType.SAQ, "Neurolathyrism", 15),
        q("cm_en_17", Subject.CM, "Environment & Nutrition", QuestionType.SAQ, "Food fortification", 15),
        q("cm_en_18", Subject.CM, "Environment & Nutrition", QuestionType.SAQ, "Kwashiorkor vs Marasmus", 20, highYield = true)
    )

    val forensicMedicine: List<QuestionItem> = listOf(
        // Introduction & Legal Procedures
        q("fmt_il_1", Subject.FMT, "Introduction & Legal Procedures", QuestionType.LAQ, "Define inquest, Police inquest (174 CrPC), Magistrate inquest (176 CrPC), other inquests", 40, highYield = true),
        q("fmt_il_2", Subject.FMT, "Introduction & Legal Procedures", QuestionType.SAQ, "Dying declaration vs Dying deposition", 20, highYield = true),
        q("fmt_il_3", Subject.FMT, "Introduction & Legal Procedures", QuestionType.SAQ, "Summons & conduct money", 15),
        q("fmt_il_4", Subject.FMT, "Introduction & Legal Procedures", QuestionType.SAQ, "Recording evidence in court", 20),
        q("fmt_il_5", Subject.FMT, "Introduction & Legal Procedures", QuestionType.SAQ, "Witness & hostile witness", 20),
        q("fmt_il_6", Subject.FMT, "Introduction & Legal Procedures", QuestionType.SAQ, "Perjury & leading questions", 15),

        // Medical Law & Ethics
        q("fmt_me_1", Subject.FMT, "Medical Law & Ethics", QuestionType.SAQ, "Professional misconduct", 25, highYield = true),
        q("fmt_me_2", Subject.FMT, "Medical Law & Ethics", QuestionType.SAQ, "Euthanasia", 20),
        q("fmt_me_3", Subject.FMT, "Medical Law & Ethics", QuestionType.SAQ, "Privileged communication", 20, highYield = true),
        q("fmt_me_4", Subject.FMT, "Medical Law & Ethics", QuestionType.SAQ, "Medical negligence (types & examples)", 25, highYield = true),
        q("fmt_me_5", Subject.FMT, "Medical Law & Ethics", QuestionType.SAQ, "Dichotomy, penal eraser, Res ipsa loquitur, therapeutic misadventure, doctrine of respondeat superior", 30, highYield = true),
        q("fmt_me_6", Subject.FMT, "Medical Law & Ethics", QuestionType.SAQ, "Informed consent", 20, highYield = true),

        // Identification
        q("fmt_id_1", Subject.FMT, "Identification", QuestionType.SAQ, "Corpus delicti", 15),
        q("fmt_id_2", Subject.FMT, "Identification", QuestionType.SAQ, "MLI of age", 20, highYield = true),
        q("fmt_id_3", Subject.FMT, "Identification", QuestionType.SAQ, "Hermaphroditism", 20),
        q("fmt_id_4", Subject.FMT, "Identification", QuestionType.SAQ, "Eruption of permanent teeth & mixed dentition", 25),
        q("fmt_id_5", Subject.FMT, "Identification", QuestionType.SAQ, "Gustafson's method (APSRTC)", 20, highYield = true),
        q("fmt_id_6", Subject.FMT, "Identification", QuestionType.SAQ, "Tattoo marks", 15),
        q("fmt_id_7", Subject.FMT, "Identification", QuestionType.SAQ, "Dactylography & poroscopy", 20, highYield = true),
        q("fmt_id_8", Subject.FMT, "Identification", QuestionType.SAQ, "Cephalic index", 15),
        q("fmt_id_9", Subject.FMT, "Identification", QuestionType.SAQ, "DNA profiling", 20),

        // Death & PM Changes (including THOTA 1994)
        q("fmt_dp_1", Subject.FMT, "Death & PM Changes", QuestionType.LAQ, "Immediate, early & late changes after death", 45, highYield = true),
        q("fmt_dp_2", Subject.FMT, "Death & PM Changes", QuestionType.SAQ, "Define death (Sec 46 IPC) & types", 15),
        q("fmt_dp_3", Subject.FMT, "Death & PM Changes", QuestionType.SAQ, "Suspended animation, tripod of life, sudden death, syncope, tache noire", 25),
        q("fmt_dp_4", Subject.FMT, "Death & PM Changes", QuestionType.SAQ, "Brain death & THOTA 1994", 25, highYield = true),
        q("fmt_dp_5", Subject.FMT, "Death & PM Changes", QuestionType.SAQ, "MCCD", 20),
        q("fmt_dp_6", Subject.FMT, "Death & PM Changes", QuestionType.SAQ, "Algor mortis, Livor mortis, Rigor mortis (Nysten's rule)", 30, highYield = true),
        q("fmt_dp_7", Subject.FMT, "Death & PM Changes", QuestionType.SAQ, "Putrefaction, Mummification, Adipocere", 25, highYield = true),
        q("fmt_dp_8", Subject.FMT, "Death & PM Changes", QuestionType.SAQ, "Cadaveric spasm vs Rigor mortis", 20, highYield = true),

        // ML Autopsy
        q("fmt_au_1", Subject.FMT, "ML Autopsy", QuestionType.SAQ, "Autopsy incisions & techniques", 25, highYield = true),
        q("fmt_au_2", Subject.FMT, "ML Autopsy", QuestionType.SAQ, "Exhumation", 20),
        q("fmt_au_3", Subject.FMT, "ML Autopsy", QuestionType.SAQ, "Psychological, negative, obscure & virtual autopsy", 25),
        q("fmt_au_4", Subject.FMT, "ML Autopsy", QuestionType.SAQ, "PM artefacts", 20),
        q("fmt_au_5", Subject.FMT, "ML Autopsy", QuestionType.SAQ, "Viscera preservation", 25, highYield = true),

        // Mechanical & Firearm Injuries
        q("fmt_mi_1", Subject.FMT, "Mechanical & Firearm Injuries", QuestionType.LAQ, "Define injury (IPC 44), classify mechanical injuries, Abrasions (mechanism, types, MLI)", 40, highYield = true),
        q("fmt_mi_2", Subject.FMT, "Mechanical & Firearm Injuries", QuestionType.LAQ, "Stab injury, Contusion (types, ageing of bruise), Lacerations", 45, highYield = true),
        q("fmt_mi_3", Subject.FMT, "Mechanical & Firearm Injuries", QuestionType.LAQ, "Chop wound vs lacerated wound", 30),
        q("fmt_mi_4", Subject.FMT, "Mechanical & Firearm Injuries", QuestionType.LAQ, "Suicidal vs Homicidal cut throat", 35, highYield = true),
        q("fmt_mi_5", Subject.FMT, "Mechanical & Firearm Injuries", QuestionType.LAQ, "Classify firearms, shotgun entry wound at different ranges, Entry vs Exit bullet wound", 50, highYield = true),
        q("fmt_mi_6", Subject.FMT, "Mechanical & Firearm Injuries", QuestionType.SAQ, "Split laceration, fabricated wounds, defence wounds, hesitation cuts, patterned bruise", 30, highYield = true),
        q("fmt_mi_7", Subject.FMT, "Mechanical & Firearm Injuries", QuestionType.SAQ, "Ricochet, tandem & dum-dum bullet", 20),
        q("fmt_mi_8", Subject.FMT, "Mechanical & Firearm Injuries", QuestionType.SAQ, "Choking of firearm", 15),
        q("fmt_mi_9", Subject.FMT, "Mechanical & Firearm Injuries", QuestionType.SAQ, "Abrasion collar", 15, highYield = true),
        q("fmt_mi_10", Subject.FMT, "Mechanical & Firearm Injuries", QuestionType.SAQ, "Antemortem vs Postmortem wound", 20, highYield = true),
        q("fmt_mi_11", Subject.FMT, "Mechanical & Firearm Injuries", QuestionType.SAQ, "Grievous hurt (IPC 320)", 25, highYield = true),

        // Sexual Jurisprudence
        q("fmt_sj_1", Subject.FMT, "Sexual Jurisprudence", QuestionType.LAQ, "Define & classify abortion, criminal abortion (methods, diagnosis, complications, legal sections)", 45, highYield = true),
        q("fmt_sj_2", Subject.FMT, "Sexual Jurisprudence", QuestionType.LAQ, "Define rape (Sec 375), classify sexual offences, examination of rape victim", 45, highYield = true),
        q("fmt_sj_3", Subject.FMT, "Sexual Jurisprudence", QuestionType.LAQ, "Sodomy examination & legal points", 35),
        q("fmt_sj_4", Subject.FMT, "Sexual Jurisprudence", QuestionType.SAQ, "Signs of pregnancy", 20),
        q("fmt_sj_5", Subject.FMT, "Sexual Jurisprudence", QuestionType.SAQ, "Defloration & virginity (true vs false virgin)", 20),
        q("fmt_sj_6", Subject.FMT, "Sexual Jurisprudence", QuestionType.SAQ, "Signs of recent delivery", 20),
        q("fmt_sj_7", Subject.FMT, "Sexual Jurisprudence", QuestionType.SAQ, "Hymen types & MLI", 20),
        q("fmt_sj_8", Subject.FMT, "Sexual Jurisprudence", QuestionType.SAQ, "Abortion stick", 15),
        q("fmt_sj_9", Subject.FMT, "Sexual Jurisprudence", QuestionType.SAQ, "MTP Act 2021 rules", 25, highYield = true),
        q("fmt_sj_10", Subject.FMT, "Sexual Jurisprudence", QuestionType.SAQ, "POCSO Act 2012", 20, highYield = true),
        q("fmt_sj_11", Subject.FMT, "Sexual Jurisprudence", QuestionType.SAQ, "Infanticide & Hydrostatic test", 25, highYield = true),
        q("fmt_sj_12", Subject.FMT, "Sexual Jurisprudence", QuestionType.SAQ, "Live birth vs Still birth", 20),

        // FMT Practicals
        q("fmt_pr_1", Subject.FMT, "FMT Practicals", QuestionType.PRAC, "Grand viva (till 2026-12-18)", 35),
        q("fmt_pr_2", Subject.FMT, "FMT Practicals", QuestionType.PRAC, "Spotters", 25),
        q("fmt_pr_3", Subject.FMT, "FMT Practicals", QuestionType.PRAC, "Age examination from X-rays", 30, highYield = true),
        q("fmt_pr_4", Subject.FMT, "FMT Practicals", QuestionType.PRAC, "MCCD (Practical Certification)", 20)
    )
}
