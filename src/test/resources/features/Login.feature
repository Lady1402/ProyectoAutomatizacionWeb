# Autor: lmoralese@choucairtesting.com
#
@login
Feature: Inicio de sesión
  Como usuario de la pagina
  Quiero ingresar a la tienda
  Para realizar compra de productos

  @InicioDeSesión
  Scenario Outline: Iniciar sesión con usuario valido
    Given Que el usuario se encuentra en la pagina de inicio de sesión
    When El usuario ingresa sus datos
      | user          | pass         |
      | standard_user | secret_sauce |
    Then el usuario genera el logout
    Examples:
      | username      | password     | message   |
      | standard_user | secret_sauce | Dashboard |

