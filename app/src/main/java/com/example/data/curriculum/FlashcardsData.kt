package com.example.data.curriculum

import com.example.domain.model.FlashcardItem
import com.example.domain.model.Subject

object FlashcardsData {

    val allFlashcards: List<FlashcardItem> = listOf(
        // COMMUNITY MEDICINE (All Chapters)
        FlashcardItem(
            id = "fc_cm_1",
            subject = Subject.CM,
            chapter = "Concept of Health & Disease",
            frontTitle = "Levels of Prevention & Interventions",
            frontCue = "4 levels from Primordial to Tertiary — match each mode quickly",
            backPoints = listOf(
                "Primordial: Prevent emergence of risk factors (school health education against smoking).",
                "Primary: Before disease starts -> Health Promotion + Specific Protection (vaccines, seatbelts).",
                "Secondary: Early diagnosis & prompt treatment (screening, Pap smear, DOTS).",
                "Tertiary: Disability limitation + Rehabilitation (physiotherapy, prosthetics)."
            ),
            keyWords = listOf("Primordial", "Specific Protection", "Early Diagnosis", "Disability Limitation"),
            diagramCue = "Timeline: Risk free -> Risk present -> Subclinical -> Clinical -> Sequelae",
            estimatedMinutes = 3
        ),
        FlashcardItem(
            id = "fc_cm_2",
            subject = Subject.CM,
            chapter = "Concept of Health & Disease",
            frontTitle = "Iceberg Phenomenon & DALY vs PQLI",
            frontCue = "What stays hidden below water & how health indicators differ",
            backPoints = listOf(
                "Floating tip = Diagnosed clinical cases seen by doctors.",
                "Submerged mass = Undiagnosed, subclinical, latent, carrier cases (rabies/measles have no submerged part).",
                "PQLI (0–100): Infant mortality + Life expectancy at age 1 + Literacy.",
                "DALY = YLL (years lost) + YLD (years lived with disability)."
            ),
            keyWords = listOf("Submerged portion", "PQLI (3 indicators)", "DALY = YLL + YLD"),
            diagramCue = "Draw triangle in water: Tip above waterline = Clinical, Huge base below = Hidden",
            estimatedMinutes = 2
        ),
        FlashcardItem(
            id = "fc_cm_3",
            subject = Subject.CM,
            chapter = "Epidemiology",
            frontTitle = "Case-Control vs Cohort Study",
            frontCue = "Direction, risk measure, bias & best use",
            backPoints = listOf(
                "Case-Control: Effect -> Cause (backward). Best for RARE diseases. Measure = Odds Ratio (ad/bc). Recall bias.",
                "Cohort: Cause -> Effect (forward). Best for RARE exposures. Measure = Relative Risk & Incidence. Attrition bias.",
                "Berksonian bias: Hospital admission rate bias in case-control studies."
            ),
            keyWords = listOf("Odds Ratio", "Relative Risk", "Recall bias", "Berksonian bias"),
            diagramCue = "2x2 table (a, b, c, d) with backward vs forward timeline arrows",
            estimatedMinutes = 3
        ),
        FlashcardItem(
            id = "fc_cm_4",
            subject = Subject.CM,
            chapter = "Epidemiology",
            frontTitle = "Cold Chain, VVM & Open Vial Policy",
            frontCue = "Key immunization temperatures & vaccine discard rules",
            backPoints = listOf(
                "Cold chain temperature at PHC/ILR: +2°C to +8°C (OPV stored at -15°C to -25°C at state/district).",
                "VVM (Vaccine Vial Monitor): Discard when inner square matches or is darker than outer circle (Stage 3 & 4).",
                "Open Vial Policy (28 days): Valid for OPV, DPT, TT/Td, HepB, Pentavalent; NOT valid for BCG, Measles/MR, JE, Rotavirus."
            ),
            keyWords = listOf("+2°C to +8°C", "VVM Stage 3/4 discard", "28-day Open Vial Policy"),
            diagramCue = "Draw VVM square inside circle: White=Use, Matching/Darker=Discard",
            estimatedMinutes = 3
        ),
        FlashcardItem(
            id = "fc_cm_5",
            subject = Subject.CM,
            chapter = "Screening",
            frontTitle = "Sensitivity, Specificity & Lead Time",
            frontCue = "True positives vs true negatives & screening benefit",
            backPoints = listOf(
                "Sensitivity = a / (a+c): Ability to correctly identify diseased (True Positives). Used to RULE OUT (SnNout).",
                "Specificity = d / (b+d): Ability to correctly identify healthy (True Negatives). Used to RULE IN (SpPin).",
                "Lead time: Time gained between early screening detection and usual clinical diagnosis."
            ),
            keyWords = listOf("Sensitivity = a/(a+c)", "Specificity = d/(b+d)", "Lead Time"),
            diagramCue = "2x2 grid: Columns = Disease (+/-), Rows = Test (+/-)",
            estimatedMinutes = 2
        ),
        FlashcardItem(
            id = "fc_cm_6",
            subject = Subject.CM,
            chapter = "Biostatistics",
            frontTitle = "Normal Curve & Tests of Significance",
            frontCue = "Standard deviation percentages & Chi-square test",
            backPoints = listOf(
                "Normal Curve: Bell-shaped, symmetrical; Mean = Median = Mode.",
                "68% within ±1 SD, 95% within ±2 SD (exact 1.96), 99.7% within ±3 SD.",
                "Chi-square test: Non-parametric test comparing proportions between categorical groups."
            ),
            keyWords = listOf("Mean = Median = Mode", "68% / 95% / 99.7%", "Chi-square"),
            diagramCue = "Bell curve with ±1 SD, ±2 SD, ±3 SD shaded bands",
            estimatedMinutes = 2
        ),
        FlashcardItem(
            id = "fc_cm_7",
            subject = Subject.CM,
            chapter = "Environment & Nutrition",
            frontTitle = "Water Chlorination, Sand Filters & PEM",
            frontCue = "Break-point chlorination, Horrocks test & Kwashiorkor vs Marasmus",
            backPoints = listOf(
                "Break-point chlorination: Point where chlorine demand is met and free residual chlorine (0.5 mg/L for 1 hr) starts appearing.",
                "Horrocks test: Estimates bleaching powder needed to disinfect 455 L of water (blue color in first cup).",
                "Slow sand filter uses biological 'Schmutzdecke' layer; Rapid sand filter uses alum coagulation + backwashing.",
                "Kwashiorkor = Edema + Flag sign + Fatty liver; Marasmus = Severe muscle wasting ('monkey facies'), no edema."
            ),
            keyWords = listOf("0.5 mg/L free chlorine", "Schmutzdecke", "Horrocks (455 L)", "Edema in Kwashiorkor"),
            diagramCue = "Chlorine curve: Rising -> Dip (Break-point) -> Free Residual rise",
            estimatedMinutes = 4
        ),

        // FORENSIC MEDICINE (All Chapters till 2026-12-18)
        FlashcardItem(
            id = "fc_fmt_1",
            subject = Subject.FMT,
            chapter = "Introduction & Legal Procedures",
            frontTitle = "Inquest (174 vs 176 CrPC) & Dying Declaration",
            frontCue = "Police vs Magistrate inquest & declaration vs deposition",
            backPoints = listOf(
                "Police Inquest (Sec 174 CrPC): Most common; IO + 2 Panchas make Panchnama.",
                "Magistrate Inquest (Sec 176 CrPC): Mandatory for custody death, police firing, dowry death (<7 yrs), exhumation.",
                "Dying Declaration (Sec 32 IEA): Recorded by Doctor/Magistrate, NO oath, NO cross-examination, valid only if person dies.",
                "Dying Deposition: Recorded ONLY by Magistrate on oath WITH accused/lawyer present."
            ),
            keyWords = listOf("174 CrPC", "176 CrPC", "Panchnama", "No oath in Dying Declaration"),
            diagramCue = "Split tree: Routine Death -> 174 Police | Custody/Dowry/Exhumation -> 176 Magistrate",
            estimatedMinutes = 3
        ),
        FlashcardItem(
            id = "fc_fmt_2",
            subject = Subject.FMT,
            chapter = "Medical Law & Ethics",
            frontTitle = "Res Ipsa Loquitur, Penal Eraser & Informed Consent",
            frontCue = "High-yield legal terms & medical negligence",
            backPoints = listOf(
                "Res ipsa loquitur ('The thing speaks for itself'): Obvious negligence like leaving a swab inside abdomen.",
                "Respondeat superior: Master (hospital/senior) is liable for servant's (intern/nurse) negligent act.",
                "Penal Erasure: Removal of doctor's name from State Medical Register for infamous conduct (6As).",
                "Informed Consent: Valid >=18 yrs for surgery/invasive procedure (>=12 yrs for simple general physical exam)."
            ),
            keyWords = listOf("Res ipsa loquitur", "Respondeat superior", "Penal Erasure", "Age 18 vs 12"),
            diagramCue = "4 D's of Negligence: Duty -> Dereliction -> Direct Causation -> Damage",
            estimatedMinutes = 3
        ),
        FlashcardItem(
            id = "fc_fmt_3",
            subject = Subject.FMT,
            chapter = "Identification",
            frontTitle = "Gustafson's Method (APSRTC) & Dactylography",
            frontCue = "Adult dental aging & fingerprint permanence",
            backPoints = listOf(
                "Gustafson's 6 dental changes (Mnemonic APSRTC): Attrition, Periodontosis, Secondary dentin, Root resorption, Transparency of root, Cementum apposition.",
                "Dactylography (Galton system): Fingerprints develop at 12–16 wks IUL, remain permanent & unique (Locard's 12–16 points).",
                "Poroscopy: Study of sweat pores on friction ridges (Locard)."
            ),
            keyWords = listOf("APSRTC", "Root transparency (most reliable)", "Dactylography", "Poroscopy"),
            diagramCue = "Draw vertical tooth diagram labeling crown Attrition down to Root Transparency",
            estimatedMinutes = 2
        ),
        FlashcardItem(
            id = "fc_fmt_4",
            subject = Subject.FMT,
            chapter = "Death & PM Changes",
            frontTitle = "Algor, Livor, Rigor Mortis & THOTA 1994",
            frontCue = "Timings, Nysten's rule, Cadaveric spasm & Brain death",
            backPoints = listOf(
                "Algor mortis: Body cooling (~0.8–1°C/hr); postmortem caloricity seen in tetanus, cholera, pontine bleed.",
                "Livor mortis (PM staining): Starts 1–2 hrs, fixes in 6–8 hrs; cherry red in CO, chocolate brown in nitrates.",
                "Rigor mortis: Starts 1–2 hrs, complete 12 hrs, stays 12 hrs, passes 12 hrs (Nysten's rule: eyelids -> jaw -> neck -> limbs).",
                "Cadaveric spasm: Instant stiffening of voluntary muscles held at death (e.g., suicide weapon gripped tightly).",
                "THOTA 1994: Brainstem death certified twice, 6 hrs apart, by 4-doctor board."
            ),
            keyWords = listOf("Nysten's rule", "12-12-12 rule", "Fixes 6-8 hrs", "THOTA 1994 (6 hrs apart)"),
            diagramCue = "Timeline 0h -> 2h (Start) -> 6-8h (Livor fixed) -> 12h (Full Rigor) -> 24-36h (Putrefaction)",
            estimatedMinutes = 4
        ),
        FlashcardItem(
            id = "fc_fmt_5",
            subject = Subject.FMT,
            chapter = "ML Autopsy",
            frontTitle = "Autopsy Incisions & Viscera Preservation",
            frontCue = "I, Y, Modified Y incisions & saturated NaCl vs rectified spirit",
            backPoints = listOf(
                "I-shaped incision: Chin to symphysis pubis (most common).",
                "Y-shaped incision: Behind ears -> suprasternal notch -> pubis (neck dissection/hanging).",
                "Modified Y: Acromion processes -> xiphoid -> pubis (keeps neck/chest intact for viewing).",
                "Viscera preservative: Saturated NaCl (commonest) or Rectified Spirit (NOT used in alcohol/phenol/phosphorus poisoning)."
            ),
            keyWords = listOf("I / Y / Modified Y", "Saturated NaCl", "No spirit in alcohol poisoning"),
            diagramCue = "Draw 3 torso outlines with I, Y, and Modified-Y incision lines",
            estimatedMinutes = 2
        ),
        FlashcardItem(
            id = "fc_fmt_6",
            subject = Subject.FMT,
            chapter = "Mechanical & Firearm Injuries",
            frontTitle = "Abrasions, Bruise Ageing, Firearms & IPC 320",
            frontCue = "Colour sequence of bruise, entry vs exit bullet wound & Grievous Hurt",
            backPoints = listOf(
                "Bruise ageing: Red (fresh) -> Blue (1–3d) -> Brownish/Black (4d) -> Green (5–6d, biliverdin) -> Yellow (7–12d, bilirubin) -> Normal (14d).",
                "Bullet Entry wound: Smaller, inverted margins, Abrasion collar, Grease/Dirt collar, tattooing/blackening at close range.",
                "Bullet Exit wound: Larger, everted margins, NO abrasion/grease collar, NO blackening.",
                "IPC 320 (Grievous Hurt — 8 clauses): Emasculation, permanent loss of sight/hearing/limb/joint, head/face disfigurement, fracture/dislocation, danger to life / 15–20d inability."
            ),
            keyWords = listOf("Bruise Red->Blue->Green->Yellow", "Abrasion collar (Entry)", "Inverted vs Everted", "IPC 320"),
            diagramCue = "Entry side: small hole + concentric Abrasion & Grease collars -> Exit side: ragged everted petals",
            estimatedMinutes = 4
        ),
        FlashcardItem(
            id = "fc_fmt_7",
            subject = Subject.FMT,
            chapter = "Sexual Jurisprudence",
            frontTitle = "MTP Act 2021, POCSO 2012 & Hydrostatic Test",
            frontCue = "Gestational limits, child protection & live birth test",
            backPoints = listOf(
                "MTP Act 2021: Up to 20 wks = 1 RMP opinion; 20–24 wks = 2 RMPs (special categories: rape/minor/disabled); >24 wks = Medical Board for substantial fetal abnormality.",
                "POCSO Act 2012: Gender-neutral protection of all children <18 yrs; mandatory reporting of sexual offences.",
                "Hydrostatic test (Raygat's test): Respired lung floats in water (sp gr 0.94); unrespired sinks (sp gr 1.04)."
            ),
            keyWords = listOf("20 wks (1 RMP) / 24 wks (2 RMPs)", "POCSO <18 yrs", "Hydrostatic test floats"),
            diagramCue = "Beaker sketch: Respired lung floating at top vs Stillborn lung at bottom",
            estimatedMinutes = 3
        ),

        // OPHTHALMOLOGY (All Chapters)
        FlashcardItem(
            id = "fc_oph_1",
            subject = Subject.OPHTHA,
            chapter = "Anatomy, Physiology & Optics",
            frontTitle = "Myopia vs Hypermetropia & Visual Field Defects",
            frontCue = "Ray focus, lenses & visual pathway lesions",
            backPoints = listOf(
                "Myopia: Parallel rays focus IN FRONT of retina -> corrected by Concave (-) lens. Pathological myopia shows Myopic crescent & Foster-Fuchs spot.",
                "Hypermetropia: Rays focus BEHIND retina -> corrected by Convex (+) lens.",
                "Optic nerve lesion = Ipsilateral blindness; Optic chiasma = Bitemporal hemianopia; Optic tract = Contralateral homonymous hemianopia; Occipital cortex = Macular sparing."
            ),
            keyWords = listOf("Concave (-) for Myopia", "Convex (+) for Hypermetropia", "Bitemporal hemianopia", "Macular sparing"),
            diagramCue = "Draw eyeball ray diagram + Visual Pathway X-cross at Chiasma",
            estimatedMinutes = 3
        ),
        FlashcardItem(
            id = "fc_oph_2",
            subject = Subject.OPHTHA,
            chapter = "Conjunctiva & Sclera",
            frontTitle = "Trachoma (WHO FISTO & SAFE) & Ophthalmia Neonatorum",
            frontCue = "WHO grading, SAFE strategy & newborn eye prophylaxis",
            backPoints = listOf(
                "Trachoma (Chlamydia trachomatis A,B,C): WHO FISTO = TF (Follicular), TI (Intense), TS (Scarring), TT (Trichiasis), CO (Corneal opacity).",
                "SAFE Strategy: Surgery (for TT), Antibiotics (Azithromycin), Facial cleanliness, Environmental improvement.",
                "Ophthalmia Neonatorum: Discharge in 1st month; Gonococcal (<48 hrs, hyperacute), Chlamydial (5–14 days, commonest), Chemical (<24 hrs)."
            ),
            keyWords = listOf("FISTO grading", "SAFE strategy", "Arlt's line & Herbert's pits", "Azithromycin"),
            diagramCue = "Everting upper eyelid: Arlt's scarring line + Herbert's pits at upper limbus",
            estimatedMinutes = 3
        ),
        FlashcardItem(
            id = "fc_oph_3",
            subject = Subject.OPHTHA,
            chapter = "Cornea",
            frontTitle = "Bacterial vs Fungal vs Dendritic Corneal Ulcer",
            frontCue = "Hypopyon features, KOH mount & Keratoconus signs",
            backPoints = listOf(
                "Bacterial (Ulcus serpens - Pneumococcus): Mobile, sterile yellowish hypopyon; treat with fortified topical antibiotics.",
                "Fungal (Aspergillus/Fusarium after vegetative trauma): Dry, feathery margins, satellite lesions, immobile hypopyon; treat with Natamycin 5%.",
                "Viral (HSV): Branching Dendritic ulcer staining with Fluorescein; AVOID topical steroids!",
                "Keratoconus: Munson's sign (V-shaped lower lid on downgaze), Fleischer ring, Vogt's striae."
            ),
            keyWords = listOf("Feathery margins + Satellite lesions", "Natamycin 5%", "Dendritic (No steroids!)", "Munson's sign"),
            diagramCue = "3 mini corneal circles: Mobile flat hypopyon vs Feathery satellite vs Branching dendrite",
            estimatedMinutes = 4
        ),
        FlashcardItem(
            id = "fc_oph_4",
            subject = Subject.OPHTHA,
            chapter = "Uveal Tract & Vitreous",
            frontTitle = "Anterior Uveitis & Endophthalmitis vs Panophthalmitis",
            frontCue = "KPs, aqueous flare, pupil size & eyeball coats involved",
            backPoints = listOf(
                "Anterior Uveitis: Circumcorneal congestion, Keratic precipitates (KPs — mutton fat in granulomatous), Aqueous flare/cells, small miotic pupil, festooned pupil on dilation.",
                "Tx: Topical Steroids + Cycloplegics (Atropine 1% to break synechiae & relieve ciliary spasm).",
                "Endophthalmitis: Inner coats & cavities involved, NO proptosis, movements normal. Panophthalmitis: ALL 3 coats + Tenon capsule, painful proptosis, restricted motility."
            ),
            keyWords = listOf("Mutton-fat KPs", "Festooned pupil", "Atropine + Steroids", "Motility lost in Panophthalmitis"),
            diagramCue = "Cross-section of eye showing KPs on corneal endothelium + posterior synechiae",
            estimatedMinutes = 3
        ),
        FlashcardItem(
            id = "fc_oph_5",
            subject = Subject.OPHTHA,
            chapter = "Lens",
            frontTitle = "Senile Cataract Stages & SICS vs Phaco",
            frontCue = "Iris shadow, Morgagnian cataract & SRK formula",
            backPoints = listOf(
                "Immature (ISC): Grayish-white lens, Iris shadow PRESENT. Mature (MSC): Pearly white, Iris shadow ABSENT. Hypermature (Morgagnian): Milky cortex + sunken brown nucleus.",
                "IOL Power (SRK Formula): P = A - 2.5L - 0.9K (A=constant, L=axial length, K=keratometry).",
                "Phacoemulsification: 2.8–3.2 mm sutureless incision, foldable IOL, fast recovery; SICS: 6 mm tunnel, rigid PMMA IOL, low cost."
            ),
            keyWords = listOf("Iris shadow present in ISC", "Morgagnian sunken nucleus", "P = A - 2.5L - 0.9K", "Phaco vs SICS"),
            diagramCue = "4 lens circles: Lamellar spokes (ISC) -> Solid white (MSC) -> Sunken nucleus (Morgagnian)",
            estimatedMinutes = 3
        ),
        FlashcardItem(
            id = "fc_oph_6",
            subject = Subject.OPHTHA,
            chapter = "Retina & Ocular Motility",
            frontTitle = "Diabetic Retinopathy, CRAO/CRVO & Retinitis Pigmentosa",
            frontCue = "Classic fundus pictures every examiner asks",
            backPoints = listOf(
                "NPDR: Microaneurysms (earliest), dot-blot hemorrhages, hard exudates, cotton wool spots. PDR: Neovascularization (NVD/NVE) -> Anti-VEGF + PRP laser.",
                "CRAO: Cherry-red spot at macula + cattle-trucking of retinal vessels. CRVO: 'Blood and thunder' / splashed tomato fundus.",
                "Retinitis Pigmentosa Triad: Bone-spicule pigmentation, arteriolar attenuation, waxy disc pallor (night blindness)."
            ),
            keyWords = listOf("Microaneurysms (earliest)", "NVD / PRP laser", "Cherry-red spot (CRAO)", "Bone spicules (RP)"),
            diagramCue = "Draw optic disc & macula showing Cherry-red macula vs Flame hemorrhages",
            estimatedMinutes = 3
        ),
        FlashcardItem(
            id = "fc_oph_7",
            subject = Subject.OPHTHA,
            chapter = "Eyelids, Lacrimal Apparatus & Orbit",
            frontTitle = "Dacryocystitis, Tear Film & Preseptal vs Orbital Cellulitis",
            frontCue = "DCR vs DCT, Schirmer's test & orbital septum barrier",
            backPoints = listOf(
                "Tear film (3 layers): Outer Lipid (Meibomian), Middle Aqueous (Lacrimal gland), Inner Mucin (Goblet cells).",
                "Schirmer's test: <5 mm wetting in 5 mins = severe dry eye.",
                "DCR (creates new nasal drainage ostium) vs DCT (sac excision — done in elderly/atrophic rhinitis/malignancy).",
                "Orbital cellulitis (posterior to septum): Proptosis, decreased vision, restricted EOM, RAPD; Preseptal has normal vision & EOM."
            ),
            keyWords = listOf("Lipid-Aqueous-Mucin", "Schirmer <5 mm", "DCR vs DCT", "Orbital = vision + EOM loss"),
            diagramCue = "Lacrimal sac + Nasolacrimal duct to Inferior Meatus + DCR bypass window",
            estimatedMinutes = 3
        ),

        // ENT — EAR FULL (All Chapters)
        FlashcardItem(
            id = "fc_ent_1",
            subject = Subject.ENT,
            chapter = "Anatomy, Physiology & Assessment",
            frontTitle = "Middle Ear Transformer & Tympanic Membrane",
            frontCue = "18:1 impedance matching & TM landmarks",
            backPoints = listOf(
                "Middle Ear Transformer (total gain ~18:1): Area ratio of TM to oval window (14:1) x Ossicular lever ratio (1.3:1).",
                "Macewen's triangle (suprameatal triangle): Surgical landmark for mastoid antrum (~12–15 mm deep).",
                "Tympanic membrane: Pearly gray, 55° tilt; Cone of light in Antero-inferior quadrant; Umbo at tip of malleus handle."
            ),
            keyWords = listOf("14:1 x 1.3:1 = 18:1", "Macewen's triangle", "Antero-inferior cone of light"),
            diagramCue = "TM 4 quadrants + Handle of malleus + Cone of light at 5 o'clock (R) / 7 o'clock (L)",
            estimatedMinutes = 3
        ),
        FlashcardItem(
            id = "fc_ent_2",
            subject = Subject.ENT,
            chapter = "Anatomy, Physiology & Assessment",
            frontTitle = "Tuning Fork Tests & Tympanometry Curves",
            frontCue = "Rinne, Weber, ABC & Type A/As/Ad/B/C curves",
            backPoints = listOf(
                "Conductive HL: Rinne NEGATIVE (BC > AC), Weber lateralizes to WORSE ear, ABC normal.",
                "Sensorineural HL: Rinne POSITIVE (AC > BC), Weber lateralizes to BETTER ear, ABC reduced.",
                "Tympanometry: Type A = Normal; As = Shallow (Otosclerosis); Ad = Deep (Ossicular discontinuity); B = Flat (Glue ear); C = Negative peak (ET block)."
            ),
            keyWords = listOf("Rinne Negative = CHL", "Weber -> Worse ear in CHL", "Type B = Glue ear", "Type As = Otosclerosis"),
            diagramCue = "Sketch 5 mini tympanogram peaks: A, As, Ad, Flat B, Left-shifted C",
            estimatedMinutes = 3
        ),
        FlashcardItem(
            id = "fc_ent_3",
            subject = Subject.ENT,
            chapter = "External & Middle Ear",
            frontTitle = "ASOM Stages vs Glue Ear vs Malignant Otitis Externa",
            frontCue = "5 stages of ASOM & Pseudomonas in elderly diabetics",
            backPoints = listOf(
                "ASOM 5 stages: Tubal occlusion -> Pre-suppuration (Cartwheel TM) -> Suppuration (Bulging TM, Lighthouse sign) -> Resolution -> Complication.",
                "Secretory OM (Glue ear): Painless CHL in children, dull amber TM, air bubbles, Type B flat curve -> Myringotomy + Grommet.",
                "Malignant Otitis Externa: Pseudomonas aeruginosa in elderly diabetics; severe nocturnal otalgia + granulation at bony-cartilaginous junction."
            ),
            keyWords = listOf("Cartwheel TM", "Lighthouse sign", "Grommet (Glue ear)", "Pseudomonas + Elderly diabetic"),
            diagramCue = "5-stage arrow flow for ASOM + J-shaped postero-inferior Myringotomy cut",
            estimatedMinutes = 3
        ),
        FlashcardItem(
            id = "fc_ent_4",
            subject = Subject.ENT,
            chapter = "External & Middle Ear",
            frontTitle = "CSOM Tubotympanic (Safe) vs Atticoantral (Unsafe)",
            frontCue = "Perforation site, discharge odor, Cholesteatoma & Complications",
            backPoints = listOf(
                "Tubotympanic (Safe): Central perforation, profuse mucoid odorless discharge, NO cholesteatoma, Myringoplasty/Tympanoplasty.",
                "Atticoantral (Unsafe): Attic or marginal perforation, scanty foul-smelling discharge, Cholesteatoma + bone erosion -> Modified Radical Mastoidectomy (MRM).",
                "Complications: Mastoiditis, Bezold's abscess (SCM tracking), Gradenigo's triad (Petrositis: Ear discharge + Retro-orbital pain + 6th nerve palsy), Lateral sinus thrombosis."
            ),
            keyWords = listOf("Central vs Attic/Marginal", "Foul-smelling (Cholesteatoma)", "Gradenigo's triad", "MRM"),
            diagramCue = "TM comparison: Central kidney-shaped perforation vs Postero-superior attic defect",
            estimatedMinutes = 4
        ),
        FlashcardItem(
            id = "fc_ent_5",
            subject = Subject.ENT,
            chapter = "Inner Ear, Facial Nerve & Rehabilitation",
            frontTitle = "Otosclerosis, Meniere's Disease & Acoustic Neuroma",
            frontCue = "Carhart's notch, Schwartze sign, Endolymphatic hydrops & Vestibular schwannoma",
            backPoints = listOf(
                "Otosclerosis: Stapes footplate fixation (Fissula ante fenestram); Paracusis Willisii, Schwartze sign (flamingo pink TM), Carhart's notch (2000 Hz dip) -> Stapedotomy + Teflon piston.",
                "Meniere's Disease (Endolymphatic hydrops): Triad = Episodic vertigo + Fluctuating SNHL + Tinnitus (+ aural fullness).",
                "Acoustic Neuroma (CN VIII Superior vestibular): Earliest symptom = unilateral progressive SNHL + tinnitus; loss of corneal reflex (CN V); Gadolinium MRI (gold standard)."
            ),
            keyWords = listOf("Carhart's notch (2 kHz)", "Schwartze sign", "Paracusis Willisii", "Meniere's triad", "Gadolinium MRI"),
            diagramCue = "Audiogram curve with 2000 Hz bone-conduction dip (Carhart's notch)",
            estimatedMinutes = 4
        ),
        FlashcardItem(
            id = "fc_ent_6",
            subject = Subject.ENT,
            chapter = "Inner Ear, Facial Nerve & Rehabilitation",
            frontTitle = "Facial Nerve, Bell's Palsy & Cochlear Implants",
            frontCue = "Intratemporal branches, Topodiagnostic tests & Ramsay Hunt",
            backPoints = listOf(
                "Facial nerve segments: Meatal -> Labyrinthine (narrowest) -> Tympanic -> Mastoid -> Extracranial.",
                "Topodiagnostic tests: Schirmer's test (GSPN), Stapedial reflex (Nerve to stapedius), Taste/Salivation (Chorda tympani).",
                "Bell's palsy: Idiopathic LMN facial palsy -> Oral Steroids (Prednisolone) + Eye protection (artificial tears/taping).",
                "Ramsay Hunt syndrome: Herpes Zoster Oticus (CN VII + VIII + vesicles on pinna/EAC)."
            ),
            keyWords = listOf("Labyrinthine (narrowest)", "GSPN -> Schirmer's", "Ramsay Hunt vesicles", "Cochlear implant"),
            diagramCue = "Facial canal trunk branching downwards: GSPN -> Nerve to Stapedius -> Chorda Tympani",
            estimatedMinutes = 3
        )
    )
}
