<div align="center">

<img src="src/image/money-flow.png" width="140" alt="Conversor de Monedas" />

# 💱 Conversor de Monedas

**Convierte divisas en tiempo real con una interfaz gráfica en Java.**

[![Estado](https://img.shields.io/badge/Estado-MVP%20Completado-2EA043?style=for-the-badge)](https://github.com/JimsimroDev/conversor-monedas)
[![Java](https://img.shields.io/badge/Java-25%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Swing](https://img.shields.io/badge/UI-Swing-5382A1?style=for-the-badge&logo=openjdk&logoColor=white)](https://docs.oracle.com/javase/tutorial/uiswing/)
[![Gson](https://img.shields.io/badge/Gson-2.13.2-6DB33F?style=for-the-badge&logo=google&logoColor=white)](https://github.com/google/gson)
[![API](https://img.shields.io/badge/ExchangeRate--API-v6-1F6FEB?style=for-the-badge)](https://www.exchangerate-api.com/)
[![MVC](https://img.shields.io/badge/Arquitectura-MVC-7B61FF?style=for-the-badge)](#-arquitectura)

</div>

> ✅ **MVP completado** — interfaz gráfica, integración con API en tiempo real y cálculo preciso de divisas.

---

## 📖 Descripción

**Conversor de Monedas** es una aplicación de escritorio escrita en **Java** que obtiene tasas de cambio actualizadas desde **[ExchangeRate-API](https://www.exchangerate-api.com/)** y calcula conversiones entre más de 160 divisas.

El proyecto evolucionó de una versión de consola a una **interfaz gráfica con Swing**, organizada por capas e inspirada en **MVC**, con cálculo monetario preciso usando `BigDecimal`.

---

## 🎬 Demo

<p align="center">
  <img src="demo/Animation.gif" width="900" alt="Demostración del conversor de monedas" />
</p>

<p align="center"><sub>Demo ubicado en <a href="demo/Animation.gif"><code>demo/Animation.gif</code></a></sub></p>

---

## ✨ Características

- 💱 **Conversión en tiempo real** entre múltiples divisas.
- 🖥️ **Interfaz gráfica Swing** con panel de tarjetas y componentes reutilizables.
- 🌍 **Listado dinámico de monedas** obtenido directamente desde la API.
- 🔢 **Cálculo preciso** con `BigDecimal` y redondeo a 2 decimales.
- 🔐 **Credenciales seguras** mediante variables de entorno (`.env`).
- 🧱 **Arquitectura por capas** (modelo / vista / principal).
- 🧪 **Modo consola** con menú e historial de consultas.

---

## 🏗️ Arquitectura

```mermaid
flowchart TD
    U(["👤 Usuario"]) --> V["🖥️ Vista Swing<br/>CurrencyConverterFrame"]
    V --> C["⚙️ ConvertButtonPanel<br/>Evento Convertir"]
    C --> CV["🔢 ConvertidorDeMoneda<br/>BigDecimal"]
    C --> API["🌐 ApiConversonMoneda"]
    API -->|"HTTPS · /pair/{origen}/{destino}"| EXT[("💱 ExchangeRate-API v6")]
    EXT -->|"JSON"| G["🧩 Gson"]
    G --> M["📦 Moneda<br/>record"]
    M --> C
    CV --> C
    C --> R["📊 ResultPanel<br/>Resultado"]
    R --> U
```

| Capa | Responsabilidad |
| --- | --- |
| `modelo` | Reglas de negocio, cálculo de divisas y acceso a la API. |
| `vista` | Componentes Swing: frame, paneles de entrada, selección y resultado. |
| `principal` | Punto de entrada de la versión de consola. |

---

## 🔄 Flujo de conversión

```mermaid
sequenceDiagram
    autonumber
    actor U as 👤 Usuario
    participant UI as 🖥️ Vista Swing
    participant CB as ⚙️ ConvertButtonPanel
    participant API as 🌐 ApiConversonMoneda
    participant EXT as 💱 ExchangeRate-API
    participant M as 📦 Moneda
    participant G as 🧩 Gson

    U->>UI: Ingresa cantidad y elige monedas
    U->>CB: Clic en "Convertir"
    CB->>API: escojerMoneda(origen, destino)
    API->>EXT: GET /pair/{origen}/{destino}
    EXT-->>API: JSON con conversion_rate
    API->>G: fromJson(respuesta, Moneda.class)
    G-->>API: Moneda
    API-->>CB: Moneda
    CB->>M: cantidaMonedas1(cantidad)
    M-->>CB: BigDecimal (2 decimales)
    CB->>UI: setResult("$X ORIGEN = Y DESTINO")
```

---

## 🗂️ Estructura del proyecto

```text
conversor-monedas/
├── src/
│   ├── com/jimsimrodev/conversorMonedas/
│   │   ├── modelo/       # Moneda, ConvertidorDeMoneda, ApiConversonMoneda
│   │   ├── vista/        # Componentes Swing de la interfaz
│   │   └── principal/    # TestConversor (modo consola)
│   └── image/            # Recursos gráficos (iconos e ilustración)
├── lib/                  # gson-2.13.2.jar
├── demo/                 # Animation.gif (demostración)
└── .env                  # API_KEY y BASE_URL (no versionado)
```

---

## 🧰 Tecnologías

| | Tecnología | Uso en el proyecto |
| --- | --- | --- |
| ☕ | [Java 25+](https://openjdk.org/) | Lenguaje y runtime |
| 🖼️ | [Swing](https://docs.oracle.com/javase/tutorial/uiswing/) | Interfaz gráfica de escritorio |
| 🧩 | [Gson 2.13.2](https://github.com/google/gson) | Lectura y escritura de JSON |
| 🌐 | [ExchangeRate-API v6](https://www.exchangerate-api.com/) | Tasas de cambio en tiempo real |
| 🔌 | [HttpClient](https://docs.oracle.com/en/java/javase/21/docs/api/java.net.http/java/net/http/HttpClient.html) | Cliente HTTP nativo de Java |
| 🔢 | [BigDecimal](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/math/BigDecimal.html) | Cálculo monetario preciso |
| 🧠 | Patrón [MVC](https://developer.mozilla.org/es/docs/Glossary/MVC) | Separación de responsabilidades |
| 🛠️ | [IntelliJ IDEA](https://www.jetbrains.com/idea/) · [VS Code](https://code.visualstudio.com/) | Entornos de desarrollo |
| 🐙 | [Git](https://git-scm.com/) · [GitHub](https://github.com/JimsimroDev/conversor-monedas) | Control de versiones |
| 📊 | [Mermaid](https://mermaid.js.org/) | Diagramas de este README |

---

## ⚙️ Requisitos

- **JDK 25 o superior** (probado con OpenJDK 26).
- Una **API Key** gratuita de [ExchangeRate-API](https://www.exchangerate-api.com/).
- Conexión a internet.
- [Git](https://git-scm.com/) para clonar el repositorio.

---

## 📥 Instalación

```bash
# 1. Clonar el repositorio
git clone https://github.com/JimsimroDev/conversor-monedas.git
cd conversor-monedas

# 2. Crear el archivo .env en la raíz del proyecto
cat > .env <<'EOF'
API_KEY=tu_api_key_aqui
BASE_URL=https://v6.exchangerate-api.com/v6/
EOF
```

> 🔐 El archivo `.env` **no se versiona** (está incluido en `.gitignore`). Nunca compartas tu `API_KEY`.

---

## ▶️ Ejecución local

> 💡 Ejecuta los comandos **desde la raíz del proyecto**: la aplicación lee `.env` desde el directorio de trabajo actual.

### Linux / macOS

```bash
# Compilar
mkdir -p build
javac -d build -cp "lib/*" $(find src/com -name "*.java")

# Interfaz gráfica
java -cp "build:lib/*:src" com.jimsimrodev.conversorMonedas.vista.CurrencyConverterFrame

# Modo consola
java -cp "build:lib/*:src" com.jimsimrodev.conversorMonedas.principal.TestConversor
```

### Windows (PowerShell)

```powershell
# Compilar
javac -d build -cp "lib/*" (Get-ChildItem -Recurse -Filter *.java src/com | ForEach-Object FullName)

# Interfaz gráfica
java -cp "build;lib/*;src" com.jimsimrodev.conversorMonedas.vista.CurrencyConverterFrame
```

> 💡 En Windows también puedes ejecutar `run.bat`: compila el proyecto, genera `build\conversor-moneda.jar` y abre la interfaz gráfica.

> ⚠️ La interfaz gráfica usa una **instance main method**, por eso requiere **JDK 25+**. En versiones anteriores, ejecuta el modo consola.

---

## 🖥️ Cómo se usa

1. **Ingresa la cantidad** a convertir en el campo de texto.
2. **Selecciona la moneda de origen** y la **moneda de destino**.
3. Haz clic en **Convertir**.
4. El resultado aparece al instante con el formato `$cantidad ORIGEN = total DESTINO`.

---

<div align="center">

**Hecho con ❤️ por [JimsimroDev](https://github.com/JimsimroDev)**

</div>
