# Figure Lissajous

An Android application for interactive exploration and visualization of Lissajous figures.

## Features

- **Interactive Controls**: Adjust horizontal and vertical frequencies in real-time.
- **Dynamic Animation**: Watch the figures being drawn step-by-step with adjustable duration (1-10 seconds).
- **Export Functionality**: Save your favorite patterns to the system gallery as PNG images, complete with mathematical formulas and parameter values.
- **Modern Android Implementation**: 
    - Custom Views with optimized `onDraw` logic.
    - Scoped storage integration via `MediaStore`.
    - Edge-to-Edge support.

## How to Use

1. Use the **Frequency X** and **Frequency Y** sliders to select the pattern ratio.
2. Use the **Duration** slider to set how fast or slow you want the drawing to be.
3. Tap **Start Drawing** to begin the animation.
4. Tap **Save** to export a high-quality capture of the figure to your device's Gallery (Pictures/Lissajous).

## Technical Details

- **Language**: Java
- **UI Framework**: Android XML Layouts / Custom Views
- **Formula**:
  - $x = \sin(A \cdot t + \pi/2)$
  - $y = \sin(B \cdot t)$
  - where $A$ and $B$ are the selected frequencies.

## Development

The project follows a standard Android project structure with a single `:app` module.
- `LissajousView`: The core engine for math and rendering.
- `MainActivity`: The controller for user interactions and storage tasks.
