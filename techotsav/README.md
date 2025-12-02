# TravelX (Minimal Landing)

This is a minimal demo frontend for the TravelX site. It runs on Apache Tomcat as static HTML/JSP files.

## Files of interest
- `index.html` — Minimal landing page with mountains background, animated train emoji, centered search and voice search.
- `css/styles.css` — Styles for the landing.
- `js/app.js` — Minimal voice search behavior using Web Speech API.
- `booking.jsp`, `subscribe.jsp`, `saveData.jsp` — Minimal JSP handlers that echo submitted values.

## How to run locally (Windows + Tomcat)
1. Place this `techotsav` folder under `d:\tomcat9\webapps\` (already in your workspace).
2. Start Tomcat (PowerShell):
```powershell
d:\tomcat9\bin\startup.bat
```
3. Open browser: `http://localhost:8080/techotsav/`

## Voice search notes
- Click the microphone button (Chrome or Edge recommended). The browser will ask for microphone permission.
- The recognized phrase will populate the destination input. This is client-side only.

## Next steps (suggestions)
- Replace placeholder images and logos.
- Add robust date-picker, input validation, and server-side processing (Java servlets + DB).
- Integrate a real chat widget and payment gateway for production.
