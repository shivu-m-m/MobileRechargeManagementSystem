<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Mobile Recharge</title>
  <style>
    *{box-sizing:border-box}body{margin:0;background:#f3f6fb;color:#1f2937;font:16px Arial,sans-serif}
    main{max-width:560px;margin:8vh auto;padding:32px;background:white;border-radius:14px;box-shadow:0 8px 30px #17255418}
    h1{margin-top:0;color:#1746a2}label{display:block;margin:18px 0 7px;font-weight:bold}input,select{width:100%;padding:12px;border:1px solid #cbd5e1;border-radius:7px;font-size:16px}
    button{margin-top:24px;width:100%;padding:13px;border:0;border-radius:7px;background:#1746a2;color:#fff;font-size:16px;cursor:pointer}
  </style>
</head>
<body><main>
  <h1>Mobile Recharge</h1>
  <p>Enter your details to view available prepaid plans.</p>
  <form action="getPlans" method="post">
    <label for="name">Full name</label><input id="name" name="name" maxlength="60" required>
    <label for="phone">Mobile number</label><input id="phone" name="phone" type="tel" inputmode="numeric" pattern="[6-9][0-9]{9}" maxlength="10" placeholder="10-digit number" required>
    <label for="operator">Mobile operator</label>
    <select id="operator" name="operator" required>
      <option value="">Choose an operator</option><option>Jio</option><option>Airtel</option><option>VI</option><option>BSNL</option>
    </select>
    <button type="submit">View recharge plans</button>
  </form>
</main></body></html>
