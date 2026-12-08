# Common Screens App (Assignment 2)

Android application (Java + XML) with common screens used in most apps. Authentication and password recovery are simulated locally (no backend).

## Features

- **Splash Screen:** app name and icon, auto-navigates to Login after 2 seconds
- **Login:** email and password validation, links to Register and Forgot Password
- **Register:** name, email, password, confirm password with validation
- **Forgot Password:** email validation and simulated recovery link
- **Reset Password:** new password and confirm password with validation
- **Dashboard:** 2x2 grid of module cards (Profile, Messages, Settings, About), each with icon and text
- **Profile:** shows user name and email, with Logout

## Technical Highlights

- **Layouts:** LinearLayout, GridLayout (Dashboard), ConstraintLayout (Forgot Password)
- **Resources:** strings.xml, colors.xml and night-mode colors (values-night)
- **Input controls:** text, email and password EditText
- **Event handling:** button clicks and input validation
- **Navigation:** explicit Intents between Activities

## Navigation Flow

Splash -> Login

Login -> Register -> (success) -> Login

Login -> Forgot Password -> Reset Password -> Login

Login (success) -> Dashboard -> Profile -> Logout -> Login

## Test Credentials

- Email: zeeshan@test.com
- Password: 123456

## Author

Zeeshan Haider
