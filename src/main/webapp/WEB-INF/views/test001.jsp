<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-TW">
<head>
  <meta charset="UTF-8">
  <title>Test001</title>
  <style>
    body {
      font-family: Arial, sans-serif;
      background: #f0f2f5;
      display: flex;
      justify-content: center;
      padding: 40px;
    }
    .card {
      background: #fff;
      border-radius: 8px;
      box-shadow: 0 2px 8px rgba(0,0,0,.12);
      padding: 32px;
      width: 480px;
    }
    h2 {
      margin: 0 0 24px;
      color: #333;
    }
    .form-group {
      margin-bottom: 16px;
    }
    label {
      display: block;
      margin-bottom: 6px;
      font-size: 14px;
      color: #555;
    }
    input {
      width: 100%;
      padding: 8px 10px;
      border: 1px solid #ccc;
      border-radius: 4px;
      font-size: 14px;
      box-sizing: border-box;
    }
    button {
      width: 100%;
      padding: 10px;
      background: #1976d2;
      color: #fff;
      border: none;
      border-radius: 4px;
      font-size: 15px;
      cursor: pointer;
      margin-top: 8px;
    }
    button:hover { background: #1565c0; }
    #result {
      margin-top: 24px;
      padding: 16px;
      background: #f5f5f5;
      border-radius: 4px;
      display: none;
    }
    #result h3 { margin: 0 0 10px; font-size: 14px; color: #666; }
    pre {
      margin: 0;
      font-size: 13px;
      color: #333;
      white-space: pre-wrap;
      word-break: break-all;
    }
    .error { color: #d32f2f; }
  </style>
</head>
<body>

<div class="card">
  <h2>Test001 表單</h2>

  <div class="form-group">
    <label>姓名</label>
    <input type="text" id="name" placeholder="請輸入姓名">
  </div>

  <div class="form-group">
    <label>電子郵件</label>
    <input type="text" id="email" placeholder="請輸入電子郵件">
  </div>

  <div class="form-group">
    <label>訊息</label>
    <input type="text" id="message" placeholder="請輸入訊息">
  </div>

  <button type="button" onclick="submitForm()">送出</button>

  <div id="result">
    <h3>後端回傳結果：</h3>
    <pre id="result-body"></pre>
  </div>
</div>

<script>
  function submitForm() {
    const payload = {
      name:    document.getElementById('name').value,
      email:   document.getElementById('email').value,
      message: document.getElementById('message').value
    };

    fetch('/api/test001/submit', {
      method:  'POST',
      headers: { 'Content-Type': 'application/json' },
      body:    JSON.stringify(payload)
    })
    .then(res => res.json())
    .then(json => {
      const el = document.getElementById('result-body');
      el.className = '';
      el.textContent = JSON.stringify(json, null, 2);
      document.getElementById('result').style.display = 'block';
    })
    .catch(err => {
      const el = document.getElementById('result-body');
      el.className = 'error';
      el.textContent = '錯誤：' + err.message;
      document.getElementById('result').style.display = 'block';
    });
  }
</script>

</body>
</html>
