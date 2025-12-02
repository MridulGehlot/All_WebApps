const API_URL = "https://api.exchangerate-api.com/v4/latest/USD";

async function loadCurrencies() {
  const res = await fetch(API_URL);
  const data = await res.json();
  const currencies = Object.keys(data.rates);

  const fromCurrency = document.getElementById("fromCurrency");
  const toCurrency = document.getElementById("toCurrency");

  currencies.forEach(currency => {
    const option1 = document.createElement("option");
    option1.value = currency;
    option1.text = currency;

    const option2 = document.createElement("option");
    option2.value = currency;
    option2.text = currency;

    fromCurrency.appendChild(option1);
    toCurrency.appendChild(option2);
  });

  // Default selection
  fromCurrency.value = "USD";
  toCurrency.value = "INR";
}

async function convertCurrency() {
  const amount = document.getElementById("amount").value;
  const fromCurrency = document.getElementById("fromCurrency").value;
  const toCurrency = document.getElementById("toCurrency").value;

  if (amount === "" || isNaN(amount)) {
    document.getElementById("result").innerText = "Please enter a valid amount.";
    return;
  }

  const res = await fetch(`https://api.exchangerate-api.com/v4/latest/${fromCurrency}`);
  const data = await res.json();

  const rate = data.rates[toCurrency];
  const result = (amount * rate).toFixed(2);

  document.getElementById("result").innerText = 
    `${amount} ${fromCurrency} = ${result} ${toCurrency}`;
}

loadCurrencies();
