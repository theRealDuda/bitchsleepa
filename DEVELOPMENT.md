# Luna Sleep - Development Notes

## 🏗️ Implementation Summary

This document provides technical details for developers continuing work on Luna Sleep.

## ✅ Completed Features

### Data Layer (100% Complete)

#### Database Schema
All entities implemented with Room annotations:

1. **SleepSession** (`sleep_sessions` table)
   - Tracks individual sleep sessions
   - Supports null `endTime` for active sessions
   - Helper method: `getTotalSleepMinutes()`
   - Fields for sleep phases, quality score, snoring detection

2. **CycleData** (`cycle_data` table)
   - Daily cycle tracking
   - Enum-based phase system (4 phases)
   - Flow tracking with intensity levels
   - Auto-calculated day of cycle

3. **Symptom** (`symptoms` table)
   - 14 predefined symptom types with emojis
   - Severity scale (1-5)
   - Timestamp-based for correlation
   - Optional notes field

4. **UserProfile** (`user_profile` table)
   - Single-row table (id=1)
   - Stores all user preferences
   - Onboarding completion flag
   - Life stage enum (6 options)

#### DAOs (Data Access Objects)
All use Kotlin Flow for reactive updates:
- `SleepSessionDao`: 10 methods including `getActiveSleepSession()`
- `CycleDataDao`: Specialized queries like `getLastPeriodDate()`
- `SymptomDao`: Type-based filtering
- `UserProfileDao`: Simple CRUD for single profile

#### Repositories
Clean abstraction layer over DAOs:
- `SleepRepository`: Helper methods `startSleepSession()`, `endSleepSession()`
- `CycleRepository`: **Cycle prediction algorithm** in `calculateCyclePhase()` and `populateCycleData()`
- `SymptomRepository`: Quick log with `logSymptom()`
- `UserProfileRepository`: Onboarding status checks

#### Type Converters
Custom converters for Room:
- `LocalDateTime` ↔ `String` (ISO format)
- `LocalDate` ↔ `String` (ISO format)

### Domain Layer (100% Complete)

#### InsightsEngine
**Core innovation of the app** - generates personalized insights:

**Methods:**
- `generateInsights()`: Main entry point, returns `List<Insight>`
- `getCyclePhaseInsight()`: Phase-specific insights with advice
- `calculateCyclePhaseCorrelation()`: Simplified correlation scoring

**Insight Types:**
- `CYCLE_CORRELATION`: Sleep patterns linked to cycle phase
- `SYMPTOM_PATTERN`: Recurring symptom detection
- `SLEEP_QUALITY`: Quality trend analysis
- `RECOMMENDATION`: Actionable advice

**Algorithm Logic:**
```kotlin
// Example: Night sweats detection
val nightSweatsCount = recentSymptoms.count { it.type == SymptomType.NIGHT_SWEATS }
if (nightSweatsCount >= 3) {
    // Generate insight with actionable advice
}
```

**Phase-Specific Insights:**
Each cycle phase has tailored messaging:
- **Menstrual**: Acknowledges lower hormone levels, suggests self-care
- **Follicular**: Highlights improving sleep, encourages activity
- **Ovulatory**: Celebrates peak energy and sleep quality
- **Luteal**: Warns about progesterone effects, suggests cooling strategies

### UI Layer (90% Complete)

#### Screens

**1. OnboardingScreen.kt** ✅
- 5-step wizard with progress indicator
- Composable functions for each step:
  - `WelcomeStep()`: Name input
  - `CycleTrackingStep()`: Toggle + life stage selection
  - `CycleDetailsStep()`: Cycle length customization
  - `SleepGoalsStep()`: Slider for goal hours
  - `PrivacyStep()`: Three privacy features explained
- Navigation state managed locally
- Calls `OnboardingViewModel.completeOnboarding()` on finish

**2. HomeScreen.kt** ✅
- Main composable: `HomeScreen()`
- Three card types:
  - `SleepTrackingCard()`: Dual-mode (active tracking or summary)
  - `CyclePhaseCard()`: Color-coded phase display
  - `InsightCard()`: Collapsible insight with advice
- Time-based greeting function
- Pull-to-refresh ready (not implemented)

**3. SymptomLogScreen.kt** ✅
- Scaffold with top bar
- Symptom cards grouped by category
- Severity selector (1-5) appears on symptom selection
- Notes field (OutlinedTextField)
- Success snackbar with auto-navigate back
- Single submission per symptom (form resets)

**4. MainActivity.kt** ✅
- Navigation setup with NavHost
- Start destination logic (onboarding vs main)
- Bottom navigation bar with 4 tabs
- Placeholder screens for future development

#### ViewModels

**HomeViewModel** ✅
- Combines data from 3 repositories
- `HomeUiState` data class with loading states
- Methods:
  - `loadHomeData()`: Combines 3 Flows
  - `startSleepTracking()`
  - `stopSleepTracking(sleepQualityScore?)`
  - `refreshData()`

**SymptomLogViewModel** ✅
- Simple wrapper around repository
- Single method: `logSymptom(type, severity, notes)`

**OnboardingViewModel** ✅
- Handles profile creation
- Calls cycle population if tracking enabled
- Sets `onboardingCompleted = true`

#### Theme

**Color.kt** ✅
Custom color palette:
- Primary brand: Deep Purple, Medium Purple
- Cycle phases: 4 distinct colors
- Sleep stages: 4 colors for charts
- Neutral: Custom background and surface colors

**Theme.kt** ✅
- Light and dark color schemes
- Material 3 tokens properly mapped
- Dynamic color disabled to use custom palette

### Architecture Diagram

```
┌─────────────────────────────────────────────────┐
│                   UI Layer                       │
│  ┌─────────────┐  ┌──────────────┐             │
│  │  Screens    │  │  ViewModels  │             │
│  │  (Compose)  │──│  (StateFlow) │             │
│  └─────────────┘  └──────────────┘             │
└────────────────────────┬────────────────────────┘
                         │ observes/calls
┌────────────────────────┼────────────────────────┐
│                   Domain Layer                   │
│              ┌──────────────────┐                │
│              │ InsightsEngine   │                │
│              │ (Business Logic) │                │
│              └──────────────────┘                │
└────────────────────────┬────────────────────────┘
                         │ uses
┌────────────────────────┼────────────────────────┐
│                   Data Layer                     │
│  ┌──────────────┐     │     ┌────────────────┐ │
│  │ Repositories │─────┼─────│  Room DAOs     │ │
│  └──────────────┘     │     └────────────────┘ │
│                       │              │          │
│                       │              ▼          │
│                       │     ┌────────────────┐ │
│                       │     │ SQLite Database│ │
│                       │     │  (on device)   │ │
│                       │     └────────────────┘ │
└───────────────────────┴──────────────────────────┘
```

## 🚧 Next Development Priorities

### Phase 2A: Complete Placeholder Screens

**1. Insights Tab** (High Priority)
Create `InsightsScreen.kt`:
```kotlin
@Composable
fun InsightsScreen() {
    // Show historical data with charts
    // - Sleep quality over time (line chart)
    // - Cycle phase overlay
    // - Symptom frequency heatmap
    // - Average sleep by cycle phase (bar chart)
}
```

**Dependencies:** MPAndroidChart already added
**Estimated Time:** 8-12 hours

**2. Cycle Calendar Tab** (High Priority)
Create `CycleCalendarScreen.kt`:
```kotlin
@Composable
fun CycleCalendarScreen() {
    // Calendar view with:
    // - Color-coded cycle phases
    // - Period markers
    // - Sleep quality overlays
    // - Tap day to see details
}
```

**Estimated Time:** 10-15 hours

**3. Settings Tab** (Medium Priority)
Create `SettingsScreen.kt`:
```kotlin
@Composable
fun SettingsScreen() {
    // User preferences:
    // - Edit profile
    // - Update cycle info
    // - Sleep goals
    // - Notification settings
    // - Privacy options
    // - Export data
    // - Delete account
}
```

**Estimated Time:** 6-8 hours

### Phase 2B: Audio Sleep Tracking

**Core Feature:** Use phone microphone to detect sleep stages

**New Files to Create:**
1. `SleepAudioRecorder.kt` - AudioRecord wrapper
2. `SleepStageDetector.kt` - ML/algorithm for stage detection
3. `SnoringDetector.kt` - Snoring detection algorithm

**Implementation Steps:**
1. Request RECORD_AUDIO permission
2. Sample audio at intervals (every 30 seconds)
3. Analyze frequency/amplitude patterns
4. Map to sleep stages (light/deep/REM)
5. Update active SleepSession in real-time

**Challenges:**
- Battery consumption (use JobScheduler)
- Privacy concerns (keep recording local)
- Accuracy (requires ML model or validated algorithm)

**Estimated Time:** 30-40 hours

### Phase 2C: Smart Alarm

**Feature:** Wake user during light sleep within a window

**Implementation:**
1. User sets desired wake time and window (e.g., 6:30 AM ± 30 min)
2. Monitor sleep stages in the window
3. Trigger alarm when light sleep detected
4. Gentle alarm escalation

**New Files:**
- `AlarmManager.kt` - Schedule and trigger alarms
- `AlarmScreen.kt` - UI for alarm settings

**Estimated Time:** 8-12 hours

## 🔍 Code Quality & Best Practices

### Implemented
✅ MVVM architecture separation
✅ Repository pattern
✅ Kotlin Flow for reactive data
✅ Coroutines for async operations
✅ Type-safe navigation with Compose
✅ Material 3 design system
✅ Dark mode support
✅ Null safety throughout
✅ Sealed classes for states (could expand)
✅ Extension functions (e.g., `getTotalSleepMinutes()`)

### To Improve
⚠️ **Error handling**: Add try-catch blocks in repositories
⚠️ **Loading states**: More granular loading indicators
⚠️ **Input validation**: Validate user inputs in onboarding
⚠️ **Unit tests**: Add tests for InsightsEngine
⚠️ **UI tests**: Compose UI tests for critical flows
⚠️ **Accessibility**: Add content descriptions for screen readers
⚠️ **Localization**: Extract strings to strings.xml

## 🧪 Testing Strategy

### Unit Tests to Add
```kotlin
// InsightsEngineTest.kt
@Test
fun `luteal phase generates night sweats advice`() {
    val insights = insightsEngine.generateInsights(
        recentSessions = listOf(/* mock data */),
        currentPhase = CyclePhase.LUTEAL,
        symptoms = listOf(/* night sweats */)
    )
    assertTrue(insights.any { it.title.contains("Luteal") })
}
```

### Integration Tests
- Test full flow: Onboarding → Home → Log Symptom → See Insight
- Test database migrations (when schema changes)
- Test repository operations

### UI Tests
```kotlin
@Test
fun onboarding_completesSuccessfully() {
    composeTestRule.setContent {
        OnboardingScreen(onComplete = { /* verify called */ })
    }
    
    // Click through all steps
    composeTestRule.onNodeWithText("Next").performClick()
    // ... repeat for all steps
    composeTestRule.onNodeWithText("Get Started").performClick()
}
```

## 🎨 Design System Tokens

### Spacing
- xs: 4.dp
- sm: 8.dp
- md: 16.dp
- lg: 24.dp
- xl: 32.dp

### Corner Radius
- Small card: 12.dp
- Medium card: 16.dp
- Large card: 20.dp
- Button: 16.dp

### Elevation
- Card default: 4.dp
- Card emphasized: 8.dp
- Dialog: 16.dp

### Typography (Material 3)
- Display: Large headlines
- Headline: Section titles
- Title: Card titles
- Body: Regular text
- Label: Small text

## 📦 Dependency Management

### Current Dependencies
```kotlin
// Room - 2.6.1
implementation("androidx.room:room-runtime")
implementation("androidx.room:room-ktx")
ksp("androidx.room:room-compiler")

// Navigation - 2.7.7
implementation("androidx.navigation:navigation-compose")

// ViewModel - 2.6.1
implementation("androidx.lifecycle:lifecycle-viewmodel-compose")

// Charts - 3.1.0
implementation("com.github.PhilJay:MPAndroidChart")
```

### Future Dependencies to Consider
```kotlin
// For audio processing
implementation("androidx.media3:media3-exoplayer")

// For ML-based sleep detection
implementation("org.tensorflow:tensorflow-lite")

// For data export
implementation("com.itextpdf:itext7-core")

// For Firebase (optional cloud features)
implementation("com.google.firebase:firebase-firestore-ktx")
implementation("com.google.firebase:firebase-auth-ktx")
```

## 🔐 Privacy & Security Considerations

### Current Implementation
✅ All data stored locally in Room database
✅ No network calls (fully offline)
✅ No third-party analytics
✅ Clear privacy messaging in onboarding

### Future Considerations
- Implement database encryption (SQLCipher)
- Add biometric lock for app access
- Optional cloud backup with end-to-end encryption
- GDPR compliance features (data export, deletion)
- HIPAA compliance considerations if expanding to US healthcare

## 🐛 Known Issues & TODOs

### Critical
- [ ] Fix: MainActivity navigation state check needs async handling
- [ ] Fix: Date picker for last period date not implemented in onboarding

### Important
- [ ] TODO: Add error handling in ViewModels
- [ ] TODO: Implement pull-to-refresh on HomeScreen
- [ ] TODO: Add empty states for no data scenarios
- [ ] TODO: Implement actual sleep quality calculation algorithm

### Nice to Have
- [ ] TODO: Add animations between screens
- [ ] TODO: Haptic feedback on button presses
- [ ] TODO: Loading skeletons instead of blank screens
- [ ] TODO: Onboarding skip option (with warning)

## 📝 Code Conventions

### File Naming
- Screens: `*Screen.kt`
- ViewModels: `*ViewModel.kt`
- Repositories: `*Repository.kt`
- DAOs: `*Dao.kt`
- Models: PascalCase.kt (e.g., `SleepSession.kt`)

### Function Naming
- Composables: PascalCase (e.g., `HomeScreen()`)
- Regular functions: camelCase (e.g., `generateInsights()`)
- Suspend functions: prefix with `suspend fun`
- Boolean getters: `is*` or `has*`

### Comments
- Use KDoc for public APIs
- Inline comments for complex logic
- TODOs with issue numbers when applicable

## 🚀 Deployment Checklist

Before releasing to production:
- [ ] Remove all test data and mock values
- [ ] Enable ProGuard/R8 code shrinking
- [ ] Add proper app signing configuration
- [ ] Test on multiple devices (screen sizes, API levels)
- [ ] Implement crash reporting (Firebase Crashlytics)
- [ ] Add analytics (opt-in, privacy-respecting)
- [ ] Create privacy policy and terms of service
- [ ] Prepare Play Store listing (screenshots, description)
- [ ] Set up beta testing program
- [ ] Plan rollout strategy (staged rollout recommended)

## 📚 Useful Resources

### Android Development
- [Jetpack Compose Docs](https://developer.android.com/jetpack/compose)
- [Room Database Guide](https://developer.android.com/training/data-storage/room)
- [Kotlin Coroutines Guide](https://kotlinlang.org/docs/coroutines-guide.html)

### Sleep Science
- [Sleep Foundation - Women's Sleep](https://www.sleepfoundation.org/women-sleep)
- [NIH - Sleep & Menstrual Cycle](https://www.ncbi.nlm.nih.gov/pmc/articles/PMC4402098/)

### Design
- [Material Design 3](https://m3.material.io/)
- [Inclusive Design Principles](https://inclusivedesignprinciples.org/)

## 💬 Developer Notes

### Why These Design Decisions?

**1. Local-First Storage**
Decision: Use Room instead of cloud database
Rationale: Privacy is paramount for health data. Users should own their data.

**2. MVVM Architecture**
Decision: Separate UI, ViewModel, and Data layers
Rationale: Testability, maintainability, and clear separation of concerns.

**3. Kotlin Flow over LiveData**
Decision: Use StateFlow and Flow throughout
Rationale: Better Compose integration, more powerful operators, modern approach.

**4. Manual Sleep Tracking (MVP)**
Decision: Start with manual tracking before audio
Rationale: Faster MVP, less battery drain, privacy concerns addressed first.

**5. Emoji-Based Symptom Logging**
Decision: Use emojis instead of text-only
Rationale: Faster interaction, less cognitive load, more engaging.

### Performance Considerations

**Database Queries**
- All flows are cached by Room
- Use `@Transaction` for multi-table operations
- Index on frequently queried columns (date, timestamp)

**Compose Performance**
- Use `remember` for expensive calculations
- `derivedStateOf` for computed values
- Avoid unnecessary recompositions with `key()`

**Memory Management**
- ViewModels tied to lifecycle
- Coroutines properly scoped
- No memory leaks detected (ViewModel scope cleanup)

---

**Last Updated:** Initial implementation complete
**Next Review:** After Phase 2A completion
