# StudyBuddy

StudyBuddy is a small console-based Java application to help students track subjects, tasks, and study sessions. It persists simple records to the `data/` directory and provides basic analytics and progress views.

**Features**
- Manage subjects (name, weekly target hours)
- Create and update tasks (status, due date)
- Log study sessions (date, hours, optional note)
- View per-subject or overall progress and simple task summaries
- Plain text persistence (no external DB)

**Project Structure**
- `src/` - Java source files under `com.studybuddy` (models, services, storage, ui)
- `data/` - runtime-created plain text storage files: `subjects.txt`, `tasks.txt`, `sessions.txt`
- `out/` - suggested compilation output directory for `.class` files (not committed)
- `input_clean.txt` - sample automated input for non-interactive runs
- `screenshots/` - screenshots and placeholder images (see below)

**How to build** (PowerShell)

```powershell
cd 'D:\Coding\Projects\Work\StudyBuddy'
# Compile all Java sources into 'out' directory
javac -d out @(Get-ChildItem -Path src -Recurse -Filter '*.java' | ForEach-Object -ExpandProperty FullName)
```

**How to run** (PowerShell)

Run interactively:

```powershell
cd 'D:\Coding\Projects\Work\StudyBuddy'
java -cp out com.studybuddy.Main
```

Run with the provided deterministic input (non-interactive):

```powershell
cd 'D:\Coding\Projects\Work\StudyBuddy'
java -cp out com.studybuddy.Main < input_clean.txt
```

**Data format**
- `subjects.txt`: pipe-separated fields per subject: `name|targetHours`
- `tasks.txt`: `id|title|subjectName|status|dueDate(YYYY-MM-DD or empty)`
- `sessions.txt`: `subjectName|date(YYYY-MM-DD)|hours|note`

**Screenshots**
This repository includes two placeholder SVG screenshots in the `screenshots/` directory:
- `screenshots/screenshot-main.svg` — Main menu view
- `screenshots/screenshot-subjects.svg` — Subject management view

Replace these SVG files with real screenshots (e.g., `.png` or `.jpg`) if you want richer images.

**Notes & Tips**
- Menu input expects single-token numeric choices (one per line) for menus and full-line inputs for text/date/hours. Use `input_clean.txt` as an example when running non-interactively.
- If you want help producing PNG screenshots from the running application or converting the SVG placeholders into PNG files, tell me and I can generate a PowerShell snippet using ImageMagick or suggest alternatives.

**License & Contribution**
This project is a small learning tool. You may use and modify it freely. If you want, I can add a proper `LICENSE` file.

---

If you'd like, I can now run the compiled app with `input_clean.txt` and paste the terminal output here, or create real PNG screenshots using a headless renderer. Which would you prefer?