# Luna Sleep - Female-Focused Sleep Tracker

## 🌙 Overview

**Luna Sleep** is an innovative sleep tracking app specifically designed for women's unique physiological needs. Unlike generic sleep trackers, Luna Sleep integrates menstrual cycle tracking with sleep patterns to provide personalized insights that account for hormonal fluctuations throughout the month.

## ✨ Key Features

### Phase 1 MVP (Currently Implemented)

#### 🛏️ Smart Sleep Tracking
- Manual sleep session tracking with start/stop functionality
- Sleep quality scoring
- Duration tracking with breakdown by sleep phases (light, deep, REM)
- Wake-up tracking and snoring detection

#### 🩸 Menstrual Cycle Integration
- Track menstrual cycle phases (Menstrual, Follicular, Ovulatory, Luteal)
- Automatic cycle phase calculation based on last period
- Visual cycle day indicators
- Support for different life stages (Reproductive, Pregnant, Postpartum, Perimenopause, Menopause)

#### 💡 Personalized Insights Engine
- **Cycle-correlated sleep insights**: Understand how your cycle phase affects sleep quality
- **Symptom pattern recognition**: Identify trends in symptoms like night sweats, insomnia, or mood changes
- **Actionable recommendations**: Evidence-based advice tailored to your current cycle phase
- Example insights:
  - "You're in your luteal phase. Rising progesterone can increase body temperature and cause restless sleep"
  - "You've logged night sweats 3 times recently. Keep your room cooler (60-67°F)"

#### 📊 Symptom Logging
- Quick emoji-based symptom logging
- 14 tracked symptoms across 3 categories:
  - **Physical**: Bloating, Cramps, Breast Tenderness, Back Pain, Nausea, Fatigue
  - **Sleep-Related**: Night Sweats, Insomnia, Vivid Dreams, Hot Flashes
  - **Mental/Emotional**: Low Mood, Anxiety, Irritability, Headaches
- Severity rating (1-5 scale)
- Optional notes for each symptom

#### 🎨 Empathetic Design
- Calming color palette (deep purples, blues, muted earth tones)
- Dark mode support
- Inclusive, warm language ("How are you feeling?" vs "Input Data")
- Privacy-first messaging throughout

#### 🔐 Privacy & Security
- **Local-first storage**: All data stored on device using Room database
- **No cloud requirement**: Works completely offline
- **Encrypted data**: Sensitive health information protected
- **User control**: Delete all data anytime

#### 🚀 Onboarding Experience
- 5-step guided onboarding
- Personalized setup based on user's life stage
- Cycle tracking preferences
- Sleep goal setting
- Privacy education

## 🏗️ Technical Architecture

### Tech Stack
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose (Material 3)
- **Architecture**: MVVM (Model-View-ViewModel)
- **Database**: Room Persistence Library
- **Navigation**: Jetpack Navigation Compose
- **Async**: Kotlin Coroutines + Flow

### Project Structure
```
app/src/main/java/com/example/myapplication/
├── data/
│   ├── local/
│   │   ├── SleepTrackerDatabase.kt (Room database)
│   │   ├── Converters.kt (Type converters for LocalDate/LocalDateTime)
│   │   ├── SleepSessionDao.kt
│   │   ├── CycleDataDao.kt
│   │   ├── SymptomDao.kt
│   │   └── UserProfileDao.kt
│   ├── model/
│   │   ├── SleepSession.kt (Sleep tracking data)
│   │   ├── CycleData.kt (Menstrual cycle data)
│   │   ├── Symptom.kt (Symptom logging)
│   │   └── UserProfile.kt (User preferences)
│   └── repository/
│       ├── SleepRepository.kt
│       ├── CycleRepository.kt
│       ├── SymptomRepository.kt
│       └── UserProfileRepository.kt
├── domain/
│   └── InsightsEngine.kt (Correlation & insights logic)
├── ui/
│   ├── screens/
│   │   ├── HomeScreen.kt (Main dashboard)
│   │   ├── SymptomLogScreen.kt (Symptom logging)
│   │   └── OnboardingScreen.kt (First-time setup)
│   ├── viewmodel/
│   │   ├── HomeViewModel.kt
│   │   ├── SymptomLogViewModel.kt
│   │   └── OnboardingViewModel.kt
│   └── theme/
│       ├── Color.kt (Empathetic color palette)
│       ├── Theme.kt
│       └── Type.kt
└── MainActivity.kt (Navigation setup)
```

### Data Models

#### SleepSession
Tracks individual sleep sessions with:
- Start/end timestamps
- Sleep quality score (0-100)
- Sleep phase durations (deep, light, REM)
- Awakenings count
- Snoring detection
- Notes

#### CycleData
Tracks daily menstrual cycle information:
- Date
- Cycle phase (enum)
- Day of cycle
- Flow day indicator
- Flow intensity

#### Symptom
Logs user-reported symptoms:
- Timestamp
- Symptom type (14 options)
- Severity (1-5)
- Optional notes

#### UserProfile
Stores user preferences:
- Name
- Life stage
- Cycle tracking preferences
- Average cycle/period length
- Sleep goals
- Onboarding status

## 🎯 Unique Value Proposition

**"The first sleep tracker that adapts to your female physiology—understanding your cycle, your life stages, and your unique sleep needs."**

### What Makes Luna Sleep Different:

1. **Cycle-Aware Insights**: Not just "you slept 7 hours," but "your deep sleep is 30% lower in your luteal phase—this is normal due to progesterone"

2. **Life Stage Adaptability**: Different insights for:
   - Reproductive years
   - Pregnancy
   - Postpartum
   - Perimenopause/Menopause

3. **Symptom Correlation**: Automatically identifies patterns like "night sweats increase during luteal phase"

4. **Science-Backed**: All insights based on research about hormones and sleep

5. **Privacy Champion**: Built for women's sensitive health data with privacy as the #1 priority

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or later
- Android SDK 29 or higher
- Kotlin 2.0+

### Building the Project

1. Clone the repository:
```bash
git clone <repository-url>
cd MyApplication
```

2. Open in Android Studio

3. Sync Gradle files

4. Run on emulator or physical device (API 29+)

### First Launch
1. Complete the 5-step onboarding
2. Set your cycle tracking preferences
3. Optionally input your last period date for cycle predictions
4. Start tracking your sleep!

## 📱 Current Screens

1. **Onboarding** (5 steps)
   - Welcome & name
   - Cycle tracking preferences
   - Cycle details (length, last period)
   - Sleep goals
   - Privacy explanation

2. **Home Dashboard**
   - Greeting based on time of day
   - Sleep tracking card (start/stop or last night summary)
   - Current cycle phase card
   - Personalized insights feed
   - Quick symptom log button

3. **Symptom Log**
   - Categorized symptom list
   - Emoji-based quick selection
   - Severity slider (1-5)
   - Optional notes field

4. **Navigation Tabs** (Placeholders for future development)
   - Home
   - Insights
   - Cycle Calendar
   - Settings

## 🗺️ Roadmap

### Phase 2: Enhanced Tracking (Next)
- [ ] Audio-based sleep tracking using microphone
- [ ] Accelerometer-based movement detection
- [ ] Automatic sleep cycle detection (light/deep/REM)
- [ ] Smart alarm during light sleep phase
- [ ] Detailed sleep reports with charts

### Phase 3: Advanced Features
- [ ] Wearable integration (Samsung Galaxy Watch, Fitbit)
- [ ] Sleep sounds & meditations library
- [ ] Period predictions based on history
- [ ] Fertility window tracking
- [ ] Export data to PDF reports

### Phase 4: Community & Premium
- [ ] Anonymous community insights ("85% of women report...")
- [ ] Premium subscription tier
- [ ] Pregnancy mode with trimester-specific insights
- [ ] Menopause mode with hot flash tracking
- [ ] Integration with period tracking apps (Flo, Clue)

## 🎨 Design Philosophy

### Color Psychology
- **Deep Purple**: Trust, wisdom, calming
- **Soft Blue**: Peace, relaxation, stability
- **Warm Earth Tones**: Grounding, natural
- **Phase-Specific Colors**:
  - Menstrual: Soft red
  - Follicular: Green (growth)
  - Ovulatory: Gold (peak)
  - Luteal: Purple (introspective)

### UX Principles
1. **Empathy First**: Language matters. "How are you feeling?" not "Input data"
2. **Visual Clarity**: Complex data presented simply
3. **Minimal Friction**: One-tap symptom logging
4. **Supportive Tone**: Insights include actionable advice
5. **Privacy Transparency**: Clear explanations of data usage

## 🔬 Science Behind the App

### Cycle Phases & Sleep

**Menstrual Phase (Days 1-5)**
- Progesterone and estrogen at lowest
- Can cause lighter, fragmented sleep
- Cramping may disrupt sleep

**Follicular Phase (Days 6-13)**
- Rising estrogen improves sleep quality
- Better REM sleep
- Higher energy upon waking

**Ovulatory Phase (Days 14-16)**
- Peak estrogen = typically best sleep
- Increased alertness during day
- Optimal recovery

**Luteal Phase (Days 17-28)**
- Progesterone raises body temperature
- Can cause night sweats, restless sleep
- Increased awakenings
- PMS symptoms affect sleep onset

## 🤝 Contributing

This is a demonstration/educational project. Key areas for contribution:
- Sleep algorithm improvements
- UI/UX enhancements
- Accessibility features
- Additional symptom types
- Localization

## 📄 License

This project is for educational purposes. Please respect user privacy when working with health data.

## 🙏 Acknowledgments

- Sleep research from National Sleep Foundation
- Menstrual cycle insights from ACOG (American College of Obstetricians and Gynecologists)
- Design inspiration from inclusive health tech movement

## 📞 Support

For issues or questions about the app architecture or implementation, please file an issue in the repository.

---

**Built with ❤️ for better sleep and better understanding of women's health**
