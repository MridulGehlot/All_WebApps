body {
  font-family: Arial, sans-serif;
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  background: linear-gradient(135deg, #ff9a9e, #fad0c4);
  margin: 0;
}

.wheel-container {
  text-align: center;
}

.wheel {
  width: 300px;
  height: 300px;
  border-radius: 50%;
  border: 10px solid #fff;
  position: relative;
  overflow: hidden;
  margin: 0 auto 20px auto;
  box-shadow: 0 5px 20px rgba(0,0,0,0.3);
  transition: transform 4s ease-out;
}

.segment {
  position: absolute;
  width: 50%;
  height: 50%;
  background: #f39c12;
  color: white;
  display: flex;
  justify-content: center;
  align-items: center;
  transform-origin: 100% 100%;
  font-weight: bold;
}

.segment:nth-child(1) { transform: rotate(0deg) skewY(-60deg); background:#e74c3c; }
.segment:nth-child(2) { transform: rotate(60deg) skewY(-60deg); background:#27ae60; }
.segment:nth-child(3) { transform: rotate(120deg) skewY(-60deg); background:#2980b9; }
.segment:nth-child(4) { transform: rotate(180deg) skewY(-60deg); background:#8e44ad; }
.segment:nth-child(5) { transform: rotate(240deg) skewY(-60deg); background:#f1c40f; }
.segment:nth-child(6) { transform: rotate(300deg) skewY(-60deg); background:#d35400; }

button {
  background: #e67e22;
  color: white;
  border: none;
  padding: 12px 25px;
  font-size: 16px;
  border-radius: 8px;
  cursor: pointer;
}

button:hover {
  background: #d35400;
}

#result {
  font-size: 18px;
  font-weight: bold;
  margin-top: 15px;
}
