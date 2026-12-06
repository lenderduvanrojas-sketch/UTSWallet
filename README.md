# UTSWallet

Plataforma financiera digital para estudiantes de las Unidades Tecnológicas de Santander (UTS), hecha en Java con interfaz gráfica (Swing). Usa una moneda virtual llamada **DUTS** que se puede transferir entre usuarios y ganar participando en eventos institucionales.

Proyecto del curso de Programación Orientada a Objetos - UTS 2026.

## Integrantes

- Johan Steven Barbosa Valencia
- Lennder Duvan Rojas
- Prof Julian Santoyo 

## Funcionalidades

**Usuarios**
- Registro e inicio de sesión (estudiantes y administrativos)
- Perfil del usuario y cambio de contraseña
- Saldo de DUTS y progreso hacia los 70.000 DUTS de graduación

**DUTS**
- Transferir DUTS a otros usuarios (con validación de saldo)
- Historial de movimientos y exportación a archivo de texto
- Promedio de DUTS por semana, mes, año y semestre
- Administración de DUTS por el administrativo (asignar, consultar, establecer saldo y retirar)

**Novedades (eventos UTS)**
- Consultar novedades, ver cuáles otorgan DUTS y sus condiciones
- Inscribirse y cancelar la inscripción
- Búsqueda y filtro
- Gestión de novedades (crear, consultar, actualizar y eliminar) y marcado de asistencia, que entrega los DUTS

**Otras**
- Ranking top 15 de estudiantes con más DUTS
- Calendario de eventos
- Calculadora de notas
- Modo claro / oscuro

## Conceptos de POO aplicados

- **Herencia:** `Estudiante` y `Administrativo` heredan de `Persona`
- **Abstracción:** `Persona` es una clase abstracta
- **Polimorfismo:** `getTipoUsuario()`, `getDetalle()` y `datosExtraParaArchivo()` se comportan distinto en cada clase hija
- **Interfaces:** `Persistible`
- **Encapsulamiento:** atributos privados con getters y setters
- **Persistencia:** archivos de texto (`cuentas.txt`, `movimientos.txt`, `novedades.txt`, `inscripciones.txt`)
- **Excepciones:** `SaldoInsuficienteException` y validación de todos los datos que ingresa el usuario

## Estructura del proyecto

- `modelo`: clases de datos (`Persona`, `Estudiante`, `Administrativo`, `Cuenta`, `Movimiento`, `Novedad`, `Inscripcion`, `Nota`)
- `vista`: ventanas JFrame
- `persistencia`: lectura y escritura de archivos (`GestorCuentas`, `GestorMovimientos`, `GestorNovedades`)
- `util`: `Tema` (color rojo y modo claro/oscuro) y `Validador`

## Cómo ejecutarlo

1. Abrir el proyecto con Apache NetBeans (probado con NetBeans 31 y JDK 26; el código es compatible con Java 17 o superior).
2. Ejecutar la clase `MenuInicial` (clic derecho > Run File).
3. Registrar un usuario desde **Registrarse**. Para probar las funciones de administrador, registrar una cuenta de tipo **Administrativo**.

Los archivos de datos se crean solos la primera vez que se usa el programa.
