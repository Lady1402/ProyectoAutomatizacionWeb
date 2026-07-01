# Autor: lmoralese@choucairtesting.com
#
@login
Feature: Inicio de sesión


  @InicioDeSesión
  Scenario Outline: Iniciar sesión con usuario valido
    Given Que el usuario requiere ingresar a la pagina
    When El usuario ingresa sus credenciales usuario
      | usuario    | contraseña |
      | <username> | <password> |
    And se da clic en el boton de Acceso
    Then validate the text on screen <message>
    #Then validate the text on screen <message>
    Examples:
      | usuario | contraseña | message   |
      | Admin   | admin123   | Dashboard |
