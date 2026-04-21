// Task 2: Data Retrieval & Sorting Dashboard | Aim: Fetch and display sorted student data

async function loadData() {
  const field = document.getElementById('sortField').value;
  const order = document.getElementById('sortOrder').value;
  try {
    const res = await fetch(`/api/students?sort=${field}&order=${order}`);
    const data = await res.json();
    const tbody = document.getElementById('tableBody');
    tbody.innerHTML = '';
    data.forEach(s => {
      tbody.innerHTML += `<tr>
        <td>${s.usn}</td><td>${s.name}</td><td>${s.branch}</td>
        <td>${s.semester}</td><td>${s.email}</td>
      </tr>`;
    });
  } catch (err) {
    alert('Error loading data: ' + err.message);
  }
}

// Load on page start
window.onload = loadData;
