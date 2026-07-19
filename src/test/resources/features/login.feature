# language: es

Característica: Inicio de sesión en SauceDemo

  Como usuario registrado
  Quiero iniciar sesión
  Para acceder al catálogo de productos

  @loginExitoso
  Escenario: Inicio de sesión exitoso
    Dado que el usuario se encuentra en la página de inicio
    Cuando inicia sesión con el usuario "standard_user" y la contraseña "secret_sauce"
    Entonces debe mostrarse el título "Products"

  @loginFallido
  Escenario: Inicio de sesión con contraseña incorrecta
    Dado que el usuario se encuentra en la página de inicio
    Cuando inicia sesión con el usuario "standard_user" y la contraseña "incorrecta"
    Entonces debe visualizar el mensaje de error