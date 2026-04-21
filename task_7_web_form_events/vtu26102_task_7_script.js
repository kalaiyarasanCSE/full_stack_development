// Task 7: Interactive Web Form with Events & Functions | Aim: Handle DOM events and dynamic UI

const courseDetails = {
  CSE: 'Computer Science & Engineering - 4 years, focuses on programming, algorithms, and systems.',
  ECE: 'Electronics & Communication - 4 years, focuses on circuits, signals, and communication.',
  MECH: 'Mechanical Engineering - 4 years, focuses on thermodynamics, machines, and design.'
};

// Live username validation on input event
function liveValidate(input) {
  const hint = document.getElementById('usernameHint');
  if (input.value.length < 3) {
    hint.textContent = 'Username must be at least 3 characters.';
    hint.className = 'hint invalid';
  } else if (/\s/.test(input.value)) {
    hint.textContent = 'No spaces allowed.';
    hint.className = 'hint invalid';
  } else {
    hint.textContent = 'Username looks good!';
    hint.className = 'hint valid';
  }
}

// Update age display on range change event
function updateAge(val) {
  document.getElementById('ageDisplay').textContent = val;
}

// Show course info on select change event
function showCourseInfo() {
  const val = document.getElementById('course').value;
  const box = document.getElementById('courseInfo');
  box.textContent = val ? courseDetails[val] : '';
}

// Submit handler
function submitForm() {
  const username = document.getElementById('username').value;
  const age = document.getElementById('ageSlider').value;
  const course = document.getElementById('course').value;
  if (!username || username.length < 3 || !course) {
    document.getElementById('output').textContent = 'Please fill all fields correctly.';
    return;
  }
  document.getElementById('output').innerHTML =
    `<strong>Submitted:</strong> ${username} | Age: ${age} | Course: ${course}`;
}

// Reset handler
function resetForm() {
  document.getElementById('ageDisplay').textContent = '25';
  document.getElementById('courseInfo').textContent = '';
  document.getElementById('usernameHint').textContent = '';
  document.getElementById('output').textContent = '';
}
