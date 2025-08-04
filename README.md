<h1 align="center">🚀 Jenkins As Code – Fully Automated Setup with Docker</h1>

<p align="center">
  <img src="images/setup.png" width="700" alt="Jenkins Setup Screenshot">
</p>

---

## 🧠 Why This Project?

> Setting up Jenkins every time manually? Boring.  
> Automating Jenkins setup with **Docker + Groovy + Configuration-as-Code**? Now we’re talking. 🔥

This repo lets you spin up a fully configured Jenkins instance in **one command** – fast, repeatable, and dev-friendly. Perfect for local DevOps labs, CI/CD demos, or bootstrapping real-world pipelines.

---

## 🎯 Features

✅ Based on `jenkins/jenkins:latest`  
🔌 Pre-installed Plugins via `plugins.txt`  
🔐 Auto User Creation via Groovy script  
⚙️ Full Jenkins Configuration via `casc.yaml`  
💾 Dockerized for Portability  
🚀 Setup Jenkins in under 1 minute  

---

## 🛠️ Quick Start (Run It Now)

```bash
git clone https://github.com/your-username/demo-jenkins-as-a-code.git
cd demo-jenkins-as-a-code

# Build Jenkins Docker Image
docker build -t jenkins-as-a-code .

# Run the Container
docker run -d -p 8080:8080 -v jenkins_home:/var/jenkins_home --name jenkins jenkins-as-a-code
```
🖥️ Access Jenkins at: http://localhost:8080

🧾 Default admin credentials: defined in init.groovy.d/basic-security.groovy

📸 Screenshots 
Initial Setup	Dashboard

<img width="1919" height="1199" alt="Screenshot 2025-08-04 213453" src="https://github.com/user-attachments/assets/56bee3f6-cc2b-4826-bdee-1a5bfad33f95" />

<img width="1919" height="1199" alt="Screenshot 2025-08-04 213537" src="https://github.com/user-attachments/assets/193de3b6-e03c-4b88-8bdf-2aef6a5ae26b" />

<img width="1919" height="1199" alt="Screenshot 2025-08-04 213557" src="https://github.com/user-attachments/assets/f0f63a9e-d1e3-4261-9213-c590ecba7415" />

🎥 Demo Video
▶️ Watch Full Demo (or upload to YouTube and insert link here)
[Uploading recording.webm…]()


🔍 Project Structure
```bash

.
├── Dockerfile                # Jenkins Docker setup
├── plugins.txt              # List of Jenkins plugins
├── casc.yaml                # Jenkins Configuration as Code
├── init.groovy.d/           # Groovy scripts for auto-setup
│   └── basic-security.groovy
├── images/                  # Screenshots for README
│   ├── setup.png
│   └── dashboard.png
└── demo.mp4                 # Video demo

```
🙌 Contribute or Connect
Have an idea to make this better? Want to create your own DevOps labs faster?

Open an Issue or PR — or just connect with me! I’d love to collaborate. 🤝

📧 aniketpurohti851@gmail.com
🔗 LinkedIn – Aniket Purohit


