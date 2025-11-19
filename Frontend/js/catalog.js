const apiBase = "http://localhost:8080";

document.addEventListener('DOMContentLoaded', () => {
  const lista = document.getElementById('lista');
  const btnBuscar = document.getElementById('btnBuscar');
  const q = document.getElementById('q');

  async function cargar(qs = '') {
    try {
      const url = apiBase + '/api/books' + (qs ? '?q=' + encodeURIComponent(qs) : '');
      const res = await fetch(url);
      const data = await res.json();
      lista.innerHTML = '';
      if (!data || data.length === 0) {
        lista.innerHTML = '<div class="col-12"><div class="alert alert-info">No se encontraron libros.</div></div>';
        return;
      }
      data.forEach(libro => {
        const col = document.createElement('div');
        col.className = 'col-md-4 mb-3';
        col.innerHTML = `
          <div class="card h-100">
            <div class="card-body">
              <h5 class="card-title">${libro.titulo}</h5>
              <p class="card-text">${libro.autor || ''}</p>
              <a href="book-detail.html?id=${libro.id}" class="btn btn-primary">Ver detalle</a>
            </div>
          </div>
        `;
        lista.appendChild(col);
      });
    } catch (err) {
      console.error(err);
      lista.innerHTML = '<div class="col-12"><div class="alert alert-danger">Error al cargar libros</div></div>';
    }
  }

  btnBuscar?.addEventListener('click', () => cargar(q.value));
  cargar();
});
