# Class Documentation: LissajousView

## 1. General Information
*   **Class Name:** `LissajousView`
*   **Type:** Normal Class (Custom View)
*   **Assigning a class in an application:** This class is the "Canvas". It handles all the mathematical calculations for the Lissajous figures and physically draws them on the screen. It also manages its own animation logic.
*   **Interaction with other components:**
    *   Receives data from `MainActivity`.
    *   Uses the Android `Canvas` and `Paint` systems to draw graphics.

## 2. Variables (class fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `freqA`, `freqB` | `float` | The mathematical frequencies for X and Y | `setParameters`, `drawToCanvas` |
| `currentTime` | `float` | The current "time" step in the animation | `onDraw`, `drawToCanvas` |
| `paint`, `headPaint` | `Paint` | "Brushes" with specific colors and widths | `init`, `drawToCanvas` |
| `path` | `Path` | The mathematical line being drawn | `init`, `drawToCanvas` |
| `isDrawing` | `boolean` | Flag to check if animation is running | `startDrawing`, `onDraw` |
| `startTimeMillis` | `long` | Timestamp when animation started | `startDrawing`, `onDraw` |
| `totalDurationMillis`| `long` | How long the animation should last | `startDrawing`, `onDraw` |

## 3. Classroom Methods

### Method name: `init`
*   **Method Type:** `private`
*   **Return value:** `void`
*   **What does the method do:** Sets up the "art supplies". It defines that the main line should be blue and 5 pixels wide, and the "head" (the moving dot) should be red.
*   **When called:** When the object is first created.

### Method name: `startDrawing`
*   **Method Type:** `public`
*   **Return value:** `void`
*   **Parameters:**
    | Name | Type | Description |
    | :--- | :--- | :--- |
    | `durationMillis` | `long` | How long to animate in milliseconds |
*   **What does the method do:**
    1.  Resets the `path` (clears the previous drawing).
    2.  Records the current system time as the start.
    3.  Sets the drawing flag to `true`.
    4.  Calls `invalidate()` to tell Android: "Hey, I need to redraw the screen right now!"
*   **When called:** When the user clicks the "Start Drawing" button in `MainActivity`.

### Method name: `onDraw`
*   **Method Type:** `protected`
*   **Return value:** `void`
*   **Parameters:** `Canvas canvas`
*   **What does the method do:**
    1.  Checks how much time has passed since `startDrawing`.
    2.  Calculates the current "progress" (from 0 to 2π).
    3.  Calls `drawToCanvas` to actually put lines on the screen.
    4.  If the animation isn't finished, it calls `invalidate()` again to schedule the next frame.
*   **When called:** Automatically by Android whenever the view needs to be updated.

### Method name: `drawToCanvas`
*   **Method Type:** `private`
*   **Return value:** `void`
*   **What does the method do:** The math core.
    1.  Calculates the center of the screen.
    2.  Runs a loop from $t=0$ to the current time.
    3.  Uses Sine functions: $x = \sin(A \cdot t + \phi)$, $y = \sin(B \cdot t)$.
    4.  Connects these points with lines using the `Path` object.
    5.  Draws a red circle at the very end of the line.
*   **When called:** Inside `onDraw` (for the screen) and inside `createCaptureBitmap` (for saving).

## 4. Lifecycle (Not applicable)
As a `View`, it doesn't have the same lifecycle as an Activity, but it reacts to `onDraw` which is the heart of its existence.

## 5. Interface Interaction (UI)
This *is* the UI element. It doesn't have buttons inside it, but it responds to touch-like updates via the `MainActivity`.

## 6. Interaction with other components
It provides a `Bitmap` to `MainActivity` when requested for saving.

## 7. General logic of the class
1.  Initialize paints and path.
2.  Wait for `MainActivity` to provide frequencies.
3.  On "Start", begin a loop that calculates points on a curve based on trigonometry.
4.  Continuously redraw the "Path" until the curve is complete.

## 8. Simplified explanation
**Explanation in simple words:**
Imagine a **Robotic Artist**.
- `LissajousView` is the Robot.
- `freqA` and `freqB` are the settings on the robot's remote control.
- `onDraw` is the robot moving its arm across the paper.
- The `Canvas` is the paper.
The robot calculates exactly where its pen should be every millisecond using math (Sine waves). Because it does this very fast, we see a smooth line growing into a beautiful geometric shape.
