# Team10_BYTIX - CURA Healthcare Platform

Problem Statement 4 - SrustiTechHack 2.0

A comprehensive healthcare platform consisting of multiple Android applications for different user roles.

## Project Structure

```
Team10_BYTIX/
├── backend/            # Python FastAPI backend with Firebase
├── user app/           # Patient/User facing application
├── caregiver app/      # Caregiver management application (Coming soon)
├── admin app/          # Admin dashboard application (Coming soon)
└── README.md
```

## Applications

### 0. Backend API
Unified Python FastAPI backend serving all applications.

**Tech Stack:** Python, FastAPI, Firebase Authentication, JWT

**Features:**
- RESTful API endpoints
- Phone-based OTP authentication with Firebase
- Role-based access control
- Real-time database
- File storage for medical documents

[View Backend README](backend/README.md)

### 1. User App (Patient Application)
Healthcare compliance and management app for patients.

**Features:**
- Splash screen with video branding
- Onboarding flow
- Phone-based authentication (Login, OTP, User Details)
- 6-digit OTP support
- Home dashboard with health tracking
- Caregiver hiring and booking
- **AI-Powered Prescription Analysis** - Gemini API integration
  - Text-based medicine input
  - Automatic SOP generation with daily schedules
  - Medicine tracking with dosage and timing
  - Integrated into appointment workflow
- Medicine ordering
- User profile management

**Tech Stack:** Kotlin, Android XML, MVVM Architecture, Gemini AI

[View User App README](user%20app/README.md)

### 2. Caregiver App (Coming Soon)
Application for caregivers to manage appointments and patient care.

### 3. Admin App (Coming Soon)
Administrative dashboard for platform management.

## Recent Updates

### Latest Features (Development Branch)
- ✅ Gemini AI integration for prescription analysis
- ✅ 6-digit OTP support with fake mode for development
- ✅ Automated SOP generation from medicine information
- ✅ Enhanced appointment workflow with AI-powered care plans
- ✅ Comprehensive error handling and logging

## Development Workflow

- **Main Branch**: Production-ready code
- **Development Branch**: Active development for all apps
- **Feature Branches**: Individual features (optional)

## Getting Started

Each application has its own setup instructions. Navigate to the respective app folder and follow the README.

## Team

Team10_BYTIX - SrustiTechHack 2.0

## License

Proprietary - All rights reserved
