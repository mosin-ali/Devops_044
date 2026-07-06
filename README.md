# BMI Calculator (Java Swing)

A user-friendly **BMI (Body Mass Index) calculator** desktop application built with **Java Swing**.

## Features
- Input fields: **Age**, **Gender**, **Height (cm)**, **Weight (kg)**
- Live/instant calculation on button press
- Displays:
  - BMI value
  - BMI category (Underweight / Normal / Overweight / Obese)

## Formula
\[
BMI = \frac{Weight(kg)}{Height(m)^2}
\]
Where \(Height(m) = Height(cm) / 100\).

---

## Prerequisites
- Java 17+ (or Java 11+)
- Docker (only if you want to run via container)
- Git + GitHub account

---

## Build & Run (Local)
From this repository folder:

```bash
javac Calculate.java
java Calculate
```

---

## Docker
This project includes a `Dockerfile` that builds and runs the Swing app.

> Note: Docker desktop/GUI forwarding is environment-specific. The container will start the Java app; you may need X11/Wayland forwarding for GUI display depending on your host setup.

### 1) Pull the Docker image
If you already pushed the image to a registry, use:

```bash
docker pull <your-registry>/<your-image>:<tag>
```

### 2) Run the image as a container
```bash
docker run --rm -it <your-registry>/<your-image>:<tag>
```

### 3) Create a container from the image
```bash
docker create --name bmi-calculator <your-registry>/<your-image>:<tag>
```

### 4) Start the created container
```bash
docker start bmi-calculator
```

### 5) Stop a running container
```bash
docker stop bmi-calculator
```

---

## GitHub workflow
1. Initialize git and commit initial implementation.
2. Push to GitHub.
3. Clone repo into a new directory.
4. Make small UI improvement (theme/button change) and commit.
5. Push the improvement to the same repo.

---

## Files
- `Calculate.java` — BMI calculator Swing application
- `Dockerfile` — Docker build/run instructions
- `README.md` — project documentation

