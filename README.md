# NEWS Score Calculator

## Overview

This application calculates a NEWS (National Early Warning Score) based on:

- Body Temperature
- Heart Rate
- Respiratory Rate

The score is calculated on the backend using predefined scoring ranges.

## Technology Stack

Backend
- Java 21
- Spring Boot

Frontend
- Angular 20
- TypeScript
- SCSS

## Running the Application

### Backend

```bash
./gradlew bootRun
```

Application runs on:

```text
http://localhost:8080
```

### Frontend

```bash
npm install
ng serve
```

Application runs on:

```text
http://localhost:4200
```

## Features

- NEWS score calculation
- Server-side validation
- Error handling for invalid measurements
- Responsive Angular UI
- REST API integration

## Assumptions

- All validation is performed on the server side as required.
- Values outside the defined NEWS ranges are considered invalid.
- The final NEWS score is the sum of individual measurement scores.
