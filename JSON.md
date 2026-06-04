# Fitness Monolith API Documentation

This file provides the JSON request and response formats for all endpoints in the Fitness Monolith project. All responses follow the standardized `ApiResponse` format.

## Standard Response Format
```json
{
  "success": boolean,
  "message": "string",
  "data": object | array | null,
  "errors": object | null,
  "timestamp": "ISO-8601 string"
}
```

---

## 1. Authentication

### Register User
**Endpoint:** `POST /api/auth/register`

**Request Body:**
```json
{
  "email": "user@example.com",
  "password": "securepassword123",
  "firstName": "John",
  "lastName": "Doe",
  "role": "USER"
}
```

**Response Body:**
```json
{
  "success": true,
  "message": "User registered successfully",
  "data": {
    "id": "uuid-string",
    "email": "user@example.com",
    "firstName": "John",
    "lastName": "Doe",
    "role": "USER",
    "createdAt": "2023-10-27T10:00:00",
    "updatedAt": "2023-10-27T10:00:00"
  },
  "timestamp": "2023-10-27T10:00:00"
}
```

### Login
**Endpoint:** `POST /api/auth/login`

**Request Body:**
```json
{
  "email": "user@example.com",
  "password": "securepassword123"
}
```

**Response Body:**
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "jwt-token-string",
    "userResponseDTO": {
      "id": "uuid-string",
      "email": "user@example.com",
      "firstName": "John",
      "lastName": "Doe",
      "role": "USER",
      "createdAt": "2023-10-27T10:00:00",
      "updatedAt": "2023-10-27T10:00:00"
    }
  },
  "timestamp": "2023-10-27T10:00:00"
}
```

---

## 2. Activity Tracking

### Track Activity
**Endpoint:** `POST /api/activity`

**Request Body:**
```json
{
  "userId": "uuid-string",
  "activityType": "RUNNING",
  "duration": 30,
  "calories": 300,
  "weight": 70,
  "additionalMatrics": {
    "distance": 5.2,
    "avgHeartRate": 145
  }
}
```

**Response Body:**
```json
{
  "success": true,
  "message": "Activity tracked successfully",
  "data": {
    "id": "activity-uuid-string",
    "userId": "uuid-string",
    "activityType": "RUNNING",
    "duration": 30,
    "calories": 300,
    "weight": 70,
    "additionalMatrics": {
      "distance": 5.2,
      "avgHeartRate": 145
    },
    "createdAt": "2023-10-27T10:05:00",
    "updatedAt": "2023-10-27T10:05:00"
  },
  "timestamp": "2023-10-27T10:05:00"
}
```

### Get User Activities
**Endpoint:** `GET /api/activity/user/{userId}`

**Response Body:**
```json
{
  "success": true,
  "message": "User activities retrieved successfully",
  "data": [
    {
      "id": "activity-uuid-string",
      "userId": "uuid-string",
      "activityType": "RUNNING",
      "duration": 30,
      "calories": 300,
      ...
    }
  ],
  "timestamp": "2023-10-27T10:10:00"
}
```

---

## 3. Recommendations

### Generate Recommendation
**Endpoint:** `POST /api/recommendation/generate`

**Request Body:**
```json
{
  "userId": "uuid-string",
  "activityId": "activity-uuid-string",
  "type": "WORKOUT_PLAN",
  "recommendations": "Increase pace for next run",
  "improvements": ["Consistency", "Speed"],
  "suggestions": ["Hydrate more", "Stretch after run"],
  "safety": ["Do not overtrain"]
}
```

**Response Body:**
```json
{
  "success": true,
  "message": "Recommendation generated successfully",
  "data": {
    "id": "rec-uuid-string",
    "type": "WORKOUT_PLAN",
    "recommendations": "Increase pace for next run",
    "improvements": ["Consistency", "Speed"],
    "suggestions": ["Hydrate more", "Stretch after run"],
    "safety": ["Do not overtrain"],
    "createdAt": "2023-10-27T10:15:00",
    "updatedAt": "2023-10-27T10:15:00"
  },
  "timestamp": "2023-10-27T10:15:00"
}
```

### Get User Recommendations
**Endpoint:** `GET /api/recommendation/user/{userId}`

**Response Body:**
```json
{
  "success": true,
  "message": "User recommendations retrieved successfully",
  "data": [
    {
      "id": "rec-uuid-string",
      "type": "WORKOUT_PLAN",
      ...
    }
  ],
  "timestamp": "2023-10-27T10:20:00"
}
```

### Get Activity Recommendations
**Endpoint:** `GET /api/recommendation/activity/{activityId}`

**Response Body:**
```json
{
  "success": true,
  "message": "Activity recommendations retrieved successfully",
  "data": [
    {
      "id": "rec-uuid-string",
      "type": "WORKOUT_PLAN",
      ...
    }
  ],
  "timestamp": "2023-10-27T10:25:00"
}
```

---

## Error Handling Examples

### Validation Error (400 Bad Request)
```json
{
  "success": false,
  "message": "Validation failed",
  "errors": {
    "email": "Email is required",
    "password": "Password must be at least 8 characters long"
  },
  "timestamp": "2023-10-27T10:30:00"
}
```

### Resource Not Found (404 Not Found)
```json
{
  "success": false,
  "message": "User not found with ID: invalid-uuid",
  "timestamp": "2023-10-27T10:35:00"
}
```

### Unauthorized (401 Unauthorized)
```json
{
  "success": false,
  "message": "Invalid email or password",
  "timestamp": "2023-10-27T10:40:00"
}
```
