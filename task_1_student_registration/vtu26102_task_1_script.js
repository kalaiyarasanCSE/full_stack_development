// Task 1: Student Registration & Data Storage | Aim: Handle form submission and send data to backend

document.getElementById('regForm').addEventListener('submit', async function(e) {
  e.preventDefault();
  const student = {
    name: document.getElementById('name').value,
    email: document.getElementById('email').value,
    usn: document.getElementById('usn').value,
    branch: document.getElementById('branch').value,
    semester: document.getElementById('semester').value
  };

  try {
    const res = await fetch('/api/students', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(student)
    });
    if (res.ok) {
      document.getElementById('message').textContent = 'Student registered successfully!';
      document.getElementById('regForm').reset();
    } else {
      document.getElementById('message').textContent = 'Registration failed. Try again.';
      document.getElementById('message').style.color = 'red';
    }
  } catch (err) {
    document.getElementById('message').textContent = 'Server error: ' + err.message;
    document.getElementById('message').style.color = 'red';
  }
});
