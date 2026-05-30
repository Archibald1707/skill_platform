const CORE_API = 'http://localhost:8080/api';
const ANALYTICS_API = 'http://localhost:5002';

async function loadSkills() {
  const q = document.getElementById('search').value;
  const res = await fetch(`${CORE_API}/standard?q=${encodeURIComponent(q)}`);
  const data = await res.json();
  const tbody = document.querySelector('#skills-table tbody');
  tbody.innerHTML = '';
  data.slice(0, 20).forEach(skill => {
    const tr = document.createElement('tr');
    tr.innerHTML = `<td>${skill.code}</td><td>${skill.name}</td><td>${skill.category || ''}</td><td>${skill.scope || ''}</td>`;
    tbody.appendChild(tr);
  });
}

async function createProfile() {
  const payload = JSON.parse(document.getElementById('profile-json').value);
  const res = await fetch(`${CORE_API}/sumStandard`, {
    method: 'POST',
    headers: {'Content-Type': 'application/json'},
    body: JSON.stringify(payload)
  });
  document.getElementById('profile-result').textContent = JSON.stringify(await res.json(), null, 2);
}

async function matchVacancy() {
  const text = document.getElementById('vacancy').value;
  const res = await fetch(`${ANALYTICS_API}/match`, {
    method: 'POST',
    headers: {'Content-Type': 'application/json'},
    body: JSON.stringify({text, limit: 10})
  });
  const data = await res.json();
  const tbody = document.querySelector('#match-table tbody');
  tbody.innerHTML = '';
  data.results.forEach(row => {
    const tr = document.createElement('tr');
    tr.innerHTML = `<td>${row.code}</td><td>${row.name}</td><td>${row.jaccard}</td><td>${row.cosine}</td>`;
    tbody.appendChild(tr);
  });
}
