# 🎲 CRAPS DELUXE – MiniProyecto 2

**Autor:** Cristian Camilo Cortes Ortiz  

**Código:** 202478542  

**Universidad del Valle**  

**Programa:** Tecnología en Desarrollo de Software  

**Asignatura:** Fundamentos de Programación Orientada a Eventos  

**Profesor:** Daniel Esteban Gaviria Clavijo  

**Fecha:** 31 Octubre 2025  

---

## 🧩 Descripción del Proyecto

**Craps Deluxe** es una versión digital del clásico juego de casino **CRAPS**, desarrollada en **Java con Swing** bajo el patrón de diseño **MVC (Modelo – Vista – Controlador)**.  

El juego permite disfrutar la experiencia de apostar con **uno o dos jugadores**, integrando una interfaz moderna inspirada en consolas futuristas, animaciones visuales y una lógica completa basada en las **reglas reales del juego Craps**.  

El objetivo del jugador es **apostar dinero y lanzar los dados** para alcanzar combinaciones ganadoras, evitando quedarse sin fondos. El juego termina automáticamente cuando uno de los jugadores pierde todo su dinero.

---

## 🚀 Características Principales

### 🏁 1. Pantalla de Inicio
- Presenta el título **CRAPS DELUXE** con un diseño futurista.  
- Incluye botones para:
  - **Iniciar juego**
  - **Registrar jugadores**
  - **Salir del juego**

### 🎮 2. Selección de Modo
- Permite escoger entre:
  - **Modo Un Jugador**
  - **Modo Multijugador (2 jugadores)**

### 🧍 3. Registro de Jugadores
- Los jugadores ingresan su **nombre** y **saldo inicial** (solo valores enteros en USD).  
- Si se selecciona modo multijugador, se muestran dos formularios de registro.  
- La interfaz sigue la tipografía **Orbitron** y colores neón consistentes con el tema principal.

### 🎯 4. Tablero de Juego (GameGUI)
- Muestra los **dados**, el **turno actual**, y los **saldos** de los jugadores.  
- Los jugadores pueden **apostar dinero** antes de cada lanzamiento.  
- El sistema sigue las **reglas oficiales del Craps**:
  - **2, 3 o 12 → Craps:** el jugador pierde.
  - **7 o 11 → Natural:** el jugador gana.
  - **4, 5, 6, 8, 9 o 10 → Punto:** el jugador debe sacar el mismo número antes de un 7 para ganar.
- Cuando un jugador se queda sin dinero, el juego termina automáticamente.

### 🏆 5. Pantalla de Fin del Juego (Game Over)
- Muestra:
  - El **ganador**
  - Nombres de los jugadores
  - **Saldo inicial y saldo final** de cada jugador  
- Botón para **volver al menú principal** con margen visual adicional para mantener un diseño limpio y equilibrado.

---

## ⚙️ Tecnologías Utilizadas

- **Lenguaje:** Java 17  
- **Interfaz gráfica:** Swing (AWT / javax.swing)  
- **IDE recomendado:** IntelliJ IDEA o NetBeans  
- **Patrón de diseño:** MVC (Modelo – Vista – Controlador)  
- **Fuente tipográfica:** Orbitron  

---

## ▶️ Ejecución del Proyecto

1. Clona este repositorio:
   ```bash
   git clone https://github.com/Cristianco9/univalle-java-miniproyecto-2.git
   ```

2. Abre el proyecto en tu IDE (IntelliJ IDEA o NetBeans).

3. Compila y ejecuta la clase principal App.java.

4. Disfruta de CRAPS DELUXE.

---

## 🎮 Reglas del Juego CRAPS

### 🎲 Tiro de salida:
- Si el lanzamiento da **2, 3 o 12 → Craps**, el jugador **pierde**.  
- Si da **7 o 11 → Natural**, el jugador **gana**.  
- Si da **4, 5, 6, 8, 9 o 10 → Punto**, ese número se convierte en el **valor objetivo**.

---

### 🔁 Rondas posteriores:
El jugador lanza los dados hasta que:  
- Obtiene nuevamente el **punto**, y **gana**, o  
- Saca un **7**, y **pierde**.

---

### 💰 Apuestas:
- Antes de cada tiro, el jugador debe ingresar una **apuesta válida** (solo valores enteros positivos).  
- Si el jugador **gana**, su saldo **aumenta** según la apuesta.  
- Si **pierde**, su saldo **disminuye**.  
- El juego **finaliza automáticamente** cuando un jugador pierde **todo su dinero**.

---

## 💻 Autor

**Cristian Camilo Cortes Ortiz**  
📧 *cristian.cortes.ortiz@correounivalle.edu.co*  
👨🏻‍💻 *Desarrollador de Software – Universidad del Valle*

---

## 📸 Capturas de Pantalla

---

> **Pantalla de inicio**

![Pantalla de inicio](images/StartGUI.png)

---

> **Modo de juego**

![Menu principal](images/GameModeGUI.png)

---

> **Menu de registro de jugadores**

![Instrucciones](images/RegisterGUI.png)

---

> **Usuarios registrados exitosamente**

![Panel de juego](images/PayersRegistered.png)

---

> **Menu principal del juego**

![Nivel completado](images/GameGUI.png)

---

> **Iniciar una apuesta**

![Perdidos todas las vidas](images/StartRound.png)

---

> **Juego terminado**

![Juego terminado](images/GameFinsishedWindow.png)

---

> **Tabla de resultados**

![Tabla de puntuaciones](images/GameOverGUI.png)

---