💱 Conversor de Monedas en Java

Aplicación de consola desarrollada en Java que permite convertir monedas en tiempo real utilizando la API de tasas de cambio de ExchangeRate-API.

El sistema permite seleccionar diferentes pares de monedas, ingresar un monto y obtener el valor convertido utilizando datos actualizados desde una API externa.

📌 Características

Conversión de monedas en tiempo real

Consumo de API REST mediante HttpClient

Procesamiento de respuestas JSON con Gson

Historial de conversiones

Registro de conversiones con marca de tiempo

Soporte para múltiples monedas

Interfaz de consola interactiva

Resultados formateados con 2 decimales
🧱 Arquitectura del Proyecto

El proyecto sigue una estructura por capas para mantener el código organizado.

src
 └── com.alura.conversordemoneda
      │
      ├── api
      │    ExchangeRateClient
      │    PairConversionResponse
      │
      ├── app
      │    ConversorApp (Main)
      │
      ├── domain
      │    CurrencyPair
      │    Conversion
      │    ConversionHistory
      │
      ├── service
      │    CurrencyConverterService
      │
      ├── ui
      │    ConsoleMenu

Descripción de capas
Carpeta	Responsabilidad
api	Comunicación con la API externa
app	Punto de entrada del programa
domain	Modelos del dominio
service	Lógica de negocio
ui	Interacción con el usuario
util	Utilidades del sistema
🌍 Monedas Soportadas

Actualmente el conversor permite:

Opción	Conversión
1	USD → ARS
2	ARS → USD
3	USD → BRL
4	BRL → USD
5	USD → COP
6	COP → USD
7	EUR → USD
8	USD → EUR
9	USD → MXN
🖥 Ejemplo de ejecución
*************************************
Sea bienvenido/a al Conversor de Moneda

1) Dólar -> Peso Argentino
2) Peso Argentino -> Dólar
3) Dólar -> Real Brasileño
4) Real Brasileño -> Dólar
5) Dólar -> Peso Colombiano
6) Peso Colombiano -> Dólar
7) Euro -> Dólar
8) Dólar -> Euro
9) Dólar -> Peso Mexicano
10) Salir

Elija una opción válida:
*************************************

Ejemplo de conversión:

Ingrese el monto a convertir:
15000

Moneda origen: ARS
Moneda destino: USD
Resultado: 10.33
📜 Historial de conversiones

El sistema registra cada conversión realizada con fecha y hora.

Ejemplo:

================================
Historial de conversiones
================================

08/03/2026 21:30:12 | 15000.00 ARS -> 10.33 USD
08/03/2026 21:32:04 | 50.00 USD -> 42050.00 ARS
⚙️ Tecnologías utilizadas

Java 21

HttpClient (Java estándar)

Gson

API REST

📦 Dependencias

Para procesar JSON se utiliza:

Gson

Descargar desde:

https://mvnrepository.com/artifact/com.google.code.gson/gson
