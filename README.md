# Speak@Answer – Real-Time Voice Answer System 🎙️💬

![Project Screenshot](Screenshot_2.png) 

**Speak@Answer** is a real-time voice answering system. Users speak their query on the frontend, the backend fetches data from a third-party website using **JSoup**, and the response is sent back instantly to the frontend.  

**Special Feature:** If the voice - input is not working, users can **type their query manually** and still get real-time answers.

---

## 🛠️ Technologies Used

- **Java 17** – Backend programming.  
- **Spring Boot** – REST API and WebSocket support.  
- **Maven** – Dependency management.  
- **JSoup** – Parse and extract data from third-party websites.  
- **WebSocket** – Real-time frontend-backend communication.  
- **HTML / CSS / JavaScript** – Frontend voice interface.  
- **Postman** – API testing.

---

## ⚙️ Dependencies

- Spring Boot Starter Web  
- Spring Boot Starter Security (optional for future security)  
- JSoup  
- Lombok (optional)  
- Spring Boot Starter Test / JUnit Jupiter  

---

## 🔄 Application Flow

1. User speaks a query on the frontend **or types the query manually**.  
2. WebSocket sends the query to the backend.  
3. Backend uses **JSoup** to fetch relevant data from a third-party URL.  
4. Backend sends the answer back via WebSocket in **real-time**.  
5. Frontend displays the answer as text (optionally with speech synthesis).  

---

## 📝 API Endpoint

| HTTP Method | Endpoint | Description |
|-------------|---------|-------------|
| GET | `/api/voice/query?text={query}` | Fetch answer for the given query using JSoup scraping. Returns data in real-time via WebSocket. |



![Project Screenshot](Screenshot_1.png)


---

# ✅ Summary

**Speak@Answer** is a real-time voice answering system designed to provide instant responses to user queries. Key highlights of the project include:

- **Real-Time Voice Interaction:** Users can speak their query and receive answers immediately.
- **Manual Query Input:** If voice input is not working, users can type their query and still get accurate results.
- **Dynamic Data Fetching:** Uses JSoup to scrape and extract relevant information from third-party websites.
- **WebSocket Integration:** Ensures seamless real-time communication between frontend and backend.
- **Frontend Interface:** Simple and interactive UI built with HTML, CSS, and JavaScript.
- **Image Support:** Answers can include images to enhance clarity and context.
- **Lightweight & Scalable:** Built with Spring Boot and Java 17, ensuring robust performance.
