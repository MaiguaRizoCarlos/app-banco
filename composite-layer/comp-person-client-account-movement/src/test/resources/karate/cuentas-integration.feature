Feature: Cuentas integration composite (REST + JSON under /api)

  Background:
    * url baseUrl

  Scenario: listar cuentas
    Given path 'api', 'cuentas', 'listByInfoCuenta'
    And param estado = 'ACTIVE'
    When method get
    Then status 200
    And match header Content-Type contains 'application/json'
    And match response == '#object'
    And match response.status == 'OK'

  Scenario: crear cuenta retorna error por numero de cuanta mayor a 6 caracteres
    * def ts = '' + java.lang.System.currentTimeMillis()
    Given path 'api', 'cuentas', 'saveInfoCuenta'
    And request
    """
    {
      "userRequest": "karate",
      "payload": {
        "numeroCuenta": "4710000",
        "nombreTipoCuenta": "Ahorros",
        "usuarioId": 1,
        "saldoInicial": 2000
      }
    }
    """
    When method post
    Then status 400
    And match header Content-Type contains 'application/json'
    And match response == '#object'
    And match response.status == 'ERROR'

  Scenario: error de validacion al crear cuenta
    Given path 'api', 'cuentas', 'saveInfoCuenta'
    And request
    """
    {
      "userRequest": "karate",
      "payload": {}
    }
    """
    When method post
    Then assert responseStatus >= 400
    And match header Content-Type contains 'application/json'
    And match response == '#object'
