// Task 6: Automated Logging using Triggers & Views | Aim: Load audit log and summary view

async function loadData() {
  const [summaryRes, logRes] = await Promise.all([
    fetch('/api/student-summary'),
    fetch('/api/audit-log')
  ]);
  const summary = await summaryRes.json();
  const logs = await logRes.json();

  const sb = document.getElementById('summaryBody');
  summary.forEach(r => {
    sb.innerHTML += `<tr><td>${r.branch}</td><td>${r.semester}</td><td>${r.total_students}</td></tr>`;
  });

  const lb = document.getElementById('logBody');
  logs.forEach(l => {
    lb.innerHTML += `<tr><td>${l.id}</td><td>${l.table_name}</td><td>${l.action}</td>
      <td>${l.record_id}</td><td>${l.changed_by}</td><td>${l.changed_at}</td></tr>`;
  });
}
window.onload = loadData;
