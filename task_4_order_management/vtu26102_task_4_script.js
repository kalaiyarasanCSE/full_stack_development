// Task 4: Order Management using Joins | Aim: Fetch and display joined order data

async function loadOrders() {
  const res = await fetch('/api/orders');
  const orders = await res.json();
  const tbody = document.getElementById('orderBody');
  tbody.innerHTML = '';
  orders.forEach(o => {
    tbody.innerHTML += `<tr>
      <td>${o.id}</td><td>${o.customer}</td><td>${o.product}</td>
      <td>${o.quantity}</td><td>₹${o.total}</td>
      <td class="status-${o.status}">${o.status}</td>
    </tr>`;
  });
}
window.onload = loadOrders;
