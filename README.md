# 🛡️ CyberAid – Cyberbullying Detection System

**Making Digital Spaces Safer, One Message at a Time.**

CyberAid is a machine-learning-based cyberbullying detection platform designed to identify potentially harmful online communication. By combining Natural Language Processing (NLP), sentiment analysis, and machine-learning techniques, the system aims to promote safer digital interactions.

The project integrates a **Python Flask backend** with an **Android mobile application**, providing users with social networking features and tools to report inappropriate content.

---

## 🌟 Project Highlights

- Intelligent text analysis using Machine Learning and NLP.
- Sentiment analysis to examine the emotional tone of text.
- User-friendly Android application.
- Social interaction through posts, comments, and friend requests.
- Reporting and complaint management.
- Administrator features for managing users and complaints.

## ✨ Key Features

### 👤 User Module
- User registration and login.
- Create and share posts.
- View posts from other users.
- Comment and interact with posts.
- Send and manage friend requests.
- Report inappropriate content.
- Submit complaints to administrators.

### 🛠️ Admin Module
- View registered users.
- Manage user information.
- Review submitted complaints.
- Respond to complaints.
- Monitor reported content.

### 🤖 Machine Learning & NLP
- Text preprocessing and tokenization.
- Stemming and lexicon-based feature extraction.
- Random Forest classification.
- Sentiment analysis using NLTK VADER.
- Analysis of potentially harmful or bullying-related language.

## 🧠 System Workflow

1. **User Input:** Text is submitted through the application.
2. **Text Preprocessing:** The text undergoes preprocessing, tokenization, and stemming.
3. **Feature Extraction:** Relevant text features are generated using a lexicon-based approach.
4. **Classification:** Machine-learning techniques, including Random Forest, analyse the text.
5. **Sentiment Analysis:** NLTK VADER evaluates the sentiment.
6. **Content Assessment:** The analysis helps identify potentially harmful communication.

## 🧰 Technologies Used

| Category | Technology |
|---|---|
| Programming Languages | Python, Java |
| Backend Framework | Flask |
| Machine Learning | Scikit-learn |
| Classification Algorithm | Random Forest |
| Natural Language Processing | NLTK |
| Sentiment Analysis | VADER |
| Deep Learning | TensorFlow / Keras |
| Database | MySQL |
| Mobile Development | Android Studio |
| API Communication | Volley |

## 📁 Project Structure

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

## 🎯 Project Objective

The main objective of CyberAid is to explore the application of Artificial Intelligence and Machine Learning in addressing cyberbullying.

It demonstrates how NLP and sentiment analysis can be used to examine online communication and support the identification of harmful content.

## 🚀 Future Enhancements

- Improve classification performance using larger datasets.
- Introduce multilingual cyberbullying detection.
- Integrate advanced NLP models.
- Develop real-time content monitoring.
- Enhance user privacy and application security.
- Improve content moderation capabilities.

## 👩‍💻 Developer

**Rifa V S**

- GitHub: [github.com/rifavs](https://github.com/rifavs)
- Project Repository: [CyberAid – Cyberbullying Detection](https://github.com/rifavs/cyber-bullying-detection)

---

⭐ If you find this project interesting, feel free to explore the repository!

**Let's work towards a safer digital world. 💙**
