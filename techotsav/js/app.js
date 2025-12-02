// Basic interactivity for TravelX
document.addEventListener('DOMContentLoaded', function(){
  // Booking modal: fill package name
  var bookingModal = document.getElementById('bookingModal');
  if(bookingModal){
    bookingModal.addEventListener('show.bs.modal', function (event) {
      var button = event.relatedTarget;
      var pkg = button.getAttribute('data-package') || 'Selected Package';
      var input = bookingModal.querySelector('#pkgName');
      if(input) input.value = pkg;
      var title = bookingModal.querySelector('.modal-title');
      if(title) title.textContent = 'Book: ' + pkg;
    });
  }

  // Chat button
  var chatBtn = document.getElementById('chatBtn');
  if(chatBtn){
    chatBtn.addEventListener('click', function(e){
      e.preventDefault();
      alert('Welcome! For demo purposes, this opens a chat widget.');
    });
  }

  // Subscribe form: simple client-side feedback
  var subscribeForm = document.getElementById('subscribeForm');
  if(subscribeForm){
    subscribeForm.addEventListener('submit', function(e){
      // allow server-side JSP to run; show a friendly message locally
      var email = subscribeForm.querySelector('input[name="email"]').value;
      if(!email){
        e.preventDefault();
        alert('Please enter an email.');
      }
    });
  }

  // Language/Currency selects: store in localStorage
  var lang = document.getElementById('langSelect');
  var cur = document.getElementById('currencySelect');
  if(lang){ lang.value = localStorage.getItem('tx_lang') || 'en';
    lang.addEventListener('change', function(){ localStorage.setItem('tx_lang', lang.value); alert('Language set to '+lang.value); }); }
  if(cur){ cur.value = localStorage.getItem('tx_cur') || 'USD';
    cur.addEventListener('change', function(){ localStorage.setItem('tx_cur', cur.value); alert('Currency set to '+cur.value); }); }

  // Demo: date range simple set on click
  var dateRange = document.getElementById('dateRange');
  if(dateRange){
    dateRange.addEventListener('click', function(){
      var from = prompt('Enter start date (YYYY-MM-DD)');
      var to = prompt('Enter end date (YYYY-MM-DD)');
      if(from && to) dateRange.value = from + ' to ' + to;
    });
  }

  // Voice search using Web Speech API
  var voiceBtn = document.getElementById('voiceBtn');
  var destInput = document.getElementById('destinationInput');
  if(voiceBtn && destInput){
    var recognition = null;
    var SpeechRecognition = window.SpeechRecognition || window.webkitSpeechRecognition;
    if(SpeechRecognition){
      recognition = new SpeechRecognition();
      recognition.lang = 'en-US';
      recognition.interimResults = false;
      recognition.maxAlternatives = 1;

      recognition.addEventListener('result', function(e){
        var text = e.results[0][0].transcript;
        destInput.value = text;
      });
      recognition.addEventListener('end', function(){
        voiceBtn.classList.remove('btn-recording');
      });
    }

    voiceBtn.addEventListener('click', function(){
      if(!recognition){ alert('Voice recognition is not supported in this browser. Try Chrome or Edge.'); return; }
      try{
        recognition.start();
        voiceBtn.classList.add('btn-recording');
      }catch(err){ console.warn(err); }
    });
  }
});