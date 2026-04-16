# Pass Task 2.1 - Travel Companion App

**Student Name:** Romana  
**Student ID:** [Insert Student ID Here]  

---

## 1. LLM Declaration Statement

I declare that I have used a Large Language Model (AI assistant) to assist with parts of this task as a learning aid. 

**Specific areas influenced by the AI:**
- I used the AI to help scaffold the initial empty Android project structure and Gradle configurations.
- I used the AI to help brainstorm the 5 specific use-case ideas for the Gemini Nano research report.
- I asked the AI for suggestions on how to structure the XML UI layout with Material Design components.

**Work completed by me:**
- The actual conversion logic (`ConversionEngine.kt`) and the specific math formulas required for the task.
- The validation logic (`ValidationHelper.kt`) to ensure the app handles empty inputs, negative values, and identity conversions properly.
- The final write-up and formatting of the Gemini Nano report below.
- Manual testing, bug fixing, and recording the demonstration video.

---

## 2. Gemini Nano Research Report

**Gemini Nano: On-Device AI in Android**

**Introduction**  
Gemini Nano is the smallest version of Google's new Gemini AI models. Unlike the regular models that run on huge cloud servers, Nano is specifically built to run directly on mobile phones without needing an active internet connection. It was announced in late 2023 along with Gemini 1.0 and first appeared on the Google Pixel 8 Pro. Now, it has been integrated into the Android AICore system. Because smartphones have limited battery life and memory compared to giant servers, Gemini Nano uses special techniques like quantization and weight sharing to compress the model. This makes it small enough to run really fast on a phone without draining the battery or taking up too much storage space.

**How it Works in Android**  
Starting with Android 14, developers can access Gemini Nano through a new system service called AICore. This is a massive advantage because it means we don't need to bundle a giant AI model inside our app's APK file, which would make the app download way too big. Instead, the Android operating system manages the model for us. It also takes advantage of the phone's hardware, specifically the Neural Processing Unit (NPU), to run the AI efficiently without overheating the CPU. Developers can use features through the Gemini Nano API or by using ML Kit tools. A great example of this in action is the Pixel 8 Pro's Recorder app, which can automatically summarize long audio recordings completely offline.

**Five Ideas for On-Device AI to Improve Privacy and Offline Features**

**1. Offline Travel Translations and Culture Tips**  
In a travel app (like the Travel Companion we built for this task), users could ask natural language questions like "What is the tipping etiquette in Japan?" or "Translate this menu." Doing this offline is perfect for privacy, and it saves travellers from expensive data roaming charges. The user doesn't have to send their location or queries to a cloud server just to get tourist information.

**2. Private Voice Summaries for Sensitive Professions**  
Instead of sending private voice recordings to the cloud to be transcribed or summarized, Gemini Nano can process them right on the phone. This would be incredibly useful for doctors, lawyers, or journalists who record sensitive information. They often can't risk uploading that data to third-party servers due to strict privacy laws, so doing it on-device solves this huge problem.

**3. Secure Smart Replies in Encrypted Chat Apps**  
Messaging apps like WhatsApp or Signal rely on end-to-end encryption. If they sent your messages to a cloud AI to generate automatic "smart replies," it would completely break that privacy model. Gemini Nano can read the conversation context locally and suggest text replies without any conversational data ever leaving your device.

**4. Offline Screen Readers for Accessibility**  
Gemini Nano could help visually impaired users by describing real-world objects or reading text out loud even if they don't have mobile data. For example, if someone is travelling on an underground subway without internet, they can still point their camera at a sign to know what it says. Their camera feed stays totally private on their phone rather than streaming to the cloud.

**5. Personal Finance Fraud and Spending Detection**  
If you use a budgeting app, it contains all your private bank transactions. Gemini Nano could analyze your spending habits to find weird or duplicate charges locally on the device itself. Because this is highly sensitive financial data, running the AI strictly on the phone means you don't have to trust a third-party server with your complete financial history.

**Conclusion**  
Running AI on the actual device instead of the cloud with Gemini Nano is a really important shift for Android development. It means we can build applications that are incredibly smart but still respect the user's privacy and work perfectly when they don't have internet access. As Android phones get better hardware like stronger NPUs, using on-device AI will definitely become the standard way to build mobile apps, especially for categories dealing with sensitive user information.

---

## 3. YouTube Demonstration Video Link

**Link:** [Insert your YouTube URL here]  
*(Remember to explain your code, UI logic, and do a quick demo showing Currency, Fuel, and Temperature conversions in your 4-5 minute video.)*

---

## 4. GitHub Repository Link

**Link:** [Insert your public GitHub URL here]

---

## 5. LLM Conversation Link

**Link:** [Insert the link to this AI chat conversation here]
