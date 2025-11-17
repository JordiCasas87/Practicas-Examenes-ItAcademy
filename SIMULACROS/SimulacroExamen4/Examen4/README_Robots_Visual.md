# 🤖 Competición de robots

## 🧩 Contexto

Una empresa de ingeniería organiza cada año una **competición de robots
autónomos** en diferentes categorías: terrestres, acuáticos y aéreos.\
Cada robot tiene características únicas y participa en pruebas
destinadas a evaluar sus capacidades.

------------------------------------------------------------------------

## 👀 Objetivo

Implementar un sistema en **Java** que permita **registrar robots
competidores** y **consultar sus capacidades y desempeño**.

> 💡 No es necesario usar base de datos ni interfaz gráfica.\
> El funcionamiento puede demostrarse en `main()` o mediante **pruebas
> unitarias**.\
> Se espera que apliques **POO**: herencia, polimorfismo,
> encapsulamiento y diseño orientado al comportamiento.

------------------------------------------------------------------------

# 📌 1 --- Registro de robots

Los robots comparten los siguientes **atributos generales**:

-   **Nombre**
-   **Fabricante**
-   **Año de fabricación**
-   **Fecha de registro en la competición**

### 📂 Atributos específicos según el tipo de robot

  -----------------------------------------------------------------------
  **Tipo de robot**            **Atributos específicos**
  ---------------------------- ------------------------------------------
  **Terrestre**                Velocidad máxima (km/h), tipo de tracción
                               (**ORUGAS**, **RUEDAS**)

  **Acuático**                 Profundidad máxima (m), sistema de
                               propulsión (**HÉLICE**, **CHORRO**)

  **Aéreo**                    Altitud máxima (m), autonomía de vuelo
                               (minutos)
  -----------------------------------------------------------------------

------------------------------------------------------------------------

# 📌 2 --- Descripción técnica

Cada robot debe implementar el método:

``` java
getTechnicalDescription()
```

que devuelve una descripción basada en sus características.

### ✨ Ejemplos

### 🚜 Robot Terrestre

"TankBot, fabricado por RoboCorp en 2022, usa tracción ORUGAS y alcanza
hasta 40 km/h."

### 🌊 Robot Acuático

"AquaRunner alcanza una profundidad de 500 m con propulsión tipo HÉLICE.
Fabricado por AquaTech en 2021."

### ✈️ Robot Aéreo

"SkyDancer vuela hasta 3000 m durante 90 minutos. Fabricado en 2023 por
AeroDynamics."

------------------------------------------------------------------------

# 📌 3 --- Consultas del sistema

El sistema debe permitir:

1.  **Listar todos los robots registrados** junto con su descripción
    técnica.\
2.  **Filtrar robots terrestres** con velocidad mayor que **X km/h**.\
3.  **Buscar robots por fabricante**, independientemente del tipo.

> 💡 Se valorará el uso de **Streams**, métodos auxiliares y separación
> de responsabilidades.

------------------------------------------------------------------------

# 📌 4 --- Competición de resistencia extrema

Se organiza una competición especial para robots **terrestres** y
**aéreos** que puedan operar en condiciones extremas.

### ✔️ Requisitos de participación

  **Tipo de robot**   **Condición necesaria**
  ------------------- ----------------------------------------
  **Terrestre**       Tener tracción **ORUGAS**
  **Aéreo**           Autonomía de vuelo de **≥ 60 minutos**

⚠️ **Solo los robots terrestres y aéreos deben ser evaluados.**\
Los acuáticos no participan.

------------------------------------------------------------------------

## 📝 Clase auxiliar para imprimir informes

``` java
public class ResistanceReportPrinter {
    public void printReport(List<ResistanceEvaluable> robots) {
        System.out.println("=== Resilience Test Reports ===");
        for (ResistanceEvaluable robot : robots) {
            System.out.println(robot.getResistanceReport());
            System.out.println();
        }
    }
}
```

------------------------------------------------------------------------

# 📌 Ejemplo de salida esperada

    === Resilience Test Reports ===

    SkyX-1: autonomía de 75 minutos. Apto para la competición.

    FlyBot-3: autonomía de 45 minutos. No cumple los requisitos.

    T-1000: tracción ORUGAS confirmada. Apto para la competición.

------------------------------------------------------------------------

# 🎯 Tu objetivo final

Implementar una solución que permita:

-   **Evaluar una lista de robots** que pueden participar en la
    competición de resistencia extrema.\
-   **Generar un informe** mostrando cuáles cumplen los requisitos y
    cuáles no.
