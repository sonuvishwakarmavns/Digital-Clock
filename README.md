# 🕒 DigitalClock – Java Swing Digital Clock

A simple digital clock GUI application built using Java Swing. It displays the **current time** and **date**, and updates every second.

## 📂 File

**`DigitalClock.java`**

## 🚀 Features

* Real-time display of current time in `hh:mm:ss a` format (e.g., 03:45:12 PM)
* Current date display in `dd:MM:yyyy` format (e.g., 25:09:2025)
* Simple, customizable UI using Swing components
* Uses `JFrame`, `JLabel`, `SimpleDateFormat`, and `Calendar`

---

## 🧩 Components

### 1. **Labels**

* `l1`: Displays current time
* `l2`: Displays current date

### 2. **Date/Time Formats**

* `d1`: Time format (`hh:mm:ss a`)
* `d2`: Date format (`dd:MM:yyyy`)

---

## 🛠 Methods

### 🔹 `setComponets()`

Initializes the labels, sets fonts and colors, adds them to the frame, and starts the clock updates.

### 🔹 `setTime()`

Continuously updates the time and date every second using an infinite loop and `Thread.sleep(1000)`.

> ⚠️ Note: This method runs on the main thread, which may block UI updates or cause the application to become unresponsive. Ideally, this should run on a separate thread or use a `javax.swing.Timer`.

---

## 🖥 Usage

### 🔧 Compile

```bash
javac DigitalClock.java
```

### ▶️ Run

```bash
java DigitalClock
```

---

## 📸 GUI Preview (Conceptual)

```
 -------------------------------------
|                                     |
|          03:45:12 PM                |
|          25:09:2025                 |
|                                     |
 -------------------------------------
```

---

## 📌 Notes

* Uses **absolute positioning** (`setLayout(null)`), which may not scale well on different screen sizes. Consider using layout managers for better flexibility.
* Colors are set to `RED.brighter()` for foreground and `BLACK` for background.
* Fonts used: `Verdana`, bold, size `40`.

---

## ✅ Possible Improvements

* Run the `setTime()` method on a separate thread or use `javax.swing.Timer` to avoid freezing the UI.
* Make the UI responsive by using layout managers (`GridLayout`, `FlowLayout`, etc.)
* Add AM/PM distinction with iconography or change themes.

---

## 🧑‍💻 Author

This application was created as a basic example of Java GUI programming using Swing.

---

## 🖼 Screenshot

Here is a preview of the digital clock GUI:

![Digital Clock Screenshot](project-digital-clock.jpg)

