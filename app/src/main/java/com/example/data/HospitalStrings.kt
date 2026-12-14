package com.example.data

import com.example.model.AppLanguage
import com.example.model.BilingualText

object HospitalStrings {
  // Brand & Top Bar
  val appName = BilingualText("SevaCare", "સેવાકેર")
  val hospitalSubtitle = BilingualText("Hospital Helper", "હોસ્પિટલ હેલ્પર")

  // Bottom Navigation (4 big tabs)
  val navHome = BilingualText("Home", "હોમ")
  val navBookToken = BilingualText("Book Token", "ટોકન બુક")
  val navCostSchemes = BilingualText("Cost & Schemes", "ખર્ચ • યોજના")
  val navEmergency = BilingualText("Emergency", "ઈમરજન્સી")

  // Home Screen
  val welcomeHeading = BilingualText("How can we help you today?", "આજે અમે તમને કેવી રીતે મદદ કરીએ?")
  val welcomeSub = BilingualText("Simple hospital guide • No waiting lines", "સરળ હોસ્પિટલ માર્ગદર્શન • લાઈન વગર")
  val emergencyBannerTitle = BilingualText("EMERGENCY & LIVE BEDS", "ઈમરજન્સી અને ખાલી બેડ")
  val emergencyBannerSub = BilingualText("Check ICU / Oxygen beds or call 108 Ambulance", "ICU / ઓક્સિજન બેડ જુઓ અથવા 108 એમ્બ્યુલન્સ બોલાવો")
  val call108Short = BilingualText("Call 108", "108 કૉલ")
  val openEmergency = BilingualText("View Beds", "બેડ જુઓ")

  val yourLiveToken = BilingualText("YOUR LIVE OPD TOKEN", "તમારો લાઈવ ઓપીડી ટોકન")
  val yourTokenLabel = BilingualText("Your Token", "તમારો ટોકન")
  val currentTokenLabel = BilingualText("Current Token", "ચાલુ ટોકન")
  val noTokenYetTitle = BilingualText("Need to see a doctor?", "ડૉક્ટરને બતાવવું છે?")
  val noTokenYetSub = BilingualText("Book your OPD token in just 2 easy taps", "માત્ર ૨ ક્લિકમાં ઓપીડી ટોકન બુક કરો")
  val bookNowCta = BilingualText("Book OPD Token", "ટોકન બુક કરો")
  val trackQueueCta = BilingualText("Open Tracker", "લાઈવ સ્ટેટસ જુઓ")

  val quickServicesTitle = BilingualText("Quick Services", "ઝડપી સેવાઓ")
  val tileBookToken = BilingualText("Book OPD Token", "ઓપીડી ટોકન")
  val tileBookTokenSub = BilingualText("2-click queue number", "૨ ક્લિકમાં નંબર લો")
  val tileCostList = BilingualText("Cost Estimator", "સારવારનો ખર્ચ")
  val tileCostListSub = BilingualText("Clear fees & test prices", "ચોખ્ખો ભાવ અને બિલ")
  val tilePmjay = BilingualText("Ayushman Card", "આયુષ્માન કાર્ડ")
  val tilePmjaySub = BilingualText("PMJAY free check", "PMJAY મફત તપાસ")
  val tileFeedback = BilingualText("Feedback / Help", "ફરિયાદ / પ્રતિભાવ")
  val tileFeedbackSub = BilingualText("Rate or report an issue", "અનુભવ કે ફરિયાદ લખો")

  // OPD Token Booking & Tracker
  val opdScreenTitle = BilingualText("OPD Token & Live Queue", "ઓપીડી ટોકન અને લાઈવ લાઈન")
  val step1ChooseDept = BilingualText("Step 1: Tap a Department", "પગલું ૧: વિભાગ પસંદ કરો")
  val step2ChooseSlot = BilingualText("Step 2: Pick Time & Confirm", "પગલું ૨: સમય પસંદ કરી બુક કરો")
  val patientNameOptional = BilingualText("Patient Name (Optional)", "દર્દીનું નામ (મરજિયાત)")
  val patientNamePlaceholder = BilingualText("e.g. Rameshbhai Patel", "દા.ત. રમેશભાઈ પટેલ")
  val confirmGetToken = BilingualText("Confirm & Get Token", "કન્ફર્મ કરો અને ટોકન લો")
  val roomPrefix = BilingualText("Room", "રૂમ")
  val activeTokensTitle = BilingualText("Your Active Tokens", "તમારા ચાલુ ટોકન")
  val patientsAhead = BilingualText("patients ahead", "દર્દીઓ આગળ છે")
  val estWaitPrefix = BilingualText("Est. wait:", "અંદાજિત સમય:")
  val minsSuffix = BilingualText("mins", "મિનિટ")
  val yourTurnNow = BilingualText("It is YOUR TURN! Please go to", "તમારો વારો આવી ગયો છે! કૃપા કરીને જાઓ")
  val refreshQueue = BilingualText("Update Queue", "નંબર અપડેટ કરો")
  val cancelToken = BilingualText("Cancel", "રદ કરો")
  val tokenBookedToast = BilingualText("Token booked successfully!", "તમારો ટોકન સફળતાપૂર્વક બુક થઈ ગયો છે!")
  val bookAnotherDept = BilingualText("Book Another Department", "બીજા વિભાગનો ટોકન બુક કરો")

  // Cost Estimator & PMJAY Checker
  val costTabTitle = BilingualText("Price List & Bill", "ખર્ચ અંદાજ")
  val pmjayTabTitle = BilingualText("Ayushman (PMJAY)", "આયુષ્માન (PMJAY)")
  val costTransparentBanner = BilingualText(
    "100% Transparent Rates • No Hidden Charges",
    "૧૦૦% પારદર્શક દર • કોઈ છૂપો ચાર્જ નહીં",
  )
  val tapToAddBill = BilingualText(
    "Tap + on any service to calculate your estimated bill",
    "તમારું અંદાજિત બિલ જાણવા માટે સેવા પસંદ કરો",
  )
  val addBtn = BilingualText("Add", "ઉમેરો")
  val addedBtn = BilingualText("Added", "ઉમેરેલ")
  val estimatedTotal = BilingualText("Estimated Bill", "અંદાજિત કુલ બિલ")
  val itemsSelected = BilingualText("selected", "પસંદ કરેલ")
  val clearAll = BilingualText("Clear", "સાફ કરો")

  val pmjaySearchHint = BilingualText(
    "Search treatment (e.g. Cataract, Heart, Dialysis)",
    "સારવાર શોધો (દા.ત. મોતિયો, હૃદય, ડાયાલિસિસ)",
  )
  val pmjayHelplineBanner = BilingualText(
    "PMJAY-MA Gujarat covers up to ₹10 Lakh/year cashless",
    "ગુજરાતમાં PMJAY-MA હેઠળ વાર્ષિક ₹૧૦ લાખ સુધી કેશલેસ સારવાર",
  )
  val usualPrivateCost = BilingualText("Without card approx:", "કાર્ડ વગર અંદાજિત ખર્ચ:")
  val noMatchingTreatment = BilingualText(
    "No exact match found. Call Ayushman Desk (14555) to verify your treatment.",
    "કોઈ પરિણામ મળ્યું નથી. માહિતી માટે આયુષ્માન હેલ્પલાઇન 14555 પર કૉલ કરો.",
  )
  val callPmjayHelpline = BilingualText("Call 14555 Helpline", "14555 પર કૉલ કરો")
  val requiredDocsTitle = BilingualText("Required Documents Checklist", "જરૂરી દસ્તાવેજોની યાદી")
  val docsReadyLabel = BilingualText("documents ready", "દસ્તાવેજો તૈયાર છે")

  // Emergency & Bed Availability
  val emergencyScreenTitle = BilingualText("Emergency & Live Beds", "ઈમરજન્સી અને ખાલી બેડ")
  val callAmbulanceBig = BilingualText("CALL 108 AMBULANCE", "108 એમ્બ્યુલન્સ બોલાવો")
  val callAmbulanceSub = BilingualText("Free 24x7 Emergency Ambulance • 1-Tap Dial", "૨૪ કલાક મફત એમ્બ્યુલન્સ • ૧ ક્લિકમાં કૉલ")
  val callHospitalDesk = BilingualText("Hospital Emergency Desk (102)", "હોસ્પિટલ ઈમરજન્સી ડેસ્ક (102)")
  val callBloodBank = BilingualText("Health & Blood Helpline (104)", "આરોગ્ય અને બ્લડ હેલ્પલાઇન (104)")
  val liveBedsTitle = BilingualText("Live Bed Availability", "અત્યારના ખાલી બેડની માહિતી")
  val lastUpdatedLabel = BilingualText("Updated", "અપડેટ સમય")
  val refreshBeds = BilingualText("Refresh", "રિફ્રેશ")
  val bedsAvailableWord = BilingualText("Available", "ખાલી બેડ")
  val ofTotalWord = BilingualText("of", "કુલ")
  val statusGood = BilingualText("Available", "ઉપલબ્ધ")
  val statusLimited = BilingualText("Few Left", "ઓછા બાકી")

  // Feedback & Complaint Box
  val feedbackTitle = BilingualText("Feedback & Complaint Box", "ફરિયાદ અને પ્રતિભાવ પેટી")
  val feedbackSub = BilingualText(
    "Your voice helps us keep care honest and clean.",
    "તમારો પ્રતિભાવ હોસ્પિટલ સેવા વધુ સારી બનાવવામાં મદદ કરે છે.",
  )
  val rateExperience = BilingualText("1. Rate your hospital visit", "૧. તમારો અનુભવ કેવો રહ્યો?")
  val selectIssues = BilingualText("2. Any problem? Tap below (Optional)", "૨. કોઈ તકલીફ પડી? નીચે પસંદ કરો")
  val addNoteOrVoice = BilingualText("3. Speak or write a short note", "૩. બોલીને અથવા લખીને જણાવો")
  val speakVoiceBtn = BilingualText("Tap & Speak", "બોલીને લખો")
  val notePlaceholder = BilingualText("Write here or tap microphone...", "અહીં લખો અથવા માઈક દબાવીને બોલો...")
  val submitFeedbackBtn = BilingualText("Submit Feedback", "ફરિયાદ / પ્રતિભાવ મોકલો")
  val feedbackSavedTitle = BilingualText("Thank you! Report Saved", "આભાર! તમારી નોંધ લેવાઈ ગઈ છે")
  val referenceIdLabel = BilingualText("Reference No:", "સંદર્ભ નંબર:")
  val recentReportsTitle = BilingualText("Your Submitted Reports", "તમારી મોકલેલી ફરિયાદો")
  val voiceUnavailableMsg = BilingualText(
    "Voice typing is not available on this device. You can type or tap the checkboxes.",
    "આ ફોનમાં વોઈસ ટાઈપિંગ ઉપલબ્ધ નથી. તમે લખીને અથવા બોક્સ પસંદ કરીને મોકલી શકો છો.",
  )
  val pickRatingWarning = BilingualText(
    "Please tap a star rating first.",
    "કૃપા કરીને પહેલા સ્ટાર રેટિંગ પસંદ કરો.",
  )

  fun ratingLabel(stars: Int, language: AppLanguage): String = when (stars) {
    1 -> BilingualText("Very Poor", "ખૂબ ખરાબ")
    2 -> BilingualText("Needs Improvement", "સુધારો જરૂરી")
    3 -> BilingualText("Okay", "ઠીક છે")
    4 -> BilingualText("Good", "સારું")
    5 -> BilingualText("Very Good", "ખૂબ સરસ")
    else -> BilingualText("Tap a star to rate", "રેટિંગ આપવા સ્ટાર દબાવો")
  }.resolve(language)
}
