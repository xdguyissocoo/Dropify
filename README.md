# Dropify

Universal cross-platform file sharing application - a universal alternative to AirDrop and Quick Share.

## Supported Platforms
- Android
- iOS
- Windows
- macOS
- Linux

## Sharing Modes

### MODE A: Nearby Sharing
- Automatically discover nearby Dropify devices
- Display discovered devices with device names and platform icons
- Send files to selected devices
- Cross-platform support (Android-to-Android, Android-to-iOS, desktop-to-mobile, etc.)

### MODE B: Sharing Code
- Generate a unique temporary sharing code
- Enter sharing code to receive files
- View sender's device name and available files
- Request download with sender approval

### MODE C: QR Sharing
- Generate QR code for sharing session
- Scan QR code to open corresponding session
- View sender information and available files
- Require sender approval before transferring

## Sender Approval System
Before transferring files, shows:
- Device name
- Operating system
- Requested files
- Total file size

Buttons: APPROVE / REJECT

No file data transferred before approval.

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
- Sender approval protection
- No publicly accessible file-sharing links
- No cloud storage requirement

## Interface
- Premium dark interface with purple and blue accents
- Home screen: Nearby Devices, Send Files, Receive Files, Enter Sharing Code, Scan QR Code
- Device discovery, selection, incoming approval popup
- Transfer progress screen, transfer history
- Settings page

## Native Integrations
- Android system share sheet
- Apple iOS share sheet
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
- GitHub: https://github.com/xdguyissocoo/Dropify
- APK: releases/Dropify.apk

## Build Instructions
See documentation for building the Android APK.