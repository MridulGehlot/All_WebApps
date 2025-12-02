const wheel = document.getElementById("wheel");
const spinBtn = document.getElementById("spinBtn");
const result = document.getElementById("result");

const segments = [
  "10% OFF",
  "5% OFF",
  "20% OFF",
  "No Luck",
  "15% OFF",
  "Try Again"
];

spinBtn.addEventListener("click", () => {
  const randomSpin = 360 * 5 + Math.floor(Math.random() * 360); // at least 5 rotations
  wheel.style.transform = `rotate(${randomSpin}deg)`;

  // Calculate result after spin
  const chosenIndex = Math.floor(((randomSpin % 360) / 60));
  setTimeout(() => {
    result.textContent = `🎉 You got: ${segments[segments.length - 1 - chosenIndex]}`;
  }, 4000); // match transition duration
});
