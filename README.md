# Dropify

Universal cross-platform file sharing application - a universal alternative to AirDrop and Quick Share.

## Supported Platforms
- Android
- iOS (partial - via sharing code)
- Windows
- macOS
- Linux

## Sharing Modes

### MODE A: Nearby Sharing
- Automatically discover nearby Dropify devices
- Display discovered devices with their device names and platform icons
- Allow users to select a device and send files
- Support Android-to-Android
- Support Android-to-iPhone
- Support iPhone-to-Android
- Support Android-to-Windows/macOS/Linux
- Support desktop-to-desktop transfers
- Support desktop-to-mobile transfers

### MODE B: Sharing Code
- Select files
- Press Generate Code
- Receive a unique temporary sharing code
- Receiver opens Dropify, enters the sharing code
- Sees the sender's device name and available files
- Requests a download
- Sender receives an approval popup before any file transfer begins

### MODE C: QR Sharing
- Generate a QR code for a sharing session
- Another device scans the QR code
- Dropify opens the corresponding sharing session
- Show sender information and available files
- Require sender approval before transferring files

## Sender Approval System
Before transferring files, shows:
- Device name
- Operating system
- Requested files
- Total file size

Buttons: APPROVE / REJECT

No file data should be transferred before approval.

## Transfer Functionality
- Multiple files, large files, photos and videos
- Documents, ZIP archives, other file types
- Transfer progress, speed, remaining time
- Pause and resume where supported
- Transfer history
- Failed transfer recovery

## Security
- Encrypted transfers
- Secure temporary pairing codes
- Expiring sharing sessions
- Device authentication
- Sender approval
- Protection against unauthorized access
- No publicly accessible file-sharing links
- No cloud storage requirement

## Interface
- Premium dark interface with purple and blue accents

### Home Screen
- Nearby Devices
- Send Files
- Receive Files
- Enter Sharing Code
- Scan QR Code

### Screens
- Device discovery screen
- Device selection screen
- Incoming approval popup
- Transfer progress screen
- Transfer history
- Settings

## Native Integrations
- Android system share sheet
- Apple iOS share sheet (partial)
- Windows sharing functionality
- macOS sharing functionality
- Drag-and-drop on desktop

## Development Priorities
1. Functional Android application
2. Nearby sharing between Android devices
3. Sharing-code transfers
4. QR sharing
5. Android-to-Windows/Linux/macOS transfers
6. Android-to-iOS transfers
7. Full desktop applications
8. iOS application
9. UI polish and testing

## Repository
- GitHub: https://github.com/xdguyissocoo/Dropify (private)
- APK: releases/Dropify.apk

## Installation Guide

### On Android
1. Download the APK from the GitHub Releases page
2. Install via: `adb install Dropify.apk` or sideload through file manager
3. Launch Dropify and grant required permissions (Bluetooth, Location, Storage, Foreground Service)
4. Select a sharing mode from the home screen

### On Windows
1. Download `Dropify-Windows.zip` from Releases
2. Extract to desired folder
3. Run `run-linkctrl-windows.bat` or `Dropify-Desktop.jar`
4. Grant any firewall/network permissions when prompted
5. Select sharing mode from the UI

### On Linux
1. Download `Dropify-Linux.zip` from Releases
2. Extract: `unzip Dropify-Linux.zip`
3. Run: `cd Dropify-Linux && ./run-linkctrl-linux.sh`
   - Or directly: `java -jar Dropify-Desktop.jar`
4. Required: OpenJDK 17 or newer
   - Debian/Ubuntu: `sudo apt install openjdk-17-jre`
   - Fedora: `sudo dnf install java-17-openjdk`
   - Arch: `sudo pacman -S jdk17-openjdk`
5. Make executable: `chmod +x run-linkctrl-linux.sh`

### On macOS
1. Download `Dropify-macOS.zip` from Releases
2. Extract: `unzip Dropify-macOS.zip`
3. Run: `./run-linkctrl-mac.command`
   - Or directly: `java -jar Dropify-Desktop.jar`
4. Required: Java 17 or newer (or use Adoptium/ Temurin)
5. First run may require right-click → Open to bypass Gatekeeper

### From Source (All Platforms)
1. Clone the repository:
   ```bash
   git clone https://github.com/xdguyissocoo/Dropify.git
   ```
2. Navigate to project directory:
   ```bash
   cd Dropify
   ```
3. For Android:
   ```bash
   # Build APK
   cd app && bash build.sh
   # Or install: ./gradlew assembleDebug
   ```
   - Requires: Android SDK, aapt2, javac, d8 (R8), apksigner
   - Pre-built tools available in Termux: `pkg install aapt2 javac apksigner`
   
   ```bash
   # Build desktop version
   cd desktop-java && gradle jar
   # Or: javac -d classes src/com/dropify/desktop/DropifyDesktop.java
   #      jar cfm Dropify-Desktop.jar manifest.mf -C classes/ .
   ```

### Git Operations
The repository is private and requires authentication:
```bash
# Clone with HTTPS (will prompt for GitHub token)
git clone https://github.com/xdguyissocoo/Dropify.git

# Or with SSH (if key is set up)
git clone git@github.com:xdguyissocoo/Dropify.git
```

## Build Instructions

### Android APK
```bash
# From project root
cd app
bash build.sh          # Full build (all modes)
bash build.sh lite     # Lite mode (phone -> PC only)
```

### Desktop JAR
```bash
cd desktop-java
gradle jar             # Using Gradle
# Or manual:
javac -d classes src/com/dropify/desktop/DropifyDesktop.java
jar cfm Dropify-Desktop.jar manifest.mf -C classes/ .
```

## Releases
- `Dropify.apk` - Android application (20.9 KB, signed)
- `Dropify-Desktop.jar` - Java desktop application (5.4 KB)
- `Dropify-Windows.zip` - Windows distribution (5.6 KB)
- `Dropify-Linux.zip` - Linux distribution (5.6 KB)
- `Dropify-macOS.zip` - macOS distribution (5.6 KB)

## Screenshots
See the GitHub repository for screenshots of the UI on each platform.

## License
Proprietary - All rights reserved. Dropify is a universal cross-platform file sharing application.
