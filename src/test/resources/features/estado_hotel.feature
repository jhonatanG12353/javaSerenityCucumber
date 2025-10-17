Feature: Estado operativo del hotel

  Scenario: Desactivar hotel
    Given el hotel "Santa Marta Resort" con estado actual "Activo"
    When el administrador seleccione "Desactivar por mantenimiento"
    Then el sistema debe cambiar su estado a "Inactivo"
    And notificar a todos los módulos dependientes (reservas, tareas, clientes)
