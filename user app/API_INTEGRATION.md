# API Integration Guide

## Overview
The Android app is now connected to the Python FastAPI backend with Supabase.

## What's Been Added

### 1. Dependencies (build.gradle.kts)
- Retrofit 2.9.0 - HTTP client
- OkHttp 4.12.0 - Network layer
- Gson - JSON parsing
- Coroutines - Async operations
- Lifecycle & ViewModel - Architecture components

### 2. Data Layer Structure

```
app/src/main/java/com/curo/compliance/
├── data/
│   ├── api/
│   │   ├── ApiService.kt          # API endpoints interface
│   │   └── RetrofitClient.kt      # Retrofit configuration
│   ├── model/
│   │   ├── AuthModels.kt          # Auth request/response models
│   │   └── UserModels.kt          # User data models
│   └── repository/
│       ├── AuthRepository.kt      # Auth business logic
│       └── UserRepository.kt      # User business logic
└── utils/
    └── PreferenceManager.kt       # Local storage for tokens
```

### 3. API Endpoints Implemented

#### Authentication
- `POST /api/auth/send-otp` - Send OTP to phone
- `POST /api/auth/verify-otp` - Verify OTP and login
- `POST /api/auth/logout` - Logout user

#### Users
- `GET /api/users/profile` - Get user profile
- `PUT /api/users/profile` - Update user profile
- `POST /api/users/complete-registration` - Complete registration

### 4. Updated Fragments

#### LoginFragment
- Calls `sendOTP()` API
- Shows OTP in toast (dev mode)
- Handles loading states
- Error handling with user feedback

#### OtpFragment
- Calls `verifyOTP()` API
- Saves auth token locally
- Routes to user details (new user) or home (existing user)
- Handles loading and error states

### 5. Local Storage (PreferenceManager)
Stores:
- Access token
- User ID
- Phone number
- Login status

## Backend URL Configuration

**File**: `RetrofitClient.kt`

```kotlin
private const val BASE_URL = "http://10.0.2.2:8000/"
```

### For Different Environments:

**Android Emulator (Local Backend)**:
```kotlin
private const val BASE_URL = "http://10.0.2.2:8000/"
```

**Physical Device (Same Network)**:
```kotlin
private const val BASE_URL = "http://192.168.x.x:8000/"  // Your computer's local IP
```

**Production**:
```kotlin
private const val BASE_URL = "https://your-backend-url.com/"
```

## Testing the Integration

### 1. Start Backend Server
```bash
cd backend
python -m venv venv
source venv/bin/activate  # Windows: venv\Scripts\activate
pip install -r requirements.txt
uvicorn app.main:app --reload
```

### 2. Configure Supabase
- Create a Supabase project
- Copy `.env.example` to `.env`
- Add your Supabase credentials

### 3. Run Android App
- Sync Gradle
- Run on emulator or device
- Test login flow

## API Flow

### Login Flow:
1. User enters phone number → `LoginFragment`
2. App calls `POST /api/auth/send-otp`
3. Backend sends OTP (shows in toast for dev)
4. User enters OTP → `OtpFragment`
5. App calls `POST /api/auth/verify-otp`
6. Backend returns token + user info
7. App saves token locally
8. Routes to home (existing) or user details (new)

## Error Handling

All API calls return `Result<T>`:
```kotlin
result.onSuccess { data ->
    // Handle success
}

result.onFailure { error ->
    // Handle error
    Toast.makeText(context, error.message, Toast.LENGTH_SHORT).show()
}
```

## Next Steps

1. ✅ Authentication API integrated
2. ⏳ Add caregiver API calls
3. ⏳ Add medicine API calls
4. ⏳ Add health tracking API
5. ⏳ Implement proper error handling UI
6. ⏳ Add loading indicators
7. ⏳ Implement token refresh logic

## Security Notes

- Tokens stored in SharedPreferences (consider encrypting)
- HTTPS required for production
- Add ProGuard rules for release builds
- Implement certificate pinning for production
