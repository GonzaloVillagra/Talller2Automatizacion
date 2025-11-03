#language: es

Característica: Registro de Usuario
  Como visitante del sitio,
  quiero poder crear una nueva cuenta,
  para poder acceder a los servicios.

# Criterio 1: Registro exitoso
  Escenario: Un visitante puede registrarse exitosamente
    Dado un visitante está en la página de "/registro"
    Cuando ingresa "Nuevo Usuario" como nombre, "prueba@prueba1.cl" como email y "pass1234" como contraseña
    Y presiona el botón "Registrar"
    Entonces ve el mensaje "Registro exitoso"
    Y es redirigido a la página "/login"

# Criterio 2: Mail duplicado
  Escenario: Usuario no puede registrarse por mail duplicado
    Dado un visitante está en la página de "/registro"
    Y el email "prueba@prueba1.cl" ya existe en el sistema
    Cuando ingresa "Otro Usuario" como nombre, "prueba@prueba1.cl" como email y "pass1234" como contraseña
    Y presiona el botón "Registrar"
    Entonces ve el mensaje de error "El mail que utilizo ya se encuentra registrado"
    Y permanece en la página de "/registro"

# Criterio 3: Contraseña débil (Parametrizado)
  Esquema del escenario: Usuario no puede registrarse por contraseña débil
    Dado un visitante está en la página de "/registro"
    Cuando ingresa "Usuario Valido" como nombre y "emailvalido@correo.cl" como email
    Y ingresa una contraseña débil "<password_debil>"
    Y presiona el botón "Registrar"
    Entonces ve el mensaje de error "La contraseña debe tener al menos 8 caracteres"
    Y permanece en la página de "/registro"

  # --- CORRECCIÓN AQUÍ: Se quitaron las comillas ---
    Ejemplos:
      | password_debil |
      | 1234           |
      | qwer           |

# Criterio 4: Campos vacíos (Parametrizado)
  Esquema del escenario: Usuario no puede registrarse por campos vacíos
    Dado un visitante está en la página de "/registro"
    Cuando ingresa "<nombre>" como nombre, "<email>" como email y "<password>" como contraseña
    Y presiona el botón "Registrar"
    Entonces ve el mensaje de error "Todos los campos son requeridos"
    Y permanece en la página de "/registro"

  # --- CORRECIÓN AQUÍ: Se quitaron las comillas (un campo vacío se deja vacío) ---
    Ejemplos:
      | nombre        | email             | password |
      |               | prueba@prueba.cl  | pass1234 |
      | Usuario       |                   | pass1234 |
      | Usuario       | prueba@prueba.cl  |          |