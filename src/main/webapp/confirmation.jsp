<!DOCTYPE html>
<html lang="en">

<head>
	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<title>Recharge Confirmation</title>
	<style>
		* {
			box-sizing: border-box
		}

		body {
			margin: 0;
			background: #f3f6fb;
			color: #1f2937;
			font: 16px Arial, sans-serif
		}

		main {
			max-width: 600px;
			margin: 8vh auto;
			padding: 32px;
			background: white;
			border-radius: 14px;
			box-shadow: 0 8px 30px #17255418
		}

		.success {
			color: #12805c
		}

		h1 {
			margin-top: 0
		}

		.row {
			padding: 12px 0;
			border-bottom: 1px solid #e2e8f0
		}

		.label {
			color: #64748b;
			display: inline-block;
			width: 180px
		}

		a {
			display: inline-block;
			margin-top: 24px;
			padding: 12px 18px;
			background: #1746a2;
			color: white;
			text-decoration: none;
			border-radius: 7px
		}
	</style>
</head>

<body>
	<main>
		<h1 class="success">Recharge request confirmed</h1>
		<p>Your demo transaction details are below.</p>
		<div class="row"><span class="label">Transaction ID</span>${transaction.transactionId}</div>
		<div class="row"><span class="label">Customer</span>${transaction.customer.name}</div>
		<div class="row"><span class="label">Mobile number</span>${transaction.customer.mobileNumber}</div>
		<div class="row"><span class="label">Operator</span>${transaction.customer.operator}</div>
		<div class="row"><span class="label">Plan</span>${transaction.plan.description}</div>
		<div class="row"><span class="label">Validity</span>${transaction.plan.validity} days</div>
		<div class="row"><span class="label">Recharge amount</span>&#8377;${transaction.amount}</div>
		<div class="row"><span class="label">Transaction time</span>${transaction.formattedTime}</div>
		<a href="index.jsp">Make another recharge</a>
	</main>
</body>

</html>