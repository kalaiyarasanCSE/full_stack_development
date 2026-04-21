// Task 3: Login System with Validation | Aim: Client-side validation and login API call

function validate() {
  let valid = true;
  const email = document.getElementById('email');
  const pass = document.getElementById('password');
  const emailErr = document.getElementById('emailErr');
  const passErr = document.getElementById('passErr');

  emailErr.textContent = '';
  passErr.textContent = '';
  email.classList.remove('invalid');
  pass.classList.remove('invalid');

  const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
  if (!emailRegex.test(email.value)) {
    emailErr.textContent = 'Enter a valid email address.';
    email.classList.add('invalid');
    valid = false;
  }
  if (pass.value.length < 6) {
    passErr.textContent = 'Password must be at least 6 characters.';
    pass.classList.add('invalid');
    valid = false;
  }
  return valid;
}

document.getElementById('loginForm').addEventListener('submit', async function(e) {
  e.preventDefault();
  if (!validate()) return;

  const payload = {
    email: document.getElementById('email').value,
    password: document.getElementById('password').value
  };

  try {
    const res = await fetch('/api/login', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(payload)
    });
    const data = await res.json();
    const msg = document.getElementById('message');
    if (res.ok) {
      msg.style.color = 'green';
      msg.textContent = 'Login successful! Welcome, ' + data.name;
    } else {
      msg.style.color = 'red';
      msg.textContent = data.error || 'Invalid credentials.';
    }
  } catch (err) {
    document.getElementById('message').textContent = 'Server error.';
  }
});
