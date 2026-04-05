# Trend-Trove — Spring Boot + AI Chatbot Setup Guide

## What's included
- `pom.xml` — Maven dependencies
- `src/` — Full Spring Boot backend
- `chatbot-widget.html` — Drop-in chatbot UI for your index.html

---

## Step 1: Install Java 17

Download from: https://adoptium.net (choose Java 17 LTS)
Verify: `java -version`

---

## Step 2: Get a free Anthropic API key

1. Go to https://console.anthropic.com
2. Sign up and create an API key
3. Open `src/main/resources/application.properties`
4. Replace `YOUR_ANTHROPIC_API_KEY_HERE` with your key

---

## Step 3: Run the Spring Boot backend

### Option A — IntelliJ IDEA (recommended for beginners)
1. Open IntelliJ → File → Open → select the `trend-trove` folder
2. IntelliJ will auto-import Maven dependencies (wait ~2 min)
3. Open `TrendTroveApplication.java` → click the green ▶ Run button

### Option B — Terminal
```bash
cd trend-trove
./mvnw spring-boot:run        # Mac/Linux
mvnw.cmd spring-boot:run      # Windows
```

The server starts at: http://localhost:8080

---

## Step 4: Test your APIs

Open a browser and visit:
- http://localhost:8080/api/products          → all products (JSON)
- http://localhost:8080/api/products/category/kids → kids only
- http://localhost:8080/h2-console            → database viewer (dev only)

Test the chatbot:
```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"message": "Do you have shoes for kids?"}'
```

---

## Step 5: Add the chatbot to your index.html

1. Open `chatbot-widget.html`
2. Copy everything inside
3. Paste it just before `</body>` in your `index.html`
4. Open `index.html` in your browser — you'll see the red chat button (bottom right)

---

## Step 6: Open your index.html with Live Server

Use VS Code → right-click `index.html` → "Open with Live Server"
OR just open the file directly in Chrome.

The page already has:
```js
fetch("http://localhost:8080/api/products")  // ✅ already in your code!
```
This will now load real products from Spring Boot.

---

## Project structure

```
trend-trove/
├── pom.xml
├── chatbot-widget.html          ← paste into index.html
└── src/main/
    ├── java/com/trendtrove/
    │   ├── TrendTroveApplication.java   ← entry point
    │   ├── controller/
    │   │   ├── ProductController.java   ← GET /api/products
    │   │   └── ChatController.java      ← POST /api/chat
    │   ├── service/
    │   │   └── ChatService.java         ← calls Claude API
    │   ├── model/
    │   │   ├── Product.java
    │   │   └── ChatRequest.java
    │   ├── repository/
    │   │   └── ProductRepository.java
    │   └── config/
    │       └── DataLoader.java          ← seeds your products on startup
    └── resources/
        └── application.properties       ← API key goes here
```

---

## Chatbot features

The AI assistant "Treva" knows:
- All your products (loaded dynamically from DB)
- Return policy (7 days)
- Shipping info (free above ₹999, worldwide)
- Payment methods
- Quick reply chips (Track order, Kids collection, etc.)

To customize what Treva knows → edit `ChatService.java` → `buildSystemPrompt()`

---

## Switch to MySQL (when ready for production)

In `application.properties`:
1. Comment out the H2 block
2. Uncomment the MySQL block
3. Update username/password
4. Create the database: `CREATE DATABASE trendtrovedb;`
5. Restart — Spring Boot creates the tables automatically

---

## Next steps after this

1. Add a shopping cart API (`/api/cart`)
2. Add user login with Spring Security + JWT
3. Deploy to Railway.app (free tier, supports Spring Boot)
