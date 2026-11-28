# Banco de Ranoa (JavaFX)

Requisitos: JDK 21 y Maven.

Ejecutar:

    mvn clean javafx:run

Usuarios de prueba:
- Cliente: juan / Juan123!   (cuenta 4152319876543210)
- Cliente: maria / Maria123! (cuenta 4152313849201122)
- Administrador: admin / Admin123!
- Código para registrar administradores: Orsted

Estructura (SOLID):
- model: datos (User, Client, Admin, Account, Movement)
- repository: dónde se guardan los usuarios (interfaz + versión en memoria)
- service: reglas del banco (AuthService, BankService, Validator)
- view: pantallas JavaFX (cada una implementa Screen) y Navigator
