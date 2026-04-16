Feature: Reporte integration composite (REST + JSON under /api)

  Background:
    * url baseUrl

  Scenario: reporte por rango
    Given path 'api', 'reportes'
    And param fechaDesde = '2026-01-01'
    And param fechaHasta = '2026-12-31'
    And param idCliente = 1
    When method get
    Then status 200
    And match header Content-Type contains 'application/json'
    And match response == '#object'
    And match response.status == 'OK'
