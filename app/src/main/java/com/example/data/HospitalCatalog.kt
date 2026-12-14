package com.example.data

import com.example.model.BedCategory
import com.example.model.BedStatus
import com.example.model.BilingualText
import com.example.model.ComplaintOption
import com.example.model.CostCategory
import com.example.model.CostItem
import com.example.model.CoverageStatus
import com.example.model.Department
import com.example.model.DepartmentIconKey
import com.example.model.DocumentRequirement
import com.example.model.PmjayTreatment

object HospitalCatalog {

  val departments: List<Department> = listOf(
    Department(
      id = "general",
      name = BilingualText("General Medicine", "જનરલ / સામાન્ય રોગ"),
      subtitle = BilingualText("Fever, Cold, BP, Sugar", "તાવ, શરદી, બીપી, શુગર"),
      roomNumber = "102",
      doctorName = BilingualText("Dr. Rajesh Patel", "ડૉ. રાજેશ પટેલ"),
      baseCurrentToken = 8,
      avgMinutesPerPatient = 5,
      iconKey = DepartmentIconKey.GENERAL,
    ),
    Department(
      id = "ortho",
      name = BilingualText("Orthopedics", "હાડકાં વિભાગ (ઓર્થો)"),
      subtitle = BilingualText("Bone, Joint & Back Pain", "હાડકાં, સાંધા અને કમરનો દુખાવો"),
      roomNumber = "108",
      doctorName = BilingualText("Dr. Meena Shah", "ડૉ. મીના શાહ"),
      baseCurrentToken = 5,
      avgMinutesPerPatient = 7,
      iconKey = DepartmentIconKey.ORTHO,
    ),
    Department(
      id = "dental",
      name = BilingualText("Dental", "દાંત વિભાગ"),
      subtitle = BilingualText("Toothache, Cleaning, Filling", "દાંતનો દુખાવો, સફાઈ"),
      roomNumber = "204",
      doctorName = BilingualText("Dr. Kiran Desai", "ડૉ. કિરણ દેસાઈ"),
      baseCurrentToken = 6,
      avgMinutesPerPatient = 8,
      iconKey = DepartmentIconKey.DENTAL,
    ),
    Department(
      id = "eye",
      name = BilingualText("Eye Care", "આંખ વિભાગ"),
      subtitle = BilingualText("Vision Check & Cataract", "આંખની તપાસ અને મોતિયો"),
      roomNumber = "209",
      doctorName = BilingualText("Dr. Nisha Mehta", "ડૉ. નિશા મહેતા"),
      baseCurrentToken = 11,
      avgMinutesPerPatient = 6,
      iconKey = DepartmentIconKey.EYE,
    ),
    Department(
      id = "pediatric",
      name = BilingualText("Child Care", "બાળ રોગ વિભાગ"),
      subtitle = BilingualText("Children Health & Vaccines", "બાળકોની સારવાર અને રસી"),
      roomNumber = "105",
      doctorName = BilingualText("Dr. Amit Joshi", "ડૉ. અમિત જોશી"),
      baseCurrentToken = 9,
      avgMinutesPerPatient = 6,
      iconKey = DepartmentIconKey.PEDIATRIC,
    ),
    Department(
      id = "gynec",
      name = BilingualText("Women Care", "સ્ત્રી રોગ વિભાગ"),
      subtitle = BilingualText("Maternity & Women Health", "પ્રસૂતિ અને સ્ત્રી સ્વાસ્થ્ય"),
      roomNumber = "201",
      doctorName = BilingualText("Dr. Priya Parmar", "ડૉ. પ્રિયા પરમાર"),
      baseCurrentToken = 4,
      avgMinutesPerPatient = 8,
      iconKey = DepartmentIconKey.GYNECOLOGY,
    ),
  )

  fun findDepartment(id: String): Department =
    departments.firstOrNull { it.id == id } ?: departments.first()

  val costItems: List<CostItem> = listOf(
    CostItem(
      id = "opd_general",
      name = BilingualText("General OPD Consultation", "જનરલ ઓપીડી તપાસ ફી"),
      category = CostCategory.DOCTOR,
      priceInr = 50,
      unitNote = BilingualText("Per visit • Case paper included", "પ્રતિ મુલાકાત • કેસ પેપર સાથે"),
    ),
    CostItem(
      id = "opd_specialist",
      name = BilingualText("Specialist Doctor Visit", "નિષ્ણાત ડૉક્ટર તપાસ ફી"),
      category = CostCategory.DOCTOR,
      priceInr = 150,
      unitNote = BilingualText("Ortho, Eye, Dental, Child, Women", "ઓર્થો, આંખ, દાંત, બાળ, સ્ત્રી રોગ"),
    ),
    CostItem(
      id = "emergency_consult",
      name = BilingualText("Emergency Doctor Checkup", "ઈમરજન્સી ડૉક્ટર તપાસ"),
      category = CostCategory.DOCTOR,
      priceInr = 200,
      unitNote = BilingualText("24x7 Emergency ward", "૨૪ કલાક ઈમરજન્સી વોર્ડ"),
    ),
    CostItem(
      id = "lab_cbc",
      name = BilingualText("Complete Blood Test (CBC)", "લોહીની સંપૂર્ણ તપાસ (CBC)"),
      category = CostCategory.LAB,
      priceInr = 200,
      unitNote = BilingualText("Report in 2 hours", "૨ કલાકમાં રિપોર્ટ"),
    ),
    CostItem(
      id = "lab_sugar",
      name = BilingualText("Blood Sugar Test", "ડાયાબિટીસ / શુગર ટેસ્ટ"),
      category = CostCategory.LAB,
      priceInr = 80,
      unitNote = BilingualText("Fasting or Random", "ખાલી પેટે અથવા જમ્યા પછી"),
    ),
    CostItem(
      id = "lab_xray",
      name = BilingualText("Digital X-Ray", "ડિજિટલ એક્સ-રે (X-Ray)"),
      category = CostCategory.LAB,
      priceInr = 300,
      unitNote = BilingualText("Chest, Limb or Spine", "છાતી, હાથ-પગ અથવા કમર"),
    ),
    CostItem(
      id = "lab_sonography",
      name = BilingualText("Sonography (Ultrasound)", "સોનોગ્રાફી (Ultrasound)"),
      category = CostCategory.LAB,
      priceInr = 700,
      unitNote = BilingualText("Abdomen or Pregnancy scan", "પેટ અથવા ગર્ભાવસ્થા તપાસ"),
    ),
    CostItem(
      id = "lab_ecg",
      name = BilingualText("Heart ECG Test", "હૃદયની પટ્ટી (ECG)"),
      category = CostCategory.LAB,
      priceInr = 150,
      unitNote = BilingualText("Instant report", "તરત જ રિપોર્ટ"),
    ),
    CostItem(
      id = "room_general",
      name = BilingualText("General Ward Bed", "જનરલ વોર્ડ બેડ"),
      category = CostCategory.ROOM,
      priceInr = 300,
      unitNote = BilingualText("Per day • Nursing care included", "પ્રતિ દિવસ • નર્સિંગ સેવા સાથે"),
    ),
    CostItem(
      id = "room_semiprivate",
      name = BilingualText("Semi-Private Room", "સેમી-પ્રાઇવેટ રૂમ"),
      category = CostCategory.ROOM,
      priceInr = 1200,
      unitNote = BilingualText("Per day • 2-bed AC room", "પ્રતિ દિવસ • ૨ બેડ એસી રૂમ"),
    ),
    CostItem(
      id = "room_icu",
      name = BilingualText("ICU Bed Charge", "આઈસીયુ (ICU) બેડ ચાર્જ"),
      category = CostCategory.ROOM,
      priceInr = 3500,
      unitNote = BilingualText("Per day • 24x7 monitor & oxygen", "પ્રતિ દિવસ • ૨૪ કલાક મોનિટર"),
    ),
  )

  val pmjayTreatments: List<PmjayTreatment> = listOf(
    PmjayTreatment(
      id = "cataract",
      name = BilingualText("Cataract Eye Surgery", "આંખના મોતિયાનું ઓપરેશન"),
      searchKeywords = "eye cataract motiyo lens vision આંખ મોતિયો",
      status = CoverageStatus.COVERED,
      schemeBadge = BilingualText("FREE under PMJAY-MA", "આયુષ્માન (PMJAY-MA) માં મફત"),
      coverageNote = BilingualText(
        "100% cashless surgery + foldable lens + medicines covered up to ₹10 Lakh/year.",
        "૧૦૦% કેશલેસ ઓપરેશન, લેન્સ અને દવાઓ મફત (વાર્ષિક ₹૧૦ લાખ સુધી).",
      ),
      typicalCostWithoutCard = 18000,
    ),
    PmjayTreatment(
      id = "dialysis",
      name = BilingualText("Kidney Dialysis", "કિડની ડાયાલિસિસ"),
      searchKeywords = "kidney dialysis renal કિડની ડાયાલિસિસ",
      status = CoverageStatus.COVERED,
      schemeBadge = BilingualText("FREE under PMJAY-MA", "આયુષ્માન (PMJAY-MA) માં મફત"),
      coverageNote = BilingualText(
        "Cashless hemodialysis sessions and basic lab checks fully covered.",
        "કેશલેસ ડાયાલિસિસ અને જરૂરી લેબ તપાસ સંપૂર્ણપણે મફત.",
      ),
      typicalCostWithoutCard = 2500,
    ),
    PmjayTreatment(
      id = "heart_angioplasty",
      name = BilingualText("Heart Angioplasty / Stent", "હૃદયની એન્જીયોપ્લાસ્ટી / સ્ટેન્ટ"),
      searchKeywords = "heart cardiac angioplasty bypass stent હૃદય સ્ટેન્ટ",
      status = CoverageStatus.COVERED,
      schemeBadge = BilingualText("FREE under PMJAY-MA", "આયુષ્માન (PMJAY-MA) માં મફત"),
      coverageNote = BilingualText(
        "Angiography, stent placement, and ICU stay fully covered cashless.",
        "એન્જીયોગ્રાફી, સ્ટેન્ટ અને ICU રોકાણ સંપૂર્ણ કેશલેસ.",
      ),
      typicalCostWithoutCard = 120000,
    ),
    PmjayTreatment(
      id = "knee_replacement",
      name = BilingualText("Knee & Joint Replacement", "ઘૂંટણ અને સાંધા બદલવાનું ઓપરેશન"),
      searchKeywords = "knee ortho bone joint fracture replacement ઘૂંટણ હાડકાં સાંધા",
      status = CoverageStatus.COVERED,
      schemeBadge = BilingualText("FREE under PMJAY-MA", "આયુષ્માન (PMJAY-MA) માં મફત"),
      coverageNote = BilingualText(
        "Implant, surgery, hospital stay, and physiotherapy covered.",
        "ઈમ્પ્લાન્ટ, ઓપરેશન, રૂમ અને ફિઝિયોથેરાપી આવરી લેવાય છે.",
      ),
      typicalCostWithoutCard = 95000,
    ),
    PmjayTreatment(
      id = "maternity_delivery",
      name = BilingualText("Normal & C-Section Delivery", "નોર્મલ અને સિઝેરિયન પ્રસૂતિ"),
      searchKeywords = "delivery pregnancy maternity c-section mother પ્રસૂતિ સુવાવડ",
      status = CoverageStatus.COVERED,
      schemeBadge = BilingualText("FREE under PMJAY-MA", "આયુષ્માન (PMJAY-MA) માં મફત"),
      coverageNote = BilingualText(
        "Delivery charges, newborn care, and 3-day hospital stay covered.",
        "પ્રસૂતિ ખર્ચ, નવજાત શિશુની સંભાળ અને ૩ દિવસનું રોકાણ મફત.",
      ),
      typicalCostWithoutCard = 25000,
    ),
    PmjayTreatment(
      id = "appendix_hernia",
      name = BilingualText("Appendix / Gallbladder / Hernia", "એપેન્ડિક્સ / પથરી / હર્નિયા ઓપરેશન"),
      searchKeywords = "appendix stone gallbladder hernia surgery પથરી એપેન્ડિક્સ હર્નિયા",
      status = CoverageStatus.COVERED,
      schemeBadge = BilingualText("FREE under PMJAY-MA", "આયુષ્માન (PMJAY-MA) માં મફત"),
      coverageNote = BilingualText(
        "General surgery, anesthesia, medicines, and follow-up covered.",
        "ઓપરેશન, દવાઓ અને હોસ્પિટલ રોકાણ સંપૂર્ણ મફત.",
      ),
      typicalCostWithoutCard = 35000,
    ),
    PmjayTreatment(
      id = "opd_tests",
      name = BilingualText("Routine OPD Blood Test & X-Ray", "સામાન્ય ઓપીડી બ્લડ ટેસ્ટ અને એક્સ-રે"),
      searchKeywords = "blood test x-ray xray sonography opd checkup ટેસ્ટ એક્સ-રે",
      status = CoverageStatus.PARTIAL,
      schemeBadge = BilingualText("Admitted Patients Only", "દાખલ દર્દીઓ માટે જ મફત"),
      coverageNote = BilingualText(
        "Free when admitted under PMJAY. For walk-in OPD, low government rates apply (₹80–₹300).",
        "દાખલ થવા પર મફત. સામાન્ય ઓપીડી માટે ઓછો સરકારી દર (₹૮૦–₹૩૦૦) લાગુ પડે છે.",
      ),
      typicalCostWithoutCard = 300,
    ),
  )

  val quickPmjayChips: List<Pair<String, BilingualText>> = listOf(
    "cataract" to BilingualText("Cataract", "મોતિયો"),
    "heart" to BilingualText("Heart", "હૃદય"),
    "dialysis" to BilingualText("Dialysis", "ડાયાલિસિસ"),
    "knee" to BilingualText("Knee/Bone", "ઘૂંટણ"),
    "delivery" to BilingualText("Delivery", "પ્રસૂતિ"),
    "blood" to BilingualText("Lab/X-Ray", "ટેસ્ટ"),
  )

  val requiredDocuments: List<DocumentRequirement> = listOf(
    DocumentRequirement(
      id = "doc_pmjay",
      title = BilingualText("Ayushman / PMJAY-MA Card", "આયુષ્માન / મા (MA) કાર્ડ"),
      subtitle = BilingualText("Original card or e-KYC printout", "અસલ કાર્ડ અથવા પ્રિન્ટઆઉટ"),
    ),
    DocumentRequirement(
      id = "doc_aadhaar",
      title = BilingualText("Aadhaar Card", "આધાર કાર્ડ"),
      subtitle = BilingualText("Patient's original Aadhaar for verification", "દર્દીનું અસલ આધાર કાર્ડ"),
    ),
    DocumentRequirement(
      id = "doc_ration",
      title = BilingualText("Ration Card", "રેશન કાર્ડ"),
      subtitle = BilingualText("Required for family verification in Gujarat", "કુટુંબની ચકાસણી માટે જરૂરી"),
    ),
    DocumentRequirement(
      id = "doc_reports",
      title = BilingualText("Doctor's Note & Old Reports", "ડૉક્ટરની ચિઠ્ઠી અને જૂના રિપોર્ટ"),
      subtitle = BilingualText("Blood reports, X-Ray, or prescription", "લોહીના રિપોર્ટ, એક્સ-રે કે ચિઠ્ઠી"),
    ),
    DocumentRequirement(
      id = "doc_mobile",
      title = BilingualText("Aadhaar-Linked Mobile Phone", "આધાર સાથે જોડાયેલ મોબાઈલ"),
      subtitle = BilingualText("Needed for quick OTP approval at Ayushman desk", "આયુષ્માન ડેસ્ક પર OTP માટે"),
    ),
  )

  val initialBeds: List<BedStatus> = listOf(
    BedStatus(
      category = BedCategory.GENERAL,
      title = BilingualText("General Ward Beds", "જનરલ વોર્ડ બેડ"),
      subtitle = BilingualText("24x7 nursing & doctor rounds", "૨૪ કલાક નર્સિંગ અને ડૉક્ટર તપાસ"),
      availableBeds = 18,
      totalBeds = 40,
      wardLocation = BilingualText("Ground Floor • Wing A", "ગ્રાઉન્ડ ફ્લોર • વિંગ A"),
    ),
    BedStatus(
      category = BedCategory.ICU,
      title = BilingualText("ICU Critical Beds", "ICU (આઈસીયુ) બેડ"),
      subtitle = BilingualText("Ventilator & continuous cardiac monitor", "વેન્ટિલેટર અને હાર્ટ મોનિટર સાથે"),
      availableBeds = 4,
      totalBeds = 14,
      wardLocation = BilingualText("1st Floor • Emergency Block", "પહેલો માળ • ઈમરજન્સી બ્લોક"),
    ),
    BedStatus(
      category = BedCategory.OXYGEN,
      title = BilingualText("Oxygen Support Beds", "ઓક્સિજન બેડ"),
      subtitle = BilingualText("Central piped oxygen supply", "સેન્ટ્રલ ઓક્સિજન સુવિધા સાથે"),
      availableBeds = 9,
      totalBeds = 24,
      wardLocation = BilingualText("1st Floor • Wing B", "પહેલો માળ • વિંગ B"),
    ),
  )

  val complaintOptions: List<ComplaintOption> = listOf(
    ComplaintOption(
      id = "overcharging",
      label = BilingualText("Overcharging / Extra Bill", "વધારે બિલ / પૈસાની ફરિયાદ"),
    ),
    ComplaintOption(
      id = "staff_behavior",
      label = BilingualText("Staff Behavior", "સ્ટાફનું વર્તન"),
    ),
    ComplaintOption(
      id = "cleanliness",
      label = BilingualText("Cleanliness Issue", "સ્વચ્છતાનો અભાવ"),
    ),
    ComplaintOption(
      id = "long_wait",
      label = BilingualText("Long Waiting Time", "વધારે રાહ જોવી પડી"),
    ),
    ComplaintOption(
      id = "medicine_issue",
      label = BilingualText("Medicine Not Available", "દવા ઉપલબ્ધ ન હતી"),
    ),
  )
}
