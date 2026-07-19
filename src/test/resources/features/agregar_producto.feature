# language: es

Característica: Gestión del carrito de compras

  @agregarProducto
  Escenario: Agregar un producto al carrito

    Dado que el usuario ha iniciado sesión con el usuario "standard_user" y la contraseña "secret_sauce"
    Cuando agrega el producto "Sauce Labs Backpack"
    Y abre el carrito de compras
    Entonces debe visualizar el producto "Sauce Labs Backpack"
    Y el carrito debe contener 1 producto
