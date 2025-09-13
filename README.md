# Java Swing Notepad

A simple and functional Notepad application built using Java Swing, offering basic text editing capabilities with a clean user interface.

## Features

- Text editing and manipulation
- Custom font selection
- Scrollable text area
- Clean and intuitive user interface
- Window size: 800x600 pixels
- Monospaced font (14pt) by default

## Technical Details

- Built with Java and Swing framework
- Uses Maven for project management
- Custom JFontChooser implementation for font selection
- Implements standard text editor functionalities

## Project Structure

```
src/
    main/
        java/
            org/
                example/
                    Main.java         # Main application class
                    JFontChooser.java # Custom font chooser implementation
```

## Build and Run

1. Ensure you have Java JDK and Maven installed
2. Clone the repository
3. Build the project:
   ```
   mvn clean install
   ```
4. Run the application:
   ```
   mvn exec:java
   ```

## Development

The project is structured using Maven and follows standard Java project conventions. The main application window is implemented in `Main.java`, while `JFontChooser.java` provides custom font selection functionality.

## Requirements

- Java JDK 8 or higher
- Maven 3.x
- Swing (included in JDK)
