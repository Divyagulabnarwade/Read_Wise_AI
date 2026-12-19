# ReadWise AI — Reading Practice & Assessment

A full-stack MVP built with React + Spring Boot + MySQL.

## Included features
- JWT registration/login with STUDENT, TEACHER and PARENT roles.
- Student age selection (3–100) with automatic passage bands: 3–7, 8–11, 12–15 and 16+.
- Reading passages in English, Telugu, Hindi and Urdu.
- Microphone reading practice using the browser Web Speech Recognition API (Chrome is recommended).
- Read-only speech transcript; students cannot type or paste a transcript into the voice practice field.
- Ordered word comparison that identifies matched, skipped, extra and substituted words.
- Word-by-word colour feedback, reading duration, estimated words per minute and targeted practice suggestions.
- Student progress history.
- Teacher dashboard with registered-student overview, latest practice score, attempt count and written feedback.
- Progressive Web App shell and offline passage library using IndexedDB and a service worker.
- Offline practice queue for syncing after reconnecting.

## Assessment limitations — read this before presenting
The current MVP compares the browser's speech-to-text transcript with the original passage. It can detect many word omissions, additions and substitutions and displays them word by word. Reading duration and words per minute are estimates based on the microphone session and recognized words. The percentage is a **word-order match estimate**, not a validated reading score. It does not independently measure pronunciation, accent, comprehension, speaking rate or fluency. Speech recognition support and accuracy vary by browser, language, microphone permission and network. Raw microphone audio is not uploaded or saved by this application.

## Requirements
- Java 21 or later
- Maven 3.9+
- Node.js 22.12+ (or a supported current Node 20 LTS release)
- MySQL 8+
- Google Chrome recommended for microphone speech recognition

## 1. Create the database
In MySQL Workbench or MySQL CLI:
```sql
CREATE DATABASE readwise_ai;
```

## 2. Configure and run the backend (Windows PowerShell)
Open `backend/src/main/resources/application.properties` or set environment variables before starting the app. Defaults are:
- DB URL: `jdbc:mysql://localhost:3306/readwise_ai...`
- DB username: `root`
- DB password: empty

If your MySQL root account has a password, set it in PowerShell:
```powershell
$env:DB_PASSWORD="your_mysql_password"
```
Optional settings:
```powershell
$env:DB_USERNAME="root"
$env:DB_URL="jdbc:mysql://localhost:3306/readwise_ai?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
$env:JWT_SECRET="replace_with_a_long_random_secret_for_local_use"
```
Then:
```powershell
cd backend
mvn spring-boot:run
```
Backend URL: http://localhost:8080

The application creates/updates tables automatically and inserts missing sample passages on startup. Existing passage records are preserved.

## 3. Run the frontend
Open a second terminal:
```powershell
cd frontend
npm ci
npm run dev
```
Open the Vite URL, normally http://localhost:5173.

## 4. Suggested demo flow
1. Register a TEACHER account.
2. Register a STUDENT account with an age and a different email.
3. Log in as the student, choose a passage and select **Start microphone**.
4. Read the passage aloud, select **Stop recording**, then choose **Assess my reading**.
5. Review the word-by-word colour feedback, skipped/extra/changed words, estimated reading speed, reading time and improvement tips.
6. Log in with the teacher account to review the student overview and leave written feedback.

## API overview
- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/me`
- `GET /api/passages?language=English&ageBand=8-11`
- `POST /api/attempts`
- `GET /api/attempts/me`
- `GET /api/teacher/students`
- `POST /api/teacher/feedback`
- `GET /api/teacher/feedback`
- `GET /api/feedback/me`
- `GET /api/parent/children`

All non-auth APIs require `Authorization: Bearer <token>`.

## Offline library
- Save a passage while online; it is stored in IndexedDB in that browser.
- Open saved passages from **My Offline Library** without a network connection.
- A practice transcript submitted offline is queued locally and synced after reconnecting while signed in.
- Login, teacher dashboard, and server progress history require the backend and network.
- Microphone speech recognition may still require internet, depending on browser implementation.
- Use localhost or HTTPS for microphone and service-worker support. Do not use private/incognito browsing for the offline demo.

## Current MVP boundaries
- Teacher overview currently lists registered student accounts; verified teacher–student class assignment is not yet implemented.
- Parent–child linking is not implemented. The parent dashboard is an informational placeholder until a verified invitation workflow is added.
- Passage assignment, teacher-created passage authoring, dedicated pronunciation scoring and audio-based fluency analysis are future enhancements.
- The default JWT secret is for local development only. Set a strong `JWT_SECRET` before any deployment. Never commit real credentials or API keys.

## Evaluation deployment fixes (December 2026)

- The frontend API base URL is configurable with `VITE_API_URL`. For Vercel, add an environment variable named `VITE_API_URL` with the complete backend API base, for example `https://YOUR-BACKEND.onrender.com/api`, then redeploy the frontend. Do not leave the placeholder value in production.
- The backend CORS configuration now accepts browser origins so the deployed Vercel frontend can call the API. For a production system, replace the wildcard origin pattern with the exact frontend domain.
- Telugu and Hindi sample passages are seeded for each student age band. Restart/redeploy the backend so the startup seeder inserts the additional passages into the database.
- Microphone practice requires a supported browser (prefer current Google Chrome), a secure HTTPS page (or localhost for local development), microphone permission, and internet access for the browser speech-recognition service. In Chrome, use the site controls/lock icon beside the address, set Microphone to Allow, and reload. Speech-to-text language availability and accuracy depend on the browser service and device.


## Latest reading support and assessment updates

- Students can replay their own microphone recording during the current browser session.
- When the word alignment marks a passage word as skipped or changed, the student can select **Hear correct word** to hear the target word through browser text-to-speech.
- Assessment badges are awarded from the student's best reading accuracy score: 60%, 75%, 90%, and 100%.
- Teacher and approved parent dashboards display the child's assessment history and score-based badges.
- Student voice recordings are held locally in the active browser session only; they are not uploaded to the backend or shared with teachers/parents.
- Text-to-speech voice quality and language coverage depend on voices installed and exposed by the browser/device. Speech-to-text word matching is an estimate, not phoneme-level pronunciation grading.


### Multiple reading practices and perfect-score progression
The passage library includes multiple passages in English, Telugu, Hindi and Urdu across the supported age bands. After a student earns 100% word-match accuracy, the results display a **Start next practice** action that opens a different passage in the same language and age band where available. The student can review the completed assessment before moving on.


## Reading levels
Student reading practice is organised into Easy, Medium and Hard levels in English, Telugu, Hindi and Urdu. Each language and level has three multi-paragraph passages (four short paragraphs per passage). Easy is available first. Medium unlocks after the student earns 100% on all three Easy passages; Hard unlocks after 100% on all three Medium passages. Students can repeat a passage to improve their score.
