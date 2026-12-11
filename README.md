# 🛕 TTD Pilgrim Companion

An offline-first Android app that helps pilgrims visiting Tirumala with queue information, a spoken Telugu phrasebook, reference guides, maps and one-tap emergency calling.

> **Disclaimer:** This is an independent student project (T.Y.B.Sc. Computer Science, Bhavan's College, Mumbai). It is not affiliated with or endorsed by Tirumala Tirupati Devasthanams (TTD). Verify contact numbers and information with official sources.

## 🚀 Features

- **Live Queue:** shows current darshan queue status and estimated wait when online, with an offline message otherwise
- **Talk (Phrasebook and Translator):** 10 tap-to-speak phrase cards, plus a translator for English to Telugu, Hindi and Tamil with Telugu text-to-speech
- **Offline dictionary:** 22 phrase keys with exact and keyword matching, and an online translation fallback
- **Reference screens:** Places, Rooms, Food, Transport, Darshan types and a First Time Guide
- **Medical and SOS:** one-tap dial cards for 108, police, fire, Aswini Hospital and TTD Vigilance
- **Google Maps hand-off:** directions to Annaprasadam complex, bus stand, Alipiri and Srivari Mettu
- **Settings:** language selection (9 languages), About and Logout

## 🛠️ Tech Stack

- **Language:** Java, XML
- **IDE:** Android Studio
- **Min SDK / Target SDK:** API 24 / API 34
- **Libraries and APIs:** AndroidX AppCompat, CardView, Material Components, TextToSpeech API, SharedPreferences, Android Intents (Maps and Dialler), HttpURLConnection

## 📸 Screenshots

| Home | Live Queue | Talk |
|------|------------|------|
| ![Home](screenshots/home.png) | ![Queue](screenshots/queue.png) | ![Talk](screenshots/talk.png) |

| Medical | Transport | Settings |
|---------|-----------|----------|
| ![Medical](screenshots/medical.png) | ![Transport](screenshots/transport.png) | ![Settings](screenshots/settings.png) |

## ⚙️ How to Run

1. Clone the repository
   ```bash
   git clone https://github.com/himanshitrivedi21/ttd-pilgrim-companion.git
   ```
2. Open it in **Android Studio** and wait for Gradle sync to finish.
3. Run on an emulator or a real phone (Android 7.0 / API 24 or higher).
4. For Telugu speech, install the Telugu voice in your phone's Text-to-Speech settings.

## 📊 Results

- 24 of 26 functional test cases passed
- Offline dictionary lookup under 10 ms
- Cold start about 1.4 s, memory about 45 MB, debug APK about 6 MB
- 9 of 11 screens work fully offline

## ⚠️ Known Limitations

- Phrase dictionary has only 22 keys, and keyword matching cannot handle negation
- Translator input is cleared when the screen is rotated
- Telugu speech needs voice data installed on the phone
- Live queue data depends on a third-party source and internet

## 🔮 Future Improvements

- Expand the dictionary to 200+ phrases with fuzzy matching
- Speech-to-text input
- Save translator state on rotation
- Queue-prediction model from historical bulletins
- Kannada and Malayalam support

## 👤 Author

**Himanshi Trivedi**
T.Y.B.Sc. Computer Science, Bhavan's College (Empowered Autonomous), Mumbai
🔗 [GitHub](https://github.com/himanshitrivedi21)
