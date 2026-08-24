# Class Documentation: MainActivity

## 1. General Information
*   **Class Name:** `MainActivity`
*   **Type:** Activity
*   **Assigning a class in an application:** This is the "brain" of the user interface. It is responsible for displaying the main screen, reacting to the user's movements of the sliders (SeekBars), and handling button clicks to start the animation or save the image.
*   **Interaction with other components:**
    *   It controls `LissajousView` by sending it mathematical parameters.
    *   It uses the Android `MediaStore` system to talk to the device's gallery.
    *   It uses XML layouts to define how the screen looks.

## 2. Variables (class fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `lissajousView` | `LissajousView` | Reference to the custom drawing area | `onCreate`, `updateParameters`, `saveImage` |
| `sbFreqA` | `SeekBar` | Slider for the horizontal frequency | `onCreate`, `updateParameters` |
| `sbFreqB` | `SeekBar` | Slider for the vertical frequency | `onCreate`, `updateParameters` |
| `sbDuration` | `SeekBar` | Slider for the animation length | `onCreate`, `btnStart.setOnClickListener` |
| `tvFreqA` | `TextView` | Label showing X frequency value | `onCreate`, `sbFreqA.onProgressChanged` |
| `tvFreqB` | `TextView` | Label showing Y frequency value | `onCreate`, `sbFreqB.onProgressChanged` |
| `tvDuration` | `TextView` | Label showing duration value | `onCreate`, `sbDuration.onProgressChanged` |
| `btnStart` | `Button` | Button to trigger animation | `onCreate` |
| `btnSave` | `Button` | Button to save the image | `onCreate` |

## 3. Classroom Methods

### Method name: `onCreate`
*   **Method Type:** `protected`
*   **Return value:** `void` (nothing)
*   **Parameters:**
    | Name | Type | Description |
    | :--- | :--- | :--- |
    | `savedInstanceState` | `Bundle` | Container for restoring activity state |
*   **What does the method do:**
    1.  Calls the parent `super.onCreate` to set up standard Android behavior.
    2.  Enables "Edge-to-Edge" display (making the app go behind system bars).
    3.  Sets the visual layout from `activity_main.xml`.
    4.  Finds all UI elements (buttons, sliders) by their IDs.
    5.  Sets up "Listeners" — code that waits for the user to move a slider or click a button.
*   **When called:** Automatically by Android when the app starts.
*   **What is important to understand:** This is the initialization phase. If you forget to find a view here, the app will crash later.

### Method name: `updateParameters`
*   **Method Type:** `private`
*   **Return value:** `void`
*   **Parameters:** None
*   **What does the method do:**
    1.  Reads the current position of the X and Y frequency sliders.
    2.  Converts "0" progress to "0.1" (to avoid zero frequency).
    3.  Passes these values to `lissajousView` so it knows what to draw.
*   **When called:** Whenever a frequency slider is moved.

### Method name: `saveImage`
*   **Method Type:** `private`
*   **Return value:** `void`
*   **What does the method do:**
    1.  Asks `LissajousView` to generate a `Bitmap` (an image file in memory).
    2.  Prepares "metadata" (filename, type) for the system gallery.
    3.  Uses `ContentResolver` to insert the image into the device's storage.
    4.  Shows a "Toast" (small popup message) saying "Saved to Gallery!".
*   **When called:** When the "Save" button is clicked.

## 4. Lifecycle
*   **`onCreate()`**: Called when the Activity is first created. This is where we set up the UI and initial logic.

## 5. Interface Interaction (UI)
*   **Elements:** `SeekBar` (sliders), `Button` (interactive triggers), `TextView` (labels).
*   **Connection:** Using `findViewById` to link XML IDs to Java objects.
*   **Events:** `onProgressChanged` for sliders and `setOnClickListener` for buttons.

## 6. Interaction with other components
*   **MediaStore:** The app interacts with the Android system gallery to store images. It uses `ContentValues` to describe the file so the gallery can index it correctly.

## 7. General logic of the class
1.  User opens the app -> `onCreate` initializes everything.
2.  User slides a bar -> `updateParameters` tells the drawing view to update.
3.  User clicks Start -> The drawing view begins its animation.
4.  User clicks Save -> `saveImage` captures the art and puts it in the phone's gallery.

## 8. Simplified explanation
**Explanation in simple words:**
Think of `MainActivity` as the **Conductor of an Orchestra**.
- The `LissajousView` is the **Musician** who actually plays the instrument (draws).
- The `SeekBars` (sliders) are the **Sheet Music** or instructions.
- When you (the user) move a slider, the Conductor (MainActivity) sees it and tells the Musician to change the rhythm or pitch. When you press "Save", the Conductor takes a "photo" of the performance and puts it in an album.
