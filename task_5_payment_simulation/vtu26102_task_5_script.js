// Task 5: Transaction-Based Payment Simulation | Aim: Submit payment and show result

document.getElementById('payForm').addEventListener('submit', async function(e) {
  e.preventDefault();
  const payload = {
    fromAccount: document.getElementById('fromAcc').value,
    toAccount: document.getElementById('toAcc').value,
    amount: document.getElementById('amount').value
  };
  const res = await fetch('/api/transfer', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(payload)
  });
  const data = await res.json();
  const result = document.getElementById('result');
  result.textContent = data.message;
  result.className = data.status === 'success' ? 'success' : 'failed';
});
