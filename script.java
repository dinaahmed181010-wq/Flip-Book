const pages = document.querySelectorAll('.page');

pages.forEach((page, index) => {
  page.addEventListener('click', () => {
    page.classList.toggle('flipped');
  });
});