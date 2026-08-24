# 📱 Android Application Documentation (LEVEL 10/10)
________________________________________
## 🧾 General Information
**Project Name:** Figure Lissajous  
**Author(s):** Zeev Fraiman  
**Date:** August 24, 2026  
**Language:** Java  
**Development Environment:** Android Studio  
**Android Version (minSdk / targetSdk):** 28 / 37  
________________________________________
## 🎯 Project Goal
- **Problem solved:** Provides an interactive way to visualize complex mathematical Lissajous curves that are often difficult to understand from static images.
- **Importance:** Essential for students, math enthusiasts, and artists to explore the relationship between harmonic oscillations.
- **Target Audience:** Educators, students, and digital art hobbyists.
________________________________________
## 📌 Application Requirements
**Functional Requirements:**
- Real-time adjustment of X and Y frequencies.
- Adjustable animation duration (1-10 seconds).
- Dynamic "live" drawing of the figure.
- Exporting the figure to the device gallery with mathematical metadata.

**Non-functional Requirements:**
- **Performance:** Smooth 60 FPS drawing without lag.
- **Usability:** Simple slider-based interface for easy interaction.
- **Reliability:** Accurate math rendering and safe file saving using Scoped Storage.
________________________________________
## 🧠 General Architecture
- **Approach:** MVC (Model-View-Controller)
- **Why chosen:** For a focused, single-screen utility, MVC provides the most direct and efficient path without the overhead of more complex architectures like MVVM.
- **Main Components:**
    - `MainActivity` (Controller): Manages user input and coordinates actions.
    - `LissajousView` (View/Model): Handles mathematical state, timing, and rendering.
    - `activity_main.xml` (View): Defines the visual structure.
________________________________________
## 🧩 UML Diagram
```mermaid
classDiagram
    MainActivity --|> AppCompatActivity
    MainActivity o-- LissajousView : manages
    LissajousView --|> View
    MainActivity ..> MediaStore : saves via
```
- **Structure:** Logic is separated into a custom UI component (`LissajousView`) to allow for modularity and high-performance drawing.
________________________________________
## 🧩 Detailed Class Description
### 📌 Class: MainActivity
- **Role:** Application Entry Point & Controller.
- **Responsibility:** Binding UI elements, handling user events (SeekBar changes, Button clicks), and managing system permissions/storage for exports.
- **Main Methods:**
    - `onCreate()`: Initializes the UI and sets up listeners.
    - `updateParameters()`: Syncs SeekBar values with the rendering engine.
    - `saveImage()`: Handles the logic for exporting to MediaStore.
- **Interaction:** Commands `LissajousView` to update math parameters or start/stop drawing.

### 📌 Class: LissajousView
- **Role:** Rendering Engine & State Holder.
- **Responsibility:** Calculating coordinates, managing the animation loop, and drawing the path on the Canvas.
- **Main Methods:**
    - `onDraw()`: Core rendering loop.
    - `startDrawing(duration)`: Triggers the animation based on real-time delta.
    - `createCaptureBitmap()`: Generates a high-res PNG version of the current figure.
________________________________________
## 🔄 Application Workflow Scenario
1. User moves "Frequency X" or "Frequency Y" sliders (Path updates instantly).
2. User selects "Duration" (e.g., 5 seconds).
3. User taps "Start Drawing" (Path resets and begins animating).
4. Upon completion or during draw, User taps "Save" (Application generates a PNG and saves it to Pictures/Lissajous).
________________________________________
## 🎨 UI/UX Analysis
- **Design Philosophy:** Minimalist and focused. The drawing area takes priority.
- **Principles:**
    - **Simplicity:** No hidden menus; everything is on one screen.
    - **Logicity:** Sliders are grouped together with labels.
    - **Feedback:** Real-time text updates for frequencies and duration.
- **Potential Improvements:** Dark mode support and a color picker for the lines.
________________________________________
## ⚙️ Thread Management
- **Mechanism:** Main Thread with `invalidate()` calls.
- **Why chosen:** Since calculations are low-cost (trigonometry), the main thread handles rendering smoothly without the complexity of a background RenderThread.
- **Prevention:**
    - **ANR:** Avoided by keeping calculations lightweight.
    - **Memory Leaks:** Avoided by not using static Context references or unclosed listeners.
________________________________________
## 💾 Data Handling
- **Storage:** Device Gallery (Pictures folder).
- **Method:** `MediaStore` API (Scoped Storage).
- **Benefits:** Ensures user privacy and compatibility with Android 11+.
________________________________________
## 🔐 Security
- **Data:** No sensitive user data is collected.
- **Protection:** Uses standard Android sandbox and Scoped Storage to ensure the app only accesses its own generated files.
________________________________________
## 🧪 Testing
- **Manual UI Tests:** Verified frequency scaling, duration accuracy, and gallery export functionality across different API levels.
- **Build Verification:** Successful Gradle builds confirm structural integrity.
________________________________________
## 🐞 Error Handling
- **Storage Errors:** `try-catch` blocks handle potential IO exceptions during image saving.
- **UI Feedback:** `Toast` messages inform the user of success or failure.
________________________________________
## ⚡ Performance
- **Optimization:** Path drawing is optimized by using a pre-allocated `Path` object to avoid GC pressure.
- **Bottlenecks:** High-frequency rendering with very small steps ($t += 0.001$) could slow down older devices.
________________________________________
## 🚀 Expansion Possibilities
- Add 3D Lissajous curves.
- Multi-color gradients for the lines.
- Ability to overlay multiple figures.
- Live wallpaper support.
