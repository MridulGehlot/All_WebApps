// Chat UI elements
// Ensure chatbot DOM exists (inject when not present)
if (!document.getElementById('chatbot-icon')) {
  const wrapper = document.createElement('div');
  wrapper.innerHTML = `
    <div id="chatbot-icon">💬</div>
    <div id="chatbot-window" class="hidden">
      <div id="chatbot-header">Travel Assistant <span id="chatbot-close">&times;</span></div>
      <div id="chatbot-messages"></div>
      <div id="chatbot-input">
        <input type="text" id="user-input" placeholder="Type your message...">
        <button id="send-btn">Send</button>
      </div>
    </div>
  `;
  document.body.appendChild(wrapper);
}

const chatbotIcon = document.getElementById('chatbot-icon');
const chatbotWindow = document.getElementById('chatbot-window');
const chatbotClose = document.getElementById('chatbot-close');
const messagesDiv = document.getElementById('chatbot-messages');
const userInput = document.getElementById('user-input');
const sendBtn = document.getElementById('send-btn');

// Accessibility & open/close wiring
function openChat() {
  if (!chatbotWindow) return;
  chatbotWindow.classList.remove('hidden');
  // focus input after small delay to ensure visible
  setTimeout(() => userInput && userInput.focus(), 120);
}
function closeChat() { if (!chatbotWindow) return; chatbotWindow.classList.add('hidden'); }
if (chatbotIcon) chatbotIcon.addEventListener('click', () => {
  // toggle
  if (!chatbotWindow) return;
  if (chatbotWindow.classList.contains('hidden')) openChat(); else closeChat();
});
if (chatbotClose) chatbotClose.addEventListener('click', closeChat);

// Add a microphone button dynamically for voice input
let micBtn = null;
function ensureMicButton() {
  if (micBtn || !sendBtn) return;
  micBtn = document.createElement('button');
  micBtn.type = 'button';
  micBtn.className = 'ml-2 px-3 py-2 bg-gray-200 rounded';
  micBtn.id = 'mic-btn';
  micBtn.title = 'Use voice input';
  micBtn.textContent = '🎤';
  sendBtn.insertAdjacentElement('afterend', micBtn);
}

// Simple intent/responses knowledge base (expandable)
const KB = [
  { intents: ['hello','hi','hey'], reply: 'Hello! 👋 How can I help you with your travel plans today?' },
  { intents: ['packages','package','tour','tours'], reply: 'We offer Bali, Goa, Kerala & Switzerland packages. Want to see family, honeymoon, or adventure packages?' },
  { intents: ['offers','discount','sale','deal'], reply: 'Right now we have a flat 20% off select Europe packages. Ask for EUROPE to view them.' },
  { intents: ['contact','support','help'], reply: 'You can reach support@2rist.example or call +91-99999-99999. Would you like us to connect you?' },
  { intents: ['bye','goodbye','thanks','thank you'], reply: 'Goodbye! Safe travels ✈️ Reach out anytime.' }
];

// Util: save/load chat history to localStorage
const STORAGE_KEY = '2rist_chat_history_v1';
function saveHistory(history) { try { localStorage.setItem(STORAGE_KEY, JSON.stringify(history)); } catch (e) { /* ignore */ } }
function loadHistory() { try { return JSON.parse(localStorage.getItem(STORAGE_KEY) || '[]'); } catch (e) { return []; } }

// Render message with metadata
function renderMessage(message) {
  const el = document.createElement('div');
  el.className = `chat-msg ${message.sender === 'user' ? 'user' : 'bot'}`;

  const text = document.createElement('div');
  text.className = 'chat-text';
  text.innerText = message.text;

  const meta = document.createElement('div');
  meta.className = 'chat-meta';
  const ts = new Date(message.timestamp || Date.now());
  meta.innerText = ts.toLocaleTimeString();

  el.appendChild(text);
  el.appendChild(meta);
  messagesDiv.appendChild(el);
  messagesDiv.scrollTop = messagesDiv.scrollHeight;
}

// Typing indicator
let typingTimeout;
function showTyping() {
  const t = document.createElement('div');
  t.className = 'chat-typing';
  t.id = 'chat-typing';
  t.innerHTML = '<span class="dot">.</span><span class="dot">.</span><span class="dot">.</span>';
  messagesDiv.appendChild(t);
  messagesDiv.scrollTop = messagesDiv.scrollHeight;
}
function hideTyping() { const t = document.getElementById('chat-typing'); if (t) t.remove(); clearTimeout(typingTimeout); }

// Basic intent matcher
function getReplyForInput(raw) {
  const s = (raw || '').toLowerCase();
  for (const item of KB) {
    for (const intent of item.intents) if (s.includes(intent)) return item.reply;
  }
  // fallback
  if (/book|booking|train|flight|hotel|hotel/i.test(raw)) return 'I can help with bookings — which city and dates do you have in mind?';
  return "Sorry, I didn't quite get that — try asking about 'packages', 'offers', or 'contact'.";
}

// Text-to-Speech for bot replies (if available)
function speak(text) {
  if (!('speechSynthesis' in window)) return;
  try {
    speechSynthesis.cancel();
    const ut = new SpeechSynthesisUtterance(text);
    ut.lang = 'en-US';
    ut.rate = 1;
    speechSynthesis.speak(ut);
  } catch (e) { console.warn('TTS error', e); }
}

// Handle sending user message
async function handleSend() {
  const text = userInput.value.trim();
  if (!text) return;

  const history = loadHistory();
  const userMsg = { sender: 'user', text, timestamp: Date.now() };
  history.push(userMsg);
  saveHistory(history);
  renderMessage(userMsg);
  userInput.value = '';

  // show typing
  showTyping();

  // simulate thinking and reply
  clearTimeout(typingTimeout);
  typingTimeout = setTimeout(() => {
    hideTyping();
    const replyText = getReplyForInput(text);
    const botMsg = { sender: 'bot', text: replyText, timestamp: Date.now() };
    const h = loadHistory(); h.push(botMsg); saveHistory(h);
    renderMessage(botMsg);
    speak(replyText);
    // optionally show quick replies for certain intents
    showQuickReplies(text);
  }, 700 + Math.min(text.length * 20, 1200));
}

sendBtn && (sendBtn.onclick = handleSend);
userInput && userInput.addEventListener('keypress', (e) => { if (e.key === 'Enter') handleSend(); });

// Quick replies
function showQuickReplies(lastUserText) {
  // remove existing quick replies
  const existing = document.getElementById('quick-replies'); if (existing) existing.remove();
  const container = document.createElement('div'); container.id = 'quick-replies'; container.className = 'quick-replies';
  const options = [];
  if (/package|tour/i.test(lastUserText)) options.push('Show family packages','Show honeymoon packages');
  else options.push('Popular packages','Offers','Contact support');

  options.forEach(opt => {
    const b = document.createElement('button');
    b.type = 'button'; b.className = 'quick-reply'; b.textContent = opt;
    b.onclick = () => { userInput.value = opt; handleSend(); };
    container.appendChild(b);
  });
  messagesDiv.appendChild(container);
  messagesDiv.scrollTop = messagesDiv.scrollHeight;
}

// Voice input (Web Speech API) - start/stop
let recognition;
function setupVoice() {
  if (!('webkitSpeechRecognition' in window) && !('SpeechRecognition' in window)) return false;
  const SR = window.SpeechRecognition || window.webkitSpeechRecognition;
  recognition = new SR();
  recognition.lang = 'en-IN';
  recognition.interimResults = false;
  recognition.maxAlternatives = 1;
  recognition.onresult = (ev) => {
    const text = (ev.results[0][0].transcript || '').trim();
    userInput.value = text;
    handleSend();
  };
  recognition.onerror = (e) => console.warn('Voice error', e);
  return true;
}

// Attach mic button if available
if (typeof window !== 'undefined') {
  ensureMicButton();
  const ok = setupVoice();
  if (micBtn) {
    micBtn.title = ok ? 'Voice input (click to speak)' : 'Voice not supported in this browser';
    micBtn.disabled = !ok;
    micBtn && micBtn.addEventListener('click', () => {
      if (!recognition) return;
      try {
        recognition.start();
      } catch (e) { console.warn('recognition.start error', e); }
    });
  }
}

// Load and render stored history on start
function hydrate() {
  const history = loadHistory();
  messagesDiv.innerHTML = '';
  history.forEach(renderMessage);
}
hydrate();

// Welcome message (only once unless history cleared)
function maybeShowWelcome() {
  const seenKey = '2rist_chat_seen_welcome_v1';
  if (localStorage.getItem(seenKey)) return;
  // mark seen
  localStorage.setItem(seenKey, '1');
  const welcome = { sender: 'bot', text: 'Hi there! I am 2Rist travel assistant. Ask me about packages, offers, or say "contact" to get support. Tap suggestions below to continue.', timestamp: Date.now() };
  const h = loadHistory(); h.push(welcome); saveHistory(h);
  renderMessage(welcome);
  showQuickReplies('welcome');
}

// Show welcome when the chat first appears (and also on first load)
document.addEventListener('DOMContentLoaded', () => {
  // hydrate already ran; show welcome if needed
  maybeShowWelcome();
});

// Expose a small API for future integrations
window._chatbot2rist = { send: (t) => { userInput.value = t; handleSend(); }, clearHistory: () => { localStorage.removeItem(STORAGE_KEY); messagesDiv.innerHTML = ''; } };
