
<strong> **DO NOT DISTRIBUTE OR PUBLICLY POST SOLUTIONS TO THESE LABS. MAKE ALL FORKS OF THIS REPOSITORY WITH SOLUTION CODE PRIVATE. PLEASE REFER TO THE STUDENT CODE OF CONDUCT AND ETHICAL EXPECTATIONS FOR COLLEGE OF INFORMATION TECHNOLOGY STUDENTS FOR SPECIFICS. ** </strong>

# WESTERN GOVERNORS UNIVERSITY  
## D387 – ADVANCED JAVA  
### Student: Branden Vincent Walker  
### Student ID: 011601357  

---

## 📌 Overview

This project was completed as part of the D387 Advanced Java course at Western Governors University. The objective was to develop a multithreaded, cloud-deployable application using a **Java Spring Boot back end** and an **Angular front end**, incorporating features such as language localization, time zone awareness, and currency exchange.

---

## ✅ Project Milestones

**✔️ Part A – Initial Setup**  
- Repository cloned to local environment  
- Angular and Spring Boot project set up and verified

**✔️ Part B – Backend Enhancements**  
- **B1:** Added multithreaded localization with support for English and French  
- **B2:** Implemented real-time currency conversion in USD, CAD, and EUR  
- **B3:** Added dynamic time zone messaging on the homepage

**✔️ Part C – Dockerization & Cloud Strategy**  
- **C1:** Created a multi-stage Dockerfile to package Angular & Spring Boot into one image  
- **C2:** Successfully built and ran the Docker container locally (see `docker ps` output and live browser view)  
- **C3:** Developed and documented a Render.com-based cloud deployment plan

---

## ⚙️ Technologies Used

- Java 17  
- Spring Boot  
- Angular 15  
- Maven  
- Node.js & npm  
- Docker  
- GitLab CI/CD

---

## 🐳 Docker Instructions

To build and run the application locally using Docker:

```bash
docker build -t d387_011601357 .
docker run -d -p 8081:8081 --name d387_011601357 d387_011601357
````

Visit the app in your browser at:
[http://localhost:8081](http://localhost:8081)

---

## ☁️ Cloud Deployment Strategy (Part C3)

Render.com was selected for deployment due to its simplicity and support for Docker-based applications.

**Steps:**

1. Push the repo with Dockerfile to GitLab.
2. Link your Render account to GitLab.
3. Create a new Web Service on Render.
4. Choose "Docker" as the environment and set port to 8081.
5. Deploy and test your service.

---

## 🧑‍🏫 Supplemental Resources

### How to Clone the Repo in IntelliJ:

Use the [Toolbox App](https://www.jetbrains.com/toolbox-app/) to install IntelliJ. Clone the repository via HTTPS and log in with your WGU credentials.

### How to Create a Branch:

* **GitLab:** Click the "+" icon near the branch name, select "New branch," and create it directly from the web interface.
* **IntelliJ:** Go to `Git > New Branch`, name it, check out the branch, and commit/push your changes.

---

