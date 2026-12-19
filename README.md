# 📝 Note Room

A simple and modern **Android Notes Application** built using **Kotlin, Jetpack Compose, Room Database, and MVVM architecture**.

The app allows users to create, read, update, and delete notes with a clean Material 3 interface and colorful note cards.

## ✨ Features

- 📝 Create new notes
- 📖 View complete note details
- ✏️ Edit and update existing notes
- 🗑️ Delete notes
- 🎨 Different colors for note cards
- 💾 Offline storage using Room Database
- ⚡ Real-time UI updates
- 📅 Displays note creation date and time
- 📱 Modern UI using Jetpack Compose

## 🛠️ Tech Stack

- **Kotlin**
- **Jetpack Compose**
- **Room Database**
- **MVVM Architecture**
- **StateFlow**
- **Coroutines**
- **Material 3**

## 📱 App Screens

### 1. Create Note

Users can enter a title and content to create a new note. All notes are stored locally using Room Database and displayed automatically in the notes list.

<img width="306" height="639" alt="Screenshot 2026-12-19 at 2 56 47 PM" src="https://github.com/user-attachments/assets/e3ab33bb-5f31-4cf0-90b4-e7fd248a369c" />


### 2. Read Note

Tap any note to open its detail screen. The complete note content, creation date and time are displayed along with options to edit or delete the note.

<img width="308" height="636" alt="Screenshot 2026-12-19 at 2 57 05 PM" src="https://github.com/user-attachments/assets/10aad0d7-e089-444b-94d9-e03b8d213bd7" />


### 3. Edit Note

Existing notes can be edited directly. The current title and content are automatically loaded into the form and saved back to Room after updating.

<img width="303" height="623" alt="Screenshot 2026-12-19 at 2 58 52 PM" src="https://github.com/user-attachments/assets/f81d819c-1487-46ff-aa96-3f9378282811" />


## 🏗️ Architecture

The application follows the **MVVM (Model-View-ViewModel)** architecture:

```text
Jetpack Compose UI
        ↓
    ViewModel
        ↓
    Repository
        ↓
       DAO
        ↓
 Room Database
```

## 📂 Project Structure

```text
com.amrisha.note_room
│
├── data
│   ├── local
│   │   ├── Note
│   │   ├── NoteDao
│   │   └── NoteDatabase
│   │
│   └── repository
│       └── NoteRepository
│
├── ui
│   ├── screens
│   │   ├── NoteScreen
│   │   └── ReadNoteScreen
│   │
│   └── theme
│
└── MainActivity
```

## 🔄 CRUD Operations

| Operation | Implementation |
|---|---|
| Create | Add a new note |
| Read | Display saved notes |
| Update | Edit an existing note |
| Delete | Remove a note |

## 🚀 What I Learned

Through this project, I practiced:

- Implementing Room Database in Android
- Performing CRUD operations
- Using DAO and Repository layers
- Managing UI state with ViewModel and StateFlow
- Using Kotlin Coroutines
- Building modern interfaces with Jetpack Compose
- Applying MVVM architecture in a practical Android project

## 👩‍💻 Author

**Amrisha Maurya**

Android Developer | Kotlin | Jetpack Compose
