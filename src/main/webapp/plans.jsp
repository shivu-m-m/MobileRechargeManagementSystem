<!DOCTYPE html>
<html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Choose a Plan</title>
<style>
*{box-sizing:border-box}body{margin:0;background:#f3f6fb;color:#1f2937;font:16px Arial,sans-serif}main{max-width:760px;margin:6vh auto;padding:28px;background:white;border-radius:14px;box-shadow:0 8px 30px #17255418}h1{color:#1746a2}.plan{border:1px solid #dbe3ef;border-radius:10px;padding:18px;margin:14px 0}.price{font-size:24px;font-weight:bold;color:#1746a2}.muted{color:#64748b}button{padding:11px 20px;border:0;border-radius:7px;background:#1746a2;color:white;font-size:16px;cursor:pointer}a{color:#1746a2}
</style></head><body><main>
<h1>Available ${operator} plans</h1><p>Hello ${name} &bull; Mobile: ${phone}</p>
<form action="recharge" method="post">
  <input type="hidden" name="name" value="${name}"><input type="hidden" name="phone" value="${phone}"><input type="hidden" name="operator" value="${operator}">
  <p class="muted">Select one plan to create a recharge confirmation.</p>
  <div>
    <% for (com.mrm.pojo.Plans plan : (java.util.List<com.mrm.pojo.Plans>) request.getAttribute("plans")) { %>
      <label class="plan" style="display:block;cursor:pointer">
        <input type="radio" name="planId" value="<%= plan.getPlanId() %>" required>
        <span class="price">&#8377;<%= String.format(java.util.Locale.US, "%.2f", plan.getPrice()) %></span> &mdash; <%= plan.getValidity() %> days<br>
        <span class="muted"><%= plan.getDescription() %></span>
      </label>
    <% } %>
  </div>
  <button type="submit">Recharge now</button>
</form><p><a href="index.jsp">Start over</a></p>
</main></body></html>
