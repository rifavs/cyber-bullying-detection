# 🛡️ CyberAid – Cyberbullying Detection System

\<p align="center">
&#x20; \<strong>Making Digital Spaces Safer, One Message at a Time.\</strong>
\</p>

\<p align="center">   An intelligent cyberbullying detection platform that combines Machine Learning, Natural Language Processing, and Android technology to help identify and report harmful online content. \</p>

\<p align="center">   \<img src="[https://img.shields.io/badge/Python-3776AB?style=for-the-badge&logo=python&logoColor=white](https://img.shields.io/badge/Python-3776AB?style=for-the-badge\&logo=python\&logoColor=white)" alt="Python"/>   \<img src="[https://img.shields.io/badge/Flask-000000?style=for-the-badge&logo=flask&logoColor=white](https://img.shields.io/badge/Flask-000000?style=for-the-badge\&logo=flask\&logoColor=white)" alt="Flask"/>   \<img src="[https://img.shields.io/badge/Machine%20Learning-FF6F00?style=for-the-badge](https://img.shields.io/badge/Machine%20Learning-FF6F00?style=for-the-badge)" alt="Machine Learning"/>   \<img src="[https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge\&logo=android\&logoColor=white)" alt="Android"/>   \<img src="[https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge\&logo=mysql\&logoColor=white)" alt="MySQL"/> \</p>

---

## 🌟 Overview

Cyberbullying has become a growing concern in today's digital world. Harmful messages, offensive comments, and online harassment can negatively affect individuals and their well-being.

**CyberAid** is a cyberbullying detection system designed to help create a safer online environment. It uses Natural Language Processing (NLP), Machine Learning, and sentiment analysis techniques to examine text and identify potentially harmful content.

The project combines a Python-based Flask backend with an Android application, providing users with social interaction features and tools to report inappropriate content.

## ✨ Key Features

### 👤 User Features

- User registration and secure login functionality.
- Create and upload posts.
- View posts shared by other users.
- Comment and interact with posts.
- Send and manage friend requests.
- Report inappropriate or harmful content.
- Submit complaints to the administrator.

### 🛠️ Admin Features

- View and manage registered users.
- Review submitted complaints.
- Respond to user complaints.
- Monitor reported content.

### 🤖 Intelligent Detection

- Text preprocessing and tokenization.
- NLP-based feature extraction.
- Random Forest classification.
- Sentiment analysis using NLTK VADER.
- Identification of potentially harmful or bullying-related text.

## 🧠 How It Works

CyberAid analyses text using NLP and machine-learning techniques to help identify potentially harmful language.

1. **Text Input:** A user submits text through the application.
2. **Preprocessing:** Text is processed using tokenization and stemming.
3. **Feature Extraction:** Text features are generated using a lexicon-based approach.
4. **Classification:** Machine-learning techniques, including Random Forest, are used for text classification.
5. **Sentiment Analysis:** NLTK VADER analyses the sentiment of the text.
6. **Result:** The system uses the analysis to help identify potentially harmful content.

## 🧰 Tech Stack

| Category                 | Technologies                |
| ------------------------ | --------------------------- |
| Programming Language     | Python, Java                |
| Backend                  | Flask                       |
| Machine Learning         | Scikit-learn, Random Forest |
| NLP                      | NLTK, VADER                 |
| Deep Learning Experiment | TensorFlow / Keras          |
| Database                 | MySQL                       |
| Mobile Application       | Android Studio              |
| API Communication        | Flask API, Volley           |

## 📂 Project Structure

```text
cyber-bullying-detection/
│
├── Cyber/
│   ├── main.py
│   ├── api.py
│   ├── admin.py
│   ├── user.py
│   ├── public.py
│   ├── database.py
│   ├── core.py
│   ├── polarity.py
│   ├── predict.py
│   ├── RandomForestClassifier.py
│   └── MLcode.py
│
├── ImageTextSurgery2/
│   └── app/
│       └── src/
│           └── main/
│               ├── java/
│               └── AndroidManifest.xml
│
└── README.md
```

## ⚙️ Getting Started

Follow these steps to explore and run the project.

### 1. Clone the Repository

```bash
git clone https://github.com/rifavs/cyber-bullying-detection.git
```

```bash
cd cyber-bullying-detection
```

### 2. Set Up Python Environment

```bash
cd Cyber
```

```bash
python -m venv venv
```

Activate the environment:

**Windows**

```bash
venv\Scripts\activate
```

**Linux / macOS**

```bash
source venv/bin/activate
```

### 3. Install Dependencies

Install the Python libraries required by the project, including its Flask, NLP, and machine-learning dependencies.

> A verified `requirements.txt` is not currently included. Dependency versions and installation requirements should be documented before setting up a fresh environment.

### 4. Configure MySQL

- Install and start MySQL.
- Create the database named `cyber_bullying1`.
- Configure the database connection in the project.
- Ensure the required tables are available.

### 5. Run the Flask Backend

```bash
python main.py
```

The Flask application runs on port **5888**.

### 6. Run the Android Application

1. Open Android Studio.
2. Select **Open Project**.
3. Choose the `ImageTextSurgery2` directory.
4. Allow Gradle to synchronize.
5. Configure the backend address for your emulator or Android device.
6. Run the application.

## 🔮 Future Improvements

- Improve detection accuracy with larger and more diverse datasets.
- Integrate advanced NLP and deep-learning models.
- Support multilingual cyberbullying detection.
- Introduce real-time content monitoring.
- Enhance reporting and moderation capabilities.
- Improve application security and user privacy.

## 🎯 Project Objective

The primary objective of CyberAid is to explore how Machine Learning and Natural Language Processing can be applied to identify harmful online communication and support safer digital interactions.

## 👩‍💻 Developed By

**Rifa V S**

Master of Computer Applications (MCA)

GitHub: [@rifavs](https://github.com/rifavs)

---

\<p align="center">   ⭐ If you find this project interesting, consider giving it a star! \</p>

\<p align="center">   \<strong>Let's make the digital world a safer place. 💙\</strong> \</p>
