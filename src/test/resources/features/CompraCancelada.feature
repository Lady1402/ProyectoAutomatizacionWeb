# Autor: lmoralese@choucairtesting.com
#
@Compra
Feature: Compra y validación de funcionalidad de carrito
  Como cliente de la pagina
  Quiero ingresar a la tienda
  Para realizar compra de productos

  @CompraDeProductosCancelada
  Scenario Outline: Realizar compra
    Given Que el usuario se encuentra en la pagina de inicio de sesión
    When El usuario ingresa sus datos
      | user          | pass         |
      | standard_user | secret_sauce |
    And selecciona los productos
    Then selecciona boton de carrito
    And selecciona checkout y cancela la compra
    And continua la compra
    Then el usuario genera el logout
    Examples:
      | username      | password     | message   |
      | standard_user | secret_sauce | Dashboard |

