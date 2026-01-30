# Gemini API Integration Setup Guide

## Overview
This app integrates Google's Gemini AI to analyze prescription images and generate Standard Operating Procedures (SOPs) for medication schedules.

## Features
- 📸 Upload prescription images from gallery or camera
- 🔍 AI-powered extraction of medicine information
- 📋 Automatic SOP generation with daily schedules
- ⚠️ Precautions and warnings for medicines
- 💊 Structured medicine list with dosage, frequency, and timing

## Setup Instructions

### 1. Get Gemini API Key

1. Go to [Google AI Studio](https://makersuite.google.com/app/apikey)
2. Sign in with your Google account
3. Click "Create API Key"
4. Copy the generated API key

### 2. Add API Key to the App

Open the file: `user app/app/src/main/java/com/curo/compliance/data/service/GeminiService.kt`

Replace this line:
```kotlin
private val apiKey = "YOUR_GEMINI_API_KEY_HERE"
```

With your actual API key:
```kotlin
private val apiKey = "AIzaSy..."  // Your actual key
```

### 3. Build and Run

1. Sync Gradle dependencies
2. Build the project
3. Run on device or emulator

## Usage Flow

1. **Navigate to Prescription Upload**
   - User clicks on "Upload Prescription" button
   
2. **Select Image**
   - Choose "Select from Gallery" to pick existing image
   - OR choose "Take Photo" to capture new image
   
3. **Analyze**
   - Click "Analyze Prescription" button
   - Wait for AI processing (usually 3-10 seconds)
   
4. **View Results**
   - See extracted medicines with details
   - View daily medication schedule
   - Read precautions and warnings
   - Save to profile

## Data Structure

### Medicine Information
- Name
- Dosage (e.g., 500mg)
- Frequency (e.g., Three times daily)
- Duration (e.g., 7 days)
- Timing (e.g., After meals)
- Special instructions

### SOP Schedule
- Time slots (e.g., 08:00 AM, 02:00 PM, 08:00 PM)
- Medicines for each time
- Instructions for each slot

## Security Note

⚠️ **Important**: The API key is embedded in the app code. For production:
- Move API calls to backend server
- Use environment variables
- Implement proper API key rotation
- Add rate limiting

## API Costs

Gemini API pricing (as of 2024):
- Free tier: 60 requests per minute
- Paid tier: Check [Google AI Pricing](https://ai.google.dev/pricing)

## Troubleshooting

### "Failed to analyze prescription"
- Check internet connection
- Verify API key is correct
- Ensure image is clear and readable

### "Empty response from Gemini"
- Image might be too blurry
- Prescription text not visible
- Try with a clearer image

### Build errors
- Sync Gradle
- Clean and rebuild project
- Check all dependencies are downloaded

## Future Enhancements

- [ ] Offline mode with cached results
- [ ] Multi-language prescription support
- [ ] Handwritten prescription OCR
- [ ] Medicine interaction warnings
- [ ] Reminder notifications
- [ ] Backend integration for secure API calls

## Support

For issues or questions:
- Check Gemini API documentation
- Review error logs in Logcat
- Test with sample prescription images
