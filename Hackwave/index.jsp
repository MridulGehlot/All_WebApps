<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Civic Portal - Digital Government Services</title>
    <link rel="stylesheet" href="css/index.css">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">

</head>
<body>
    <!-- Header -->
    <header class="header">
        <div class="container">
            <div class="logo">
                <i class="fas fa-city"></i>
                <h1>WELCOME TO PORTAL</h1>
            </div>
            <nav class="nav">
                <a href="#home" class="nav-link active">Home</a>
                <a href="#userSelection" class="nav-link">Services</a>
                <a href="#userSelection" class="nav-link">About</a>
                <a href="#userSelection" class="nav-link">Contact</a>
            </nav>
        </div>
    </header>

    <!-- User Type Selection -->
    <section class="user-selection" id="userSelection">
        <div class="container">
            <div class="selection-header">
                <h2>Choose Your Portal</h2>
                <p>Select your role to access personalized services and features</p>
            </div>
            <div class="user-cards">
                <div class="user-card" id="citizenCard">
                    <div class="card-icon">
                        <i class="fas fa-user"></i>
                    </div>
                    <h3>As Citizen</h3>
                    <p>Access personal services, documents, and civic information</p>
                    <div class="card-features">
                        <span><i class="fas fa-check"></i> Report Issues</span>
                        <span><i class="fas fa-check"></i> Track Requests</span>
                        <span><i class="fas fa-check"></i> Pay Bills</span>
                        <span><i class="fas fa-check"></i> Voice Assistant</span>
                    </div>
                    <button class="btn-primary" onclick="redirectToPortal('citizen')">Enter Citizen Portal</button>
                </div>
                <div class="user-card" id="municipalityCard">
                    <div class="card-icon">
                        <i class="fas fa-building"></i>
                    </div>
                    <h3>As Municipality</h3>
                    <p>Manage civic services, data, and administrative functions</p>
                    <div class="card-features">
                        <span><i class="fas fa-check"></i> Operations Dashboard</span>
                        <span><i class="fas fa-check"></i> Ticket Management</span>
                        <span><i class="fas fa-check"></i> Field Teams</span>
                        <span><i class="fas fa-check"></i> Analytics</span>
                    </div>
                    <button class="btn-primary" onclick="redirectToPortal('municipality')">Enter Municipality Portal</button>

                </div>
            </div>
        </div>
    </section>

    <!-- Hero Section -->
    <section class="hero-section">
        <div class="container">
            <div class="hero-content">
                <div class="hero-text">
                    <h1>Digital Government Services</h1>
                    <p>Empowering citizens and municipalities through innovative digital solutions. Access services, track requests, and engage with your local government seamlessly.</p>
                    <div class="hero-stats">
                        <div class="stat">
                            <span class="stat-number" data-target="50000">0</span>
                            <span class="stat-label">Citizens Served</span>
                        </div>
                        <div class="stat">
                            <span class="stat-number" data-target="25000">0</span>
                            <span class="stat-label">Requests Processed</span>
                        </div>
                        <div class="stat">
                            <span class="stat-number" data-target="98">0</span>
                            <span class="stat-label">% Satisfaction Rate</span>
                        </div>
                    </div>
                </div>
                <div class="hero-visual">
                    <div class="floating-cards">
                        <div class="floating-card card-1">
                            <i class="fas fa-mobile-alt"></i>
                            <span>Mobile First</span>
                        </div>
                        <div class="floating-card card-2">
                            <i class="fas fa-shield-alt"></i>
                            <span>Secure</span>
                        </div>
                        <div class="floating-card card-3">
                            <i class="fas fa-clock"></i>
                            <span>24/7 Access</span>
                        </div>
                        <div class="floating-card card-4">
                            <i class="fas fa-users"></i>
                            <span>Community</span>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <!-- Features Section -->
    <section class="features-section">
        <div class="container">
            <div class="section-header">
                <h2>Platform Features</h2>
                <p>Comprehensive digital solutions for modern governance</p>
            </div>
            <div class="features-grid">
                <div class="feature-card">
                    <div class="feature-icon">
                        <i class="fas fa-microphone"></i>
                    </div>
                    <h3>Voice Assistant</h3>
                    <p>AI-powered voice commands for hands-free interaction and accessibility</p>
                    <ul class="feature-list">
                        <li>Natural language processing</li>
                        <li>Multi-language support</li>
                        <li>Accessibility features</li>
                    </ul>
                </div>

                <div class="feature-card">
                    <div class="feature-icon">
                        <i class="fas fa-chart-line"></i>
                    </div>
                    <h3>Real-time Analytics</h3>
                    <p>Comprehensive dashboards and reporting for data-driven decisions</p>
                    <ul class="feature-list">
                        <li>Live performance metrics</li>
                        <li>Predictive analytics</li>
                        <li>Custom reporting</li>
                    </ul>
                </div>

                <div class="feature-card">
                    <div class="feature-icon">
                        <i class="fas fa-mobile-alt"></i>
                    </div>
                    <h3>Mobile Optimized</h3>
                    <p>Responsive design ensuring seamless experience across all devices</p>
                    <ul class="feature-list">
                        <li>Progressive web app</li>
                        <li>Offline capabilities</li>
                        <li>Touch-friendly interface</li>
                    </ul>
                </div>
                <div class="feature-card">
                    <div class="feature-icon">
                        <i class="fas fa-lock"></i>
                    </div>
                    <h3>Enterprise Security</h3>
                    <p>Bank-level security with encryption and compliance standards</p>
                    <ul class="feature-list">
                        <li>End-to-end encryption</li>
                        <li>Multi-factor authentication</li>
                        <li>GDPR compliant</li>
                    </ul>
                </div>

                <div class="feature-card">
                    <div class="feature-icon">
                        <i class="fas fa-plug"></i>
                    </div>
                    <h3>API Integration</h3>
                    <p>Seamless integration with existing systems and third-party services</p>
                    <ul class="feature-list">
                        <li>RESTful APIs</li>
                        <li>Webhook support</li>
                        <li>Legacy system compatibility</li>
                    </ul>
                </div>
                <div class="feature-card">
                    <div class="feature-icon">
                        <i class="fas fa-users-cog"></i>
                    </div>
                    <h3>Workflow Management</h3>
                    <p>Automated workflows and task management for efficient operations</p>
                    <ul class="feature-list">
                        <li>Custom workflows</li>
                        <li>Automated routing</li>
                        <li>SLA monitoring</li>
                    </ul>
                </div>
            </div>
        </div>

    <!-- Voice Assistant -->
    <div class="voice-assistant-widget" id="voiceAssistant" style='width:18%'>
        <div class="voice-header" onclick="toggleVoiceAssistant()">
            <i class="fas fa-microphone"></i>
            <span>Voice Assistant</span>
            <i class="fas fa-chevron-up" id="voiceToggle"></i>
        </div>
        <div class="voice-body" id="voiceBody">
            <div class="voice-status">
                <div class="status-indicator" id="statusIndicator">
                    <i class="fas fa-microphone-slash"></i>
                    <span id="voiceStatus">Click to activate voice assistant</span>
                </div>
            </div>
            <div class="voice-transcript" id="voiceTranscript">
                <div class="transcript-header">
                    <i class="fas fa-comment-dots"></i>
                    <span>Live Transcript</span>
                </div>
                <div class="transcript-content" id="transcriptContent">
                    <p class="placeholder-text">Voice transcript will appear here...</p>
                </div>
            </div>

            <div class="voice-commands">
                <div class="commands-header">
                    <i class="fas fa-list"></i>
                    <span>Try saying:</span>
                </div>
                <div class="command-list">
                    <span class="command-item">"Show citizen portal"</span>
                    <span class="command-item">"Show municipality portal"</span>
                    <span class="command-item">"Tell me about features"</span>
                    <span class="command-item">"Help me get started"</span>
                </div>
            </div>
        </div>
    </div>

    <!-- Chatbot -->
    <div class="chatbot" id="chatbot" style='width:18%'>
        <div class="chatbot-header" onclick="toggleChatbot()">
            <i class="fas fa-comments"></i>
            <span>Chat Support</span>
            <i class="fas fa-chevron-up" id="chatbotToggle"></i>
        </div>
        <div class="chatbot-body" id="chatbotBody">
            <div class="chat-messages" id="chatMessages">
                <div class="message bot-message">
                    <i class="fas fa-robot"></i>
                    <span>Hello! How can I help you today?</span>
                </div>
            </div>
            <div class="chat-input">
                <input type="text" id="chatInput" placeholder="Type your message...">
                <button onclick="sendMessage()"><i class="fas fa-paper-plane"></i></button>
            </div>
        </div>
    </div>

    <!-- Footer -->
    <footer class="footer">
        <div class="container">
            <div class="footer-content">
                <div class="footer-section">
                    <h4>Digital Government</h4>
                    <p>Empowering citizens through digital transformation</p>
                </div>
                <div class="footer-section">
                    <h4>Quick Links</h4>
                    <ul>
                        <li><a href="#services">Services</a></li>
                        <li><a href="#support">Support</a></li>
                        <li><a href="#privacy">Privacy</a></li>
                    </ul>
                </div>
                <div class="footer-section">
                    <h4>Contact</h4>
                    <p>support@civicportal.gov</p>
                    <p>1-800-GOV-HELP</p>
                </div>
            </div>
        </div>
    </footer>
    <script>

       
/* ========== SPEECH SYNTHESIS ========== */
function speak(text) {
  let text_speak = new SpeechSynthesisUtterance(text);
  text_speak.rate = 1;
  text_speak.pitch = 1;
  text_speak.volume = 1;
  text_speak.lang = "en-GB";
  window.speechSynthesis.speak(text_speak);
}

function wishMe() {
  let hours = new Date().getHours();
  if (hours >= 0 && hours < 12) {
    speak("Good Morning! Login as Municipality or Citizen");
  } else if (hours >= 12 && hours < 18) {
    speak("Good Afternoon! Login as Municipality or Citizen");
  } else {
    speak("Good Evening! Login as Municipality or Citizen");
  }
}
window.addEventListener("load", () => {
  wishMe();

  // ✅ Ensure chatbot is hidden on page load
  document.getElementById("chatbotBody").style.display = "none";
  document.getElementById("chatbotToggle").style.transform = "rotate(180deg)";

  // ✅ Ensure voice assistant is hidden too
  document.getElementById("voiceBody").style.display = "none";
  document.getElementById("voiceToggle").style.transform = "rotate(180deg)";
});

/* ========== SPEECH RECOGNITION ========== */
let SpeechRecognition = window.SpeechRecognition || window.webkitSpeechRecognition;
let recognition = new SpeechRecognition();

recognition.onresult = (event) => {
  let transcript = event.results[event.resultIndex][0].transcript;
  document.getElementById("transcriptContent").innerText = transcript;
  takeCommand(transcript.toLowerCase());
};

function takeCommand(msg) {
  if (msg.includes("citizen")) {
    speak("Redirecting to Citizen Portal");
    window.location.href = "#citizenCard";
  } else if (msg.includes("municipality")) {
    speak("Redirecting to Municipality Portal");
    window.location.href = "#municipalityCard";
  } else if (msg.includes("features")) {
    speak("This platform includes voice assistant, analytics, security and workflow management.");
  } else {
    speak("Sorry, I did not understand. Please try again.");
  }
}

/* ========== TOGGLE LOGIC FIX ========== */
let voiceAssistantOpen = false;
function toggleVoiceAssistant() {
  const body = document.getElementById("voiceBody");
  const icon = document.getElementById("voiceToggle");
  voiceAssistantOpen = !voiceAssistantOpen;
  body.style.display = voiceAssistantOpen ? "block" : "none";
  icon.style.transform = voiceAssistantOpen ? "rotate(0deg)" : "rotate(180deg)";
}

let chatbotOpen = false;
function toggleChatbot() {
  const body = document.getElementById("chatbotBody");
  const icon = document.getElementById("chatbotToggle");
  chatbotOpen = !chatbotOpen;
  body.style.display = chatbotOpen ? "block" : "none";
  icon.style.transform = chatbotOpen ? "rotate(0deg)" : "rotate(180deg)";
}


    function redirectToPortal(role) {
        if (role === 'citizen') {
            window.location.href = 'citizenLoginEnglish.html'; // Replace with actual citizen portal URL
        } else if (role === 'municipality') {
            window.location.href = 'authorityLogin.jsp'; // Replace with actual municipality portal URL
        }
    }

/* ========== CHATBOT SIMPLE REPLY ========== */
function sendMessage() {
  let input = document.getElementById("chatInput");
  let messages = document.getElementById("chatMessages");
  if (input.value.trim() === "") return;

  // user message
  let userMsg = document.createElement("div");
  userMsg.className = "message user-message";
  userMsg.innerText = input.value;
  messages.appendChild(userMsg);

  // bot reply
  let botMsg = document.createElement("div");
  botMsg.className = "message bot-message";
  botMsg.innerHTML = `<i class="fas fa-robot"></i> You said: ${input.value}`;
  messages.appendChild(botMsg);

  input.value = "";
  messages.scrollTop = messages.scrollHeight;
}

</script>
<script src="js/index.js"></script>
</body>
</html>