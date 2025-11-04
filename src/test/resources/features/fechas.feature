Feature: Selección de fecha en campo de formulario
  Como usuario de la aplicación
  Quiero poder seleccionar una fecha desde un calendario emergente
  Para evitar errores al ingresar fechas manualmente

  @abrircalendario
  Scenario: Apertura del calendario emergente
    Given que el usuario abre la página del datepicker
    When hace clic en el campo de fecha
    Then el calendario emergente debe mostrarse
  @seleccionarfecha
  Scenario: Selección de una fecha específica en un mes diferente al actual
    Given que el usuario abre la página del datepicker
    When selecciona la fecha "4" del mes "October" del año "2025"
    Then la fecha seleccionada debe mostrarse en el campo de entrada en el formato "mm/dd/yyyy"
