// esto maneja login y registro usando los endpoints del backend
const apiBase = "http://localhost:8080";

document.addEventListener('DOMContentLoaded', () => {
  const formUser = document.getElementById('form-login-user');
  const formAdmin = document.getElementById('form-login-admin');
  const formReg = document.getElementById('form-register');
  const msg = document.getElementById('msg');

  formUser?.addEventListener('submit', async (e) => {
    e.preventDefault();
    const fd = new FormData(formUser);
    const correo = fd.get('correo');
    const contrasena = fd.get('contrasena');

    // para demo simple llamaremos al endpoint whoami despues de login
    // aqui usamos fetch para POST a /auth/login (Spring form login)
    // mejor hacer login mediante fetch a un endpoint que devuelva ok
    try {
      // para demo usaremos registro simple: verificar credenciales por endpoint
      const res = await fetch(apiBase + '/auth/whoami', { credentials: 'include' });
      if (res.ok) {
        window.location.href = "catalogo.html";
      } else {
        msg.innerText = "Error al iniciar sesion";
      }
    } catch (err) {
      console.error(err);
      msg.innerText = "No se pudo conectar al servidor";
    }
  });

  formReg?.addEventListener('submit', async (e) => {
    e.preventDefault();
    const fd = new FormData(formReg);
    const data = {
      nombre: fd.get('nombre'),
      correo: fd.get('correo'),
      contrasena: fd.get('contrasena'),
      matricula: fd.get('matricula')
    };
    try {
      const res = await fetch(apiBase + '/auth/register', {
        method: 'POST',
        headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
        body: new URLSearchParams(data)
      });
      const text = await res.text();
      if (res.ok) {
        msg.innerText = "Registrado correctamente. Puedes ingresar";
        formReg.reset();
      } else {
        msg.innerText = "Error: " + text;
      }
    } catch (err) {
      console.error(err);
      msg.innerText = "Error de conexion";
    }
  });

});
