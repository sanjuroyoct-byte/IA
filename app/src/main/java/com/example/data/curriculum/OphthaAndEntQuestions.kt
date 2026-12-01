package com.example.data.curriculum

import com.example.domain.model.QuestionItem
import com.example.domain.model.QuestionType
import com.example.domain.model.Subject

object OphthaAndEntQuestions {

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

    val ophthalmology: List<QuestionItem> = listOf(
        // Anatomy, Physiology & Optics
        q("oph_ao_1", Subject.OPHTHA, "Anatomy, Physiology & Optics", QuestionType.LAQ, "Emmetropia & Myopia (etiology, types, C/F, management)", 45, highYield = true),
        q("oph_ao_2", Subject.OPHTHA, "Anatomy, Physiology & Optics", QuestionType.LAQ, "Ametropia & Hypermetropia", 40, highYield = true),
        q("oph_ao_3", Subject.OPHTHA, "Anatomy, Physiology & Optics", QuestionType.SAQ, "Ciliary ganglion", 15),
        q("oph_ao_4", Subject.OPHTHA, "Anatomy, Physiology & Optics", QuestionType.SAQ, "Visual pathway & field defects (macular sparing)", 30, highYield = true),
        q("oph_ao_5", Subject.OPHTHA, "Anatomy, Physiology & Optics", QuestionType.SAQ, "Colour vision & colour blindness", 20),
        q("oph_ao_6", Subject.OPHTHA, "Anatomy, Physiology & Optics", QuestionType.SAQ, "Visual acuity", 15),
        q("oph_ao_7", Subject.OPHTHA, "Anatomy, Physiology & Optics", QuestionType.SAQ, "Uses of prisms, convex lens & contact lens", 20),
        q("oph_ao_8", Subject.OPHTHA, "Anatomy, Physiology & Optics", QuestionType.SAQ, "Aphakia & Pseudophakia", 20, highYield = true),
        q("oph_ao_9", Subject.OPHTHA, "Anatomy, Physiology & Optics", QuestionType.SAQ, "Astigmatism", 25, highYield = true),
        q("oph_ao_10", Subject.OPHTHA, "Anatomy, Physiology & Optics", QuestionType.SAQ, "Presbyopia", 15),
        q("oph_ao_11", Subject.OPHTHA, "Anatomy, Physiology & Optics", QuestionType.SAQ, "Pathological myopia", 25),

        // Conjunctiva & Sclera
        q("oph_cs_1", Subject.OPHTHA, "Conjunctiva & Sclera", QuestionType.LAQ, "Ophthalmia neonatorum", 35, highYield = true),
        q("oph_cs_2", Subject.OPHTHA, "Conjunctiva & Sclera", QuestionType.LAQ, "Trachoma (WHO classification, C/F, SAFE strategy)", 40, highYield = true),
        q("oph_cs_3", Subject.OPHTHA, "Conjunctiva & Sclera", QuestionType.SAQ, "Staphyloma", 20),
        q("oph_cs_4", Subject.OPHTHA, "Conjunctiva & Sclera", QuestionType.SAQ, "Scleritis vs Episcleritis", 20, highYield = true),
        q("oph_cs_5", Subject.OPHTHA, "Conjunctiva & Sclera", QuestionType.SAQ, "Vernal keratoconjunctivitis (Spring catarrh)", 25, highYield = true),
        q("oph_cs_6", Subject.OPHTHA, "Conjunctiva & Sclera", QuestionType.SAQ, "Pterygium", 20, highYield = true),
        q("oph_cs_7", Subject.OPHTHA, "Conjunctiva & Sclera", QuestionType.SAQ, "Phlyctenular conjunctivitis", 20),
        q("oph_cs_8", Subject.OPHTHA, "Conjunctiva & Sclera", QuestionType.SAQ, "Pannus", 15),

        // Cornea
        q("oph_co_1", Subject.OPHTHA, "Cornea", QuestionType.LAQ, "Hypopyon corneal ulcer", 40, highYield = true),
        q("oph_co_2", Subject.OPHTHA, "Cornea", QuestionType.LAQ, "Fungal corneal ulcer", 40, highYield = true),
        q("oph_co_3", Subject.OPHTHA, "Cornea", QuestionType.LAQ, "Bacterial corneal ulcer", 45, highYield = true),
        q("oph_co_4", Subject.OPHTHA, "Cornea", QuestionType.SAQ, "Bullous keratopathy", 15),
        q("oph_co_5", Subject.OPHTHA, "Cornea", QuestionType.SAQ, "Dendritic ulcer", 20, highYield = true),
        q("oph_co_6", Subject.OPHTHA, "Cornea", QuestionType.SAQ, "Herpes zoster ophthalmicus", 25),
        q("oph_co_7", Subject.OPHTHA, "Cornea", QuestionType.SAQ, "Keratoplasty (types, indications, contraindications)", 25, highYield = true),
        q("oph_co_8", Subject.OPHTHA, "Cornea", QuestionType.SAQ, "Keratoconus", 20, highYield = true),
        q("oph_co_9", Subject.OPHTHA, "Cornea", QuestionType.SAQ, "Perforated corneal ulcer", 20),
        q("oph_co_10", Subject.OPHTHA, "Cornea", QuestionType.SAQ, "Corneal edema", 15),
        q("oph_co_11", Subject.OPHTHA, "Cornea", QuestionType.SAQ, "Ulcus serpens", 15),
        q("oph_co_12", Subject.OPHTHA, "Cornea", QuestionType.SAQ, "Exposure keratitis", 15),
        q("oph_co_13", Subject.OPHTHA, "Cornea", QuestionType.SAQ, "Corneal opacity (3 grades)", 20),
        q("oph_co_14", Subject.OPHTHA, "Cornea", QuestionType.SAQ, "Band-shaped keratopathy", 15),
        q("oph_co_15", Subject.OPHTHA, "Cornea", QuestionType.SAQ, "Adherent leucoma", 15),

        // Uveal Tract & Vitreous
        q("oph_uv_1", Subject.OPHTHA, "Uveal Tract & Vitreous", QuestionType.LAQ, "D/d of acute red eye & painful diminution of vision", 45, highYield = true),
        q("oph_uv_2", Subject.OPHTHA, "Uveal Tract & Vitreous", QuestionType.LAQ, "Classify uveitis & Anterior uveitis/Iridocyclitis (etiopathogenesis, C/F, sequelae, complications, management)", 50, highYield = true),
        q("oph_uv_3", Subject.OPHTHA, "Uveal Tract & Vitreous", QuestionType.SAQ, "Granulomatous vs Non-granulomatous iridocyclitis", 20, highYield = true),
        q("oph_uv_4", Subject.OPHTHA, "Uveal Tract & Vitreous", QuestionType.SAQ, "Pars planitis", 15),
        q("oph_uv_5", Subject.OPHTHA, "Uveal Tract & Vitreous", QuestionType.SAQ, "Iris bombe", 15),
        q("oph_uv_6", Subject.OPHTHA, "Uveal Tract & Vitreous", QuestionType.SAQ, "Endophthalmitis vs Panophthalmitis", 25, highYield = true),
        q("oph_uv_7", Subject.OPHTHA, "Uveal Tract & Vitreous", QuestionType.SAQ, "Rubeosis iridis", 15),
        q("oph_uv_8", Subject.OPHTHA, "Uveal Tract & Vitreous", QuestionType.SAQ, "Phthisis bulbi", 15),
        q("oph_uv_9", Subject.OPHTHA, "Uveal Tract & Vitreous", QuestionType.SAQ, "Occlusio & Seclusio pupillae", 15),
        q("oph_uv_10", Subject.OPHTHA, "Uveal Tract & Vitreous", QuestionType.SAQ, "Evisceration vs Enucleation", 20),
        q("oph_uv_11", Subject.OPHTHA, "Uveal Tract & Vitreous", QuestionType.SAQ, "Vitreous haemorrhage", 20),

        // Lens
        q("oph_le_1", Subject.OPHTHA, "Lens", QuestionType.LAQ, "Senile cortical cataract (classification, stages, symptoms, management, macular function tests, surgical complications)", 50, highYield = true),
        q("oph_le_2", Subject.OPHTHA, "Lens", QuestionType.LAQ, "Congenital cataract", 40, highYield = true),
        q("oph_le_3", Subject.OPHTHA, "Lens", QuestionType.SAQ, "Complicated cataract", 20),
        q("oph_le_4", Subject.OPHTHA, "Lens", QuestionType.SAQ, "Zonular cataract", 15),
        q("oph_le_5", Subject.OPHTHA, "Lens", QuestionType.SAQ, "Morgagnian cataract", 15, highYield = true),
        q("oph_le_6", Subject.OPHTHA, "Lens", QuestionType.SAQ, "Traumatic cataract", 20),
        q("oph_le_7", Subject.OPHTHA, "Lens", QuestionType.SAQ, "IOL power calculation", 20, highYield = true),
        q("oph_le_8", Subject.OPHTHA, "Lens", QuestionType.SAQ, "Hyphema", 15),
        q("oph_le_9", Subject.OPHTHA, "Lens", QuestionType.SAQ, "After cataract", 20, highYield = true),
        q("oph_le_10", Subject.OPHTHA, "Lens", QuestionType.SAQ, "Second vision", 15),
        q("oph_le_11", Subject.OPHTHA, "Lens", QuestionType.SAQ, "Lenticonus", 15),
        q("oph_le_12", Subject.OPHTHA, "Lens", QuestionType.SAQ, "Phacoemulsification vs SICS", 25, highYield = true),

        // Retina & Ocular Motility
        q("oph_ro_1", Subject.OPHTHA, "Retina & Ocular Motility", QuestionType.LAQ, "Diabetic retinopathy (classification, fundus signs, management)", 45, highYield = true),
        q("oph_ro_2", Subject.OPHTHA, "Retina & Ocular Motility", QuestionType.SAQ, "Retinitis pigmentosa", 25, highYield = true),
        q("oph_ro_3", Subject.OPHTHA, "Retina & Ocular Motility", QuestionType.SAQ, "CRAO & CRVO (fundus pictures)", 25, highYield = true),
        q("oph_ro_4", Subject.OPHTHA, "Retina & Ocular Motility", QuestionType.SAQ, "Hypertensive retinopathy (Keith-Wagener grading)", 20, highYield = true),
        q("oph_ro_5", Subject.OPHTHA, "Retina & Ocular Motility", QuestionType.SAQ, "Retinal detachment", 25, highYield = true),
        q("oph_ro_6", Subject.OPHTHA, "Retina & Ocular Motility", QuestionType.SAQ, "Retinoblastoma (D/d of cat's eye)", 25, highYield = true),
        q("oph_ro_7", Subject.OPHTHA, "Retina & Ocular Motility", QuestionType.SAQ, "Extraocular muscles & cardinal positions of gaze", 25),
        q("oph_ro_8", Subject.OPHTHA, "Retina & Ocular Motility", QuestionType.SAQ, "Paralytic vs Concomitant squint", 20),
        q("oph_ro_9", Subject.OPHTHA, "Retina & Ocular Motility", QuestionType.SAQ, "Cover test & Hirschberg test", 20),

        // Eyelids, Lacrimal Apparatus & Orbit
        q("oph_el_1", Subject.OPHTHA, "Eyelids, Lacrimal Apparatus & Orbit", QuestionType.LAQ, "Bilateral asymmetrical axial proptosis (D/d, signs, surgical correction)", 40),
        q("oph_el_2", Subject.OPHTHA, "Eyelids, Lacrimal Apparatus & Orbit", QuestionType.LAQ, "Chronic & Acute dacryocystitis", 40, highYield = true),
        q("oph_el_3", Subject.OPHTHA, "Eyelids, Lacrimal Apparatus & Orbit", QuestionType.SAQ, "Lagophthalmos", 15),
        q("oph_el_4", Subject.OPHTHA, "Eyelids, Lacrimal Apparatus & Orbit", QuestionType.SAQ, "Ptosis (classification & surgery)", 25, highYield = true),
        q("oph_el_5", Subject.OPHTHA, "Eyelids, Lacrimal Apparatus & Orbit", QuestionType.SAQ, "Ectropion & Entropion", 20),
        q("oph_el_6", Subject.OPHTHA, "Eyelids, Lacrimal Apparatus & Orbit", QuestionType.SAQ, "Blepharitis", 15),
        q("oph_el_7", Subject.OPHTHA, "Eyelids, Lacrimal Apparatus & Orbit", QuestionType.SAQ, "Hordeolum internum & externum", 20, highYield = true),
        q("oph_el_8", Subject.OPHTHA, "Eyelids, Lacrimal Apparatus & Orbit", QuestionType.SAQ, "Symblepharon", 15),
        q("oph_el_9", Subject.OPHTHA, "Eyelids, Lacrimal Apparatus & Orbit", QuestionType.SAQ, "Trichiasis", 15),
        q("oph_el_10", Subject.OPHTHA, "Eyelids, Lacrimal Apparatus & Orbit", QuestionType.SAQ, "Horner syndrome", 20),
        q("oph_el_11", Subject.OPHTHA, "Eyelids, Lacrimal Apparatus & Orbit", QuestionType.SAQ, "Structure of upper eyelid (diagram)", 25),
        q("oph_el_12", Subject.OPHTHA, "Eyelids, Lacrimal Apparatus & Orbit", QuestionType.SAQ, "Dry eye & Tear film layers", 20, highYield = true),
        q("oph_el_13", Subject.OPHTHA, "Eyelids, Lacrimal Apparatus & Orbit", QuestionType.SAQ, "DCR vs DCT", 20),
        q("oph_el_14", Subject.OPHTHA, "Eyelids, Lacrimal Apparatus & Orbit", QuestionType.SAQ, "Schirmer's test", 15),
        q("oph_el_15", Subject.OPHTHA, "Eyelids, Lacrimal Apparatus & Orbit", QuestionType.SAQ, "Lacrimal abscess", 15),
        q("oph_el_16", Subject.OPHTHA, "Eyelids, Lacrimal Apparatus & Orbit", QuestionType.SAQ, "Blow-out fracture", 20),
        q("oph_el_17", Subject.OPHTHA, "Eyelids, Lacrimal Apparatus & Orbit", QuestionType.SAQ, "Preseptal vs Orbital cellulitis", 20, highYield = true),
        q("oph_el_18", Subject.OPHTHA, "Eyelids, Lacrimal Apparatus & Orbit", QuestionType.SAQ, "Cavernous sinus thrombosis", 20),
        q("oph_el_19", Subject.OPHTHA, "Eyelids, Lacrimal Apparatus & Orbit", QuestionType.SAQ, "Thyroid eye signs", 20)
    )

    val entEarFull: List<QuestionItem> = listOf(
        // Anatomy, Physiology & Assessment
        q("ent_ap_1", Subject.ENT, "Anatomy, Physiology & Assessment", QuestionType.LAQ, "Classification of hearing loss", 35, highYield = true),
        q("ent_ap_2", Subject.ENT, "Anatomy, Physiology & Assessment", QuestionType.LAQ, "Conductive hearing loss (causes, tests, management)", 45, highYield = true),
        q("ent_ap_3", Subject.ENT, "Anatomy, Physiology & Assessment", QuestionType.LAQ, "Sensorineural hearing loss", 40, highYield = true),
        q("ent_ap_4", Subject.ENT, "Anatomy, Physiology & Assessment", QuestionType.SAQ, "Anatomy of middle ear (medial wall, intratympanic muscles)", 30, highYield = true),
        q("ent_ap_5", Subject.ENT, "Anatomy, Physiology & Assessment", QuestionType.SAQ, "Tympanic membrane (labelled diagram)", 25, highYield = true),
        q("ent_ap_6", Subject.ENT, "Anatomy, Physiology & Assessment", QuestionType.SAQ, "Macewen's triangle & aditus ad antrum", 15),
        q("ent_ap_7", Subject.ENT, "Anatomy, Physiology & Assessment", QuestionType.SAQ, "Physiology & theories of hearing", 25),
        q("ent_ap_8", Subject.ENT, "Anatomy, Physiology & Assessment", QuestionType.SAQ, "Middle ear transformer mechanism", 20, highYield = true),
        q("ent_ap_9", Subject.ENT, "Anatomy, Physiology & Assessment", QuestionType.SAQ, "Organ of Corti, Cristae & Maculae", 25),
        q("ent_ap_10", Subject.ENT, "Anatomy, Physiology & Assessment", QuestionType.SAQ, "Otoacoustic emissions", 15),
        q("ent_ap_11", Subject.ENT, "Anatomy, Physiology & Assessment", QuestionType.SAQ, "Pure tone audiometry & tympanometry curves", 25, highYield = true),
        q("ent_ap_12", Subject.ENT, "Anatomy, Physiology & Assessment", QuestionType.SAQ, "Tuning fork tests (Rinne, Weber, ABC, Gelle, Bing)", 30, highYield = true),
        q("ent_ap_13", Subject.ENT, "Anatomy, Physiology & Assessment", QuestionType.SAQ, "Noise-induced hearing loss", 20),
        q("ent_ap_14", Subject.ENT, "Anatomy, Physiology & Assessment", QuestionType.SAQ, "Presbycusis", 15),
        q("ent_ap_15", Subject.ENT, "Anatomy, Physiology & Assessment", QuestionType.SAQ, "Ototoxic drugs", 20, highYield = true),
        q("ent_ap_16", Subject.ENT, "Anatomy, Physiology & Assessment", QuestionType.SAQ, "Caloric test", 20),
        q("ent_ap_17", Subject.ENT, "Anatomy, Physiology & Assessment", QuestionType.SAQ, "Fistula test", 15, highYield = true),
        q("ent_ap_18", Subject.ENT, "Anatomy, Physiology & Assessment", QuestionType.SAQ, "Dix-Hallpike maneuver", 15),
        q("ent_ap_19", Subject.ENT, "Anatomy, Physiology & Assessment", QuestionType.SAQ, "BPPV & Epley's maneuver", 20, highYield = true),

        // External & Middle Ear
        q("ent_em_1", Subject.ENT, "External & Middle Ear", QuestionType.LAQ, "Acute suppurative otitis media (ASOM)", 40, highYield = true),
        q("ent_em_2", Subject.ENT, "External & Middle Ear", QuestionType.LAQ, "Secretory otitis media (Glue ear)", 35, highYield = true),
        q("ent_em_3", Subject.ENT, "External & Middle Ear", QuestionType.LAQ, "CSOM Atticoantral type", 45, highYield = true),
        q("ent_em_4", Subject.ENT, "External & Middle Ear", QuestionType.LAQ, "CSOM Tubotympanic type", 40, highYield = true),
        q("ent_em_5", Subject.ENT, "External & Middle Ear", QuestionType.LAQ, "Acute coalescent mastoiditis", 40, highYield = true),
        q("ent_em_6", Subject.ENT, "External & Middle Ear", QuestionType.SAQ, "Otomycosis", 15),
        q("ent_em_7", Subject.ENT, "External & Middle Ear", QuestionType.SAQ, "Hematoma auris", 15),
        q("ent_em_8", Subject.ENT, "External & Middle Ear", QuestionType.SAQ, "Malignant otitis externa", 25, highYield = true),
        q("ent_em_9", Subject.ENT, "External & Middle Ear", QuestionType.SAQ, "Keratosis obturans", 15),
        q("ent_em_10", Subject.ENT, "External & Middle Ear", QuestionType.SAQ, "Furunculosis", 15),
        q("ent_em_11", Subject.ENT, "External & Middle Ear", QuestionType.SAQ, "Wax (cerumen)", 15),
        q("ent_em_12", Subject.ENT, "External & Middle Ear", QuestionType.SAQ, "Eustachian tube anatomy & function", 20),
        q("ent_em_13", Subject.ENT, "External & Middle Ear", QuestionType.SAQ, "Myringotomy", 20, highYield = true),
        q("ent_em_14", Subject.ENT, "External & Middle Ear", QuestionType.SAQ, "Tympanic membrane perforations", 20),
        q("ent_em_15", Subject.ENT, "External & Middle Ear", QuestionType.SAQ, "Cholesteatoma (theories, C/F, management)", 30, highYield = true),
        q("ent_em_16", Subject.ENT, "External & Middle Ear", QuestionType.SAQ, "Tubercular otitis media", 15),
        q("ent_em_17", Subject.ENT, "External & Middle Ear", QuestionType.SAQ, "Complications of otitis media (Lateral sinus thrombosis, Bezold's abscess, Petrositis, Gradenigo's syndrome, Acute mastoiditis & cortical mastoidectomy)", 35, highYield = true),

        // Inner Ear, Facial Nerve & Rehabilitation
        q("ent_if_1", Subject.ENT, "Inner Ear, Facial Nerve & Rehabilitation", QuestionType.LAQ, "Otosclerosis (etiopathogenesis, C/F, types, D/d, investigations, treatment)", 45, highYield = true),
        q("ent_if_2", Subject.ENT, "Inner Ear, Facial Nerve & Rehabilitation", QuestionType.LAQ, "Meniere's disease", 40, highYield = true),
        q("ent_if_3", Subject.ENT, "Inner Ear, Facial Nerve & Rehabilitation", QuestionType.LAQ, "Acoustic neuroma (origin, C/F, investigations, management, cochlear vs retrocochlear loss)", 45, highYield = true),
        q("ent_if_4", Subject.ENT, "Inner Ear, Facial Nerve & Rehabilitation", QuestionType.SAQ, "Carhart's notch & Schwartze's sign", 20, highYield = true),
        q("ent_if_5", Subject.ENT, "Inner Ear, Facial Nerve & Rehabilitation", QuestionType.SAQ, "Intratemporal course of facial nerve", 25, highYield = true),
        q("ent_if_6", Subject.ENT, "Inner Ear, Facial Nerve & Rehabilitation", QuestionType.SAQ, "Bell's palsy", 25, highYield = true),
        q("ent_if_7", Subject.ENT, "Inner Ear, Facial Nerve & Rehabilitation", QuestionType.SAQ, "Electrodiagnostic & topodiagnostic tests of facial nerve", 25),
        q("ent_if_8", Subject.ENT, "Inner Ear, Facial Nerve & Rehabilitation", QuestionType.SAQ, "Ramsay Hunt syndrome", 20),
        q("ent_if_9", Subject.ENT, "Inner Ear, Facial Nerve & Rehabilitation", QuestionType.SAQ, "Frey's syndrome", 15),
        q("ent_if_10", Subject.ENT, "Inner Ear, Facial Nerve & Rehabilitation", QuestionType.SAQ, "Glomus tumor", 20),
        q("ent_if_11", Subject.ENT, "Inner Ear, Facial Nerve & Rehabilitation", QuestionType.SAQ, "National Program for Prevention & Control of Deafness (NPPCD)", 20),
        q("ent_if_12", Subject.ENT, "Inner Ear, Facial Nerve & Rehabilitation", QuestionType.SAQ, "Cochlear implants & BAHA", 25, highYield = true),
        q("ent_if_13", Subject.ENT, "Inner Ear, Facial Nerve & Rehabilitation", QuestionType.SAQ, "Otalgia & Tinnitus", 20)
    )
}
