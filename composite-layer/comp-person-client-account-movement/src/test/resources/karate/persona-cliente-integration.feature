Feature: API integration composite (REST + JSON under /api)

  Background:
    * url baseUrl

  Scenario: listar clientes
    Given path 'api', 'clientes', 'listByInfoCliente'
    And param idCliente = 1
    When method get
    Then status 200
    And match header Content-Type contains 'application/json'
    And match response == '#object'
    And match response.status == 'OK'

  Scenario: crear cliente retorna error por contraseña muy corta
    * def ts = '' + java.lang.System.currentTimeMillis()
    Given path 'api', 'clientes', 'saveInfoUsuario'
    And request
    """
    {
      "userRequest": "karate",
      "payload": {
        "nombre": "Juan Carlos",
        "apellido": "Maigua Rizo",
        "genero": "M",
        "edad": 30,
        "cedula": "0550458681",
        "direccion": "Direccion test",
        "telefono": "0999999999",
        "contrasena": "12",
        "estado": "ACTIVE"
      }
    }
    """
    When method post
    Then status 400
    And match header Content-Type contains 'application/json'
    And match response == '#object'
    And match response.status == 'ERROR'

  Scenario: error de validación cliente
    Given path 'api', 'clientes', 'saveInfoUsuario'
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
