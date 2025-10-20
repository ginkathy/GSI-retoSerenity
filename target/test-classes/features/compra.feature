#language: es
@testfeature
Característica: Compra
  Yo, como usuario
  Quiero, agregar productos al carrito
  Para realizar una compra

  @test
  Esquema del escenario: Realizar un compra de 2 articulos
    Dado que me encuentro en la pagina de demoblaze
    Cuando busco el producto <producto1>
    Y lo agrego al carrito de compras
    Y busco el producto <producto2>
    Y lo agrego al carrito de compras
    Entonces valido los articulos en el carrito
    Y completo el formulario de compra con los datos <name> <country> <city> <creditCard> <month> <year>
    Y valido que la compra se haya realizado con el mensaje "Thank you for your purchase!"

    Ejemplos:
      | producto1       | producto2 | name          | country   | city    | creditCard   | month | year   |
      | "Iphone 6 32gb" | "Nexus 6" | "Luis Castro" | "Ecuador" | "Quito" | "3333333333" | "05"  | "2025" |
