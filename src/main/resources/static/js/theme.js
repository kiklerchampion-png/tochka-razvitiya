(() => {
  const themes = ['light', 'night'];
  const labels = { light: 'Светлая', night: 'Тёмная' };
  const root = document.documentElement;
  const apply = (theme) => {
    const safe = themes.includes(theme) ? theme : 'night';
    root.dataset.theme = safe;
    document.querySelectorAll('[data-theme-picker]').forEach((picker) => {
      picker.value = safe;
      picker.setAttribute('aria-label', `Тема оформления: ${labels[safe]}`);
    });
    try { localStorage.setItem('tochka-theme-v2', safe); } catch (_) {}
  };
  let saved = 'night';
  try { saved = localStorage.getItem('tochka-theme-v2') || 'night'; } catch (_) {}
  apply(saved);
  document.addEventListener('change', (event) => {
    if (event.target.matches('[data-theme-picker]')) apply(event.target.value);
  });

  const background = document.getElementById('subject-background');
  const picker = document.getElementById('background-picker');
  if (background && picker) {
    let savedBackground = 'geometry';
    try { savedBackground = localStorage.getItem('tochka-background') || 'geometry'; } catch (_) {}
    const choices = ['geometry', 'math', 'russian', 'geography'];
    const applyBackground = (value) => {
      const safe = choices.includes(value) ? value : 'geometry';
      background.dataset.background = safe;
      picker.value = safe;
      try { localStorage.setItem('tochka-background', safe); } catch (_) {}
    };
    applyBackground(savedBackground);
    picker.addEventListener('change', () => applyBackground(picker.value));
  }
})();
