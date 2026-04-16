Feature: Movimientos integration composite (REST + JSON under /api)

  Background:
    * url baseUrl

  Scenario: listar movimientos
    Given path 'api', 'movimientos', 'listByInfoMovimiento'
    When method get
    Then status 200
    And match header Content-Type contains 'application/json'
    And match response == '#object'
    And match response.status == 'OK'

  Scenario: crear deposito retorna error por cuenta incorrecta
    * def ts = '' + java.lang.System.currentTimeMillis()
    Given path 'api', 'movimientos', 'saveInfoMovimiento'
    And request
    """
    {
      "userRequest": "Juan Maigua",
      "payload": {
        "numeroCuenta": "2254870",
        "tipoMovimientoNombre": "Deposito",
        "valor":100
      }
    }
    """
    When method post
    Then status 400
    And match header Content-Type contains 'application/json'
    And match response == '#object'
    And match response.status == 'ERROR'

  Scenario: error de validacion al crear movimiento
    Given path 'api', 'movimientos', 'saveInfoMovimiento'
    And request
    """
    {
      "userRequest": "Juan Maigua",
      "payload": {}
    }
    """
    When method post
    Then assert responseStatus >= 400
    And match header Content-Type contains 'application/json'
    And match response == '#object'
