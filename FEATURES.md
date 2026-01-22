 # Luna Sleep - Feature Specifications

## 📋 Document Purpose
This document provides detailed specifications for all features—implemented and planned—for the Luna Sleep app.

---

## ✅ IMPLEMENTED FEATURES (MVP v1.0)

### F-001: User Onboarding
**Status:** ✅ Complete  
**Priority:** Critical  
**User Story:** As a first-time user, I want to set up my profile so the app can provide personalized insights.

**Acceptance Criteria:**
- ✅ 5-step onboarding flow
- ✅ Optional name input
- ✅ Cycle tracking opt-in/opt-out
- ✅ Life stage selection (6 options)
- ✅ Cycle length customization (21-45 days)
- ✅ Period length customization (2-10 days)
- ✅ Sleep goal slider (5-10 hours)
- ✅ Privacy education screen
- ✅ Progress indicator
- ✅ Back navigation on all steps except first
- ✅ Data persisted to database on completion

**Technical Implementation:**
- File: `OnboardingScreen.kt`
- ViewModel: `OnboardingViewModel.kt`
- Database: Updates `user_profile` table
- Navigation: Redirect to main app after completion

**Edge Cases Handled:**
- ✅ Cycle tracking disabled → skip cycle details step gracefully
- ✅ No name entered → use null (app works without name)

---

### F-002: Home Dashboard
**Status:** ✅ Complete  
**Priority:** Critical  
**User Story:** As a user, I want to see my sleep summary and cycle information at a glance.

**Acceptance Criteria:**
- ✅ Time-based greeting ("Good Morning/Afternoon/Evening")
- ✅ Sleep tracking card with dual states:
  - Active tracking: Show start time and stop button
  - Inactive: Show last night's sleep summary with quality score
- ✅ Cycle phase card (if tracking enabled)
  - Shows current phase with description
  - Shows day of cycle
  - Color-coded by phase
- ✅ Insights feed showing 3-5 personalized insights
- ✅ Quick symptom log button
- ✅ Scroll functionality for long content

**Technical Implementation:**
- File: `HomeScreen.kt`
- ViewModel: `HomeViewModel.kt`
- Data Sources: Combines 3 repositories (Sleep, Cycle, Symptom)
- State Management: `HomeUiState` with loading flag

**UI Components:**
- `SleepTrackingCard()`: 20dp padding, rounded corners
- `CyclePhaseCard()`: Phase-specific background colors
- `InsightCard()`: Icon, title, description, optional advice

---

### F-003: Manual Sleep Tracking
**Status:** ✅ Complete  
**Priority:** Critical  
**User Story:** As a user, I want to track when I go to sleep and wake up.

**Acceptance Criteria:**
- ✅ Start tracking button creates session with current timestamp
- ✅ Active session indicator on home screen
- ✅ Stop tracking ends session and allows quality rating
- ✅ Only one active session at a time
- ✅ Session stored in database immediately

**Technical Implementation:**
- Repository method: `SleepRepository.startSleepSession()`
- Database: `sleep_sessions` table with nullable `endTime`
- Query: `getActiveSleepSession()` returns most recent null endTime

**Validation:**
- Cannot start new session if one is active
- End time must be after start time

**Future Enhancement:** Add quality rating dialog on stop

---

### F-004: Cycle Phase Tracking
**Status:** ✅ Complete  
**Priority:** High  
**User Story:** As a user, I want to see what phase of my cycle I'm in so I can understand hormonal impacts on my sleep.

**Acceptance Criteria:**
- ✅ 4 cycle phases: Menstrual, Follicular, Ovulatory, Luteal
- ✅ Each phase has description explaining sleep impacts
- ✅ Automatic phase calculation based on last period date
- ✅ Color-coded phase display
- ✅ Cycle day counter (Day 1 = first day of period)

**Technical Implementation:**
- Algorithm: `CycleRepository.calculateCyclePhase()`
- Calculation:
  ```
  Days 1-5: Menstrual
  Days 6-13: Follicular
  Days 14-16: Ovulatory
  Days 17-28: Luteal (adjusts to cycle length)
  ```
- Database: `cycle_data` table, one row per day
- Auto-population: 90 days from last period date

**Cycle Phase Descriptions:**
- **Menstrual:** "Progesterone and estrogen are low. Sleep may be lighter."
- **Follicular:** "Estrogen rising. Sleep quality often improves."
- **Ovulatory:** "Estrogen peaks. Generally good sleep, higher energy."
- **Luteal:** "Progesterone high, can cause night sweats and restless sleep."

---

### F-005: Symptom Logging
**Status:** ✅ Complete  
**Priority:** High  
**User Story:** As a user, I want to log symptoms I'm experiencing so I can see patterns over time.

**Acceptance Criteria:**
- ✅ 14 symptom types across 3 categories
- ✅ Emoji icon for each symptom
- ✅ Category grouping (Physical, Sleep-Related, Mental/Emotional)
- ✅ Severity selection (1-5 scale)
- ✅ Optional notes field
- ✅ One-tap symptom selection
- ✅ Confirmation and auto-navigate back after logging

**Symptom Types:**

**Physical:**
- 🎈 Bloating
- 😣 Cramps
- 💢 Breast Tenderness
- 🔥 Back Pain
- 🤢 Nausea
- 😴 Fatigue

**Sleep-Related:**
- 💦 Night Sweats
- 🌙 Insomnia
- 💭 Vivid Dreams
- 🔥 Hot Flashes

**Mental/Emotional:**
- 😔 Low Mood
- 😰 Anxious
- 😤 Irritable
- 🤕 Headache

**Technical Implementation:**
- File: `SymptomLogScreen.kt`
- ViewModel: `SymptomLogViewModel.kt`
- Database: `symptoms` table with timestamp
- UI: Card-based selection with visual feedback

---

### F-006: Insights Engine
**Status:** ✅ Complete (Basic Algorithm)  
**Priority:** High  
**User Story:** As a user, I want to receive personalized insights about how my cycle affects my sleep.

**Acceptance Criteria:**
- ✅ Generates 3-5 insights per view
- ✅ 4 insight types: Cycle Correlation, Symptom Pattern, Sleep Quality, Recommendation
- ✅ Each insight includes actionable advice
- ✅ Updates dynamically as new data is logged
- ✅ Phase-specific insights for all 4 cycle phases

**Insight Examples:**

**Cycle Correlation:**
> "You're in your luteal phase. Rising progesterone can increase body temperature and cause restless sleep or night sweats."
> 
> 💡 Keep your room cooler than usual (60-65°F), wear lighter sleepwear, and limit caffeine after noon.

**Symptom Pattern:**
> "You've logged night sweats 3 times recently. This can significantly impact sleep quality."
>
> 💡 Keep your bedroom cool (60-67°F), use breathable bedding, and consider discussing with your healthcare provider if this persists.

**Sleep Quality:**
> "Your average sleep quality over the past week is 58%. This is lower than optimal."
>
> 💡 Try establishing a consistent bedtime routine and avoiding screens 30 minutes before bed.

**Technical Implementation:**
- File: `InsightsEngine.kt`
- Algorithm: Pattern detection in recent data (7-20 days)
- Thresholds:
  - Night sweats: 3+ occurrences → trigger insight
  - Insomnia: 2+ occurrences → trigger insight
  - Sleep quality: <60% average → trigger insight

**Future Enhancement:** Machine learning for better pattern detection

---

### F-007: Bottom Navigation
**Status:** ✅ Complete  
**Priority:** High  
**User Story:** As a user, I want to navigate between different sections of the app easily.

**Acceptance Criteria:**
- ✅ 4 tabs: Home, Insights, Cycle, Settings
- ✅ Icon and label for each tab
- ✅ Active tab highlighting
- ✅ Persistent across navigation
- ✅ Home tab shows dashboard (implemented)
- ✅ Other tabs show placeholders (to be implemented)

**Technical Implementation:**
- File: `MainActivity.kt`
- Navigation: Compose Navigation
- State: `rememberSaveable` for tab selection

---

### F-008: Privacy-First Architecture
**Status:** ✅ Complete  
**Priority:** Critical  
**User Story:** As a user, I want my sensitive health data to be private and secure.

**Features:**
- ✅ 100% local storage (Room database)
- ✅ No network calls in MVP
- ✅ No third-party analytics
- ✅ Clear privacy messaging in onboarding
- ✅ No account creation required
- ✅ Data stays on device

**Privacy Features Explained in Onboarding:**
1. 📱 **Local Storage:** All data stays on device by default
2. 🔐 **Encrypted:** Sensitive information is protected
3. 👤 **Your Control:** Delete data anytime, no questions asked

**Future Privacy Enhancements:**
- Database encryption with SQLCipher
- Biometric app lock
- Optional cloud backup (encrypted)
- GDPR-compliant data export

---

## 🚧 PLANNED FEATURES (Future Releases)

### F-101: Audio-Based Sleep Tracking
**Status:** 🔴 Not Started  
**Priority:** High  
**Planned Release:** v2.0  
**User Story:** As a user, I want the app to automatically detect my sleep stages using my phone's microphone.

**Acceptance Criteria:**
- [ ] Request RECORD_AUDIO permission
- [ ] Sample audio at 30-second intervals
- [ ] Analyze frequency patterns to detect:
  - Movement (awake)
  - Breathing patterns (light sleep)
  - Deep silence (deep sleep)
  - REM indicators
- [ ] Display sleep stage graph in morning
- [ ] Update `SleepSession` with phase durations
- [ ] Battery-efficient implementation
- [ ] Option to disable audio tracking

**Technical Approach:**
- Use `AudioRecord` API
- Process audio locally (privacy)
- Run as foreground service with notification
- Store only metadata, not audio files
- ML model or algorithm for stage detection

**Challenges:**
- Accuracy without wearable sensors
- Battery consumption
- Background restrictions (Android 12+)
- Privacy concerns (microphone access)

**Estimated Effort:** 30-40 hours

---

### F-102: Smart Alarm
**Status:** 🔴 Not Started  
**Priority:** Medium  
**Planned Release:** v2.0  
**User Story:** As a user, I want to be woken up during light sleep so I feel more refreshed.

**Acceptance Criteria:**
- [ ] Set desired wake time and window (e.g., 6:30 AM ± 30 min)
- [ ] Monitor sleep stages in wake window
- [ ] Trigger alarm when light sleep detected
- [ ] Gentle alarm escalation
- [ ] Snooze functionality
- [ ] Multiple alarm support
- [ ] Custom alarm sounds

**Technical Approach:**
- Requires F-101 (audio tracking) first
- Use `AlarmManager` API
- Query current sleep stage in window
- Trigger when stage == LIGHT_SLEEP
- Fallback to end of window if no light sleep

**UI Components:**
- Alarm settings screen
- Time picker
- Window duration selector
- Sound selector
- Test alarm button

**Estimated Effort:** 12-15 hours (after F-101)

---

### F-103: Insights Dashboard with Charts
**Status:** 🔴 Not Started  
**Priority:** High  
**Planned Release:** v1.5  
**User Story:** As a user, I want to see visual charts of my sleep trends over time.

**Acceptance Criteria:**
- [ ] Line chart: Sleep quality over time (30 days)
- [ ] Bar chart: Average sleep by cycle phase
- [ ] Heatmap: Symptom frequency calendar
- [ ] Cycle overlay on sleep chart
- [ ] Tap data points for details
- [ ] Date range selector
- [ ] Export charts as images

**Chart Types:**

**1. Sleep Quality Line Chart**
- X-axis: Date
- Y-axis: Quality score (0-100)
- Overlay: Cycle phase background colors

**2. Sleep by Cycle Phase Bar Chart**
- X-axis: 4 cycle phases
- Y-axis: Average hours slept
- Comparison to goal line

**3. Symptom Heatmap**
- Calendar view
- Color intensity = symptom count
- Tap day for details

**Technical Implementation:**
- Library: MPAndroidChart (already added)
- Data: Aggregate from repositories
- ViewModel: `InsightsViewModel`
- Screen: `InsightsScreen.kt`

**Estimated Effort:** 10-12 hours

---

### F-104: Cycle Calendar View
**Status:** 🔴 Not Started  
**Priority:** High  
**Planned Release:** v1.5  
**User Story:** As a user, I want a calendar view showing my cycle phases and sleep quality.

**Acceptance Criteria:**
- [ ] Month calendar view
- [ ] Color-coded cycle phases
- [ ] Period day markers
- [ ] Sleep quality indicators (emoji or score)
- [ ] Symptom icons on days logged
- [ ] Tap day for detailed view
- [ ] Swipe between months
- [ ] Jump to today button
- [ ] Legend explaining colors

**UI Design:**
```
     January 2026
Mon Tue Wed Thu Fri Sat Sun
          1   2   3   4   5
🔴  🔴  🟢  🟢  🟢  🟢  🟢  <- Phase colors
😴  😊  😊  😴  😊  😊  😴  <- Sleep quality
💦      🤕              💦  <- Symptoms

🔴 Menstrual  🟢 Follicular
🟡 Ovulatory  🟣 Luteal
```

**Technical Implementation:**
- Custom Compose calendar
- Data: `CycleRepository` + `SleepRepository`
- Screen: `CycleCalendarScreen.kt`
- ViewModel: `CycleCalendarViewModel`

**Estimated Effort:** 12-15 hours

---

### F-105: Settings & Profile Management
**Status:** 🔴 Not Started  
**Priority:** Medium  
**Planned Release:** v1.5  
**User Story:** As a user, I want to update my profile and app preferences.

**Acceptance Criteria:**
- [ ] Edit name
- [ ] Update cycle information (length, last period)
- [ ] Change life stage
- [ ] Adjust sleep goals
- [ ] Toggle cycle tracking on/off
- [ ] Set preferred bedtime/wake time
- [ ] Notification preferences
- [ ] Export data (JSON/CSV)
- [ ] Delete all data
- [ ] App version info
- [ ] Privacy policy link
- [ ] About screen

**Sections:**

**Profile**
- Name, birth year (optional)
- Life stage selector

**Cycle Tracking**
- Enable/disable toggle
- Cycle length slider
- Period length slider
- Update last period date (date picker)

**Sleep Preferences**
- Goal sleep hours slider
- Preferred bedtime (time picker)
- Preferred wake time (time picker)

**Notifications**
- Bedtime reminder toggle
- Period prediction reminder toggle
- Insight notification toggle

**Data & Privacy**
- Export data button
- Delete all data (with confirmation)
- Privacy policy viewer

**Technical Implementation:**
- Screen: `SettingsScreen.kt`
- ViewModel: `SettingsViewModel`
- Update: `UserProfile` table

**Estimated Effort:** 8-10 hours

---

### F-106: Wearable Integration
**Status:** 🔴 Not Started  
**Priority:** Low  
**Planned Release:** v3.0  
**User Story:** As a user with a smartwatch, I want more accurate sleep tracking using heart rate and movement sensors.

**Acceptance Criteria:**
- [ ] Connect to Samsung Galaxy Watch
- [ ] Connect to Fitbit
- [ ] Import sleep stage data
- [ ] Import heart rate data
- [ ] Import steps/activity data
- [ ] Sync automatically
- [ ] Show connection status
- [ ] Handle disconnection gracefully

**Wearables to Support:**
1. Samsung Galaxy Watch (Wear OS)
2. Fitbit
3. Pixel Watch (future)

**Data Points from Wearable:**
- Sleep stages (light, deep, REM, awake)
- Heart rate
- Heart rate variability (HRV)
- Restlessness
- Time asleep
- Time awake

**Technical Implementation:**
- Samsung: Health Connect API
- Fitbit: Fitbit Web API
- Permissions: Health data access
- Background sync service

**Estimated Effort:** 40-50 hours (significant complexity)

---

### F-107: Sleep Sounds & Meditations
**Status:** 🔴 Not Started  
**Priority:** Low  
**Planned Release:** v2.5  
**User Story:** As a user, I want soothing sounds to help me fall asleep.

**Acceptance Criteria:**
- [ ] Library of 10+ sleep sounds
- [ ] 5+ guided sleep meditations
- [ ] Mix multiple sounds
- [ ] Volume control per sound
- [ ] Timer (e.g., fade out after 30 min)
- [ ] Play in background
- [ ] Download for offline use
- [ ] Female narrator for meditations

**Sound Categories:**
- White noise, rain, ocean waves, thunderstorm
- Forest sounds, fireplace, fan
- Binaural beats, pink noise

**Meditation Topics:**
- Body scan relaxation
- Breath focus
- Progressive muscle relaxation
- Cycle-specific meditations (e.g., "Luteal Phase Wind-Down")

**Technical Implementation:**
- Audio: `MediaPlayer` or `ExoPlayer`
- Files: Bundle or download from server
- Service: Foreground service for background play

**Estimated Effort:** 15-20 hours (+ content creation)

---

### F-108: Period Prediction
**Status:** 🔴 Not Started  
**Priority:** Medium  
**Planned Release:** v2.0  
**User Story:** As a user, I want to see when my next period is predicted to start.

**Acceptance Criteria:**
- [ ] Predict next period start date
- [ ] Show prediction on calendar
- [ ] Confidence indicator (%)
- [ ] Update prediction as data improves
- [ ] Notification 2 days before predicted start
- [ ] Adjust prediction after logging actual period

**Algorithm:**
- Simple: Average cycle length from last 3 cycles
- Advanced: Machine learning considering:
  - Historical cycle lengths
  - Irregularity patterns
  - Life stage factors

**Technical Implementation:**
- Algorithm: `CycleRepository.predictNextPeriod()`
- Notification: `AlarmManager` scheduled reminder
- Display: Calendar view + home screen widget

**Estimated Effort:** 8-10 hours (simple algorithm)

---

### F-109: Premium Subscription
**Status:** 🔴 Not Started  
**Priority:** Low  
**Planned Release:** v3.0  
**User Story:** As a user, I want advanced features through a subscription.

**Free Tier:**
- Basic sleep tracking
- Cycle tracking
- Symptom logging
- Basic insights
- 30-day history

**Premium Tier ($4.99/month or $39.99/year):**
- Unlimited history
- Audio sleep tracking
- Smart alarm
- Advanced analytics
- Export detailed reports
- Wearable integration
- Priority support
- No ads (if we add ads to free tier)

**Technical Implementation:**
- Google Play Billing Library
- Server-side receipt validation
- Subscription status storage
- Feature gating in code

**Legal Requirements:**
- Terms of service
- Refund policy
- Subscription management UI

**Estimated Effort:** 30-40 hours (complex with billing)

---

### F-110: Social Features (Optional)
**Status:** 🔴 Not Started  
**Priority:** Very Low  
**Planned Release:** v4.0+  
**User Story:** As a user, I want to see anonymized insights from other women like me.

**Acceptance Criteria:**
- [ ] Opt-in to share anonymized data
- [ ] See community statistics:
  - "85% of women in luteal phase report lower sleep quality"
  - "Average sleep in follicular phase: 7h 45m"
- [ ] No personal information shared
- [ ] Clear explanation of what's shared
- [ ] Can opt out anytime

**Privacy Considerations:**
- Aggregate data only (no individual records)
- No location data
- No identifying information
- Server-side aggregation
- GDPR compliant

**Technical Implementation:**
- Backend: Firebase Firestore (aggregated data)
- API: Fetch community stats
- Screen: Community Insights tab

**Estimated Effort:** 50+ hours (requires backend)

---

## 📊 Feature Priority Matrix

### Critical (MVP) - ✅ Complete
- F-001: User Onboarding
- F-002: Home Dashboard
- F-003: Manual Sleep Tracking
- F-008: Privacy-First Architecture

### High Priority (v1.5) - 🔴 Next Up
- F-004: Cycle Phase Tracking (✅ complete)
- F-005: Symptom Logging (✅ complete)
- F-006: Insights Engine (✅ complete basic)
- F-103: Insights Dashboard with Charts
- F-104: Cycle Calendar View
- F-105: Settings & Profile Management

### Medium Priority (v2.0)
- F-101: Audio-Based Sleep Tracking
- F-102: Smart Alarm
- F-108: Period Prediction

### Low Priority (v2.5+)
- F-107: Sleep Sounds & Meditations
- F-106: Wearable Integration (complex)

### Future Consideration (v3.0+)
- F-109: Premium Subscription
- F-110: Social Features

---

## 🎯 Success Metrics

### User Engagement
- Daily active users (DAU)
- Session length
- Symptoms logged per week
- Sleep sessions tracked per week

### Feature Adoption
- % users completing onboarding
- % users enabling cycle tracking
- % users logging symptoms regularly (3+ per week)
- % users viewing insights tab

### Quality Metrics
- App crash rate (<1%)
- Average app rating (target 4.5+)
- User retention (30-day, 90-day)

### Health Outcomes (Long-term)
- Self-reported sleep quality improvement
- User testimonials about cycle awareness
- Healthcare provider recommendations

---

## 🔒 Privacy & Compliance

### Current Status
✅ Local-only storage (no server)
✅ No user accounts
✅ No analytics tracking
✅ Clear privacy messaging

### Future Requirements

**If Adding Cloud Features:**
- [ ] Privacy policy document
- [ ] Terms of service
- [ ] GDPR compliance (EU users)
- [ ] CCPA compliance (California users)
- [ ] Data encryption in transit (HTTPS)
- [ ] Data encryption at rest
- [ ] User data export feature
- [ ] User data deletion feature
- [ ] Cookie consent (if web version)

**If Adding to Google Play:**
- [ ] Data safety section disclosure
- [ ] Permissions justification
- [ ] Age restrictions (13+)
- [ ] Content rating

**Healthcare Compliance (If Applicable):**
- HIPAA (US) - if storing protected health information
- GDPR Article 9 (EU) - special category data (health)
- FDA approval - NOT needed (wellness app, not medical device)

---

## 📱 Platform Support

### Current
- ✅ Android (API 29+)
- ✅ Phone form factor
- ✅ Portrait orientation

### Future
- [ ] Tablet layout optimization
- [ ] Landscape orientation support
- [ ] Android 15 compatibility
- [ ] iOS version (React Native or Flutter port)
- [ ] Wear OS companion app
- [ ] Web version (view only)

---

## 🌍 Localization (Future)

### Languages to Support
1. English (US) - ✅ Complete
2. Spanish (high priority)
3. French
4. German
5. Portuguese (Brazil)
6. Mandarin Chinese
7. Hindi
8. Japanese

### Localization Considerations
- Date formats
- Temperature units (Celsius/Fahrenheit)
- Cultural sensitivity around menstruation
- Right-to-left (RTL) languages (Arabic, Hebrew)

---

**Document Version:** 1.0  
**Last Updated:** Initial implementation  
**Next Review:** After v1.5 release
