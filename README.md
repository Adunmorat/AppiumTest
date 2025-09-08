# Appium + Java + TestNG (Android)


## Requisitos
- Java 21+
- Maven 3.9+
- Android SDK + adb configurado en PATH
- Dispositivo Android conectado (USB o Wi‑Fi ADB) y con **Depuración USB** activa
- Appium Server en ejecución (por ejemplo):
- `appium --allow-insecure chromedriver_autodownload`


## Variables recomendadas (opcional)
Puedes sobreescribir por CLI o variables de entorno:

Ingreso de Informacion del dispositvo.
- `DEVICE_NAME` (por defecto: HONOR Magic5 Lite 5G)
- `UDID` (ej. AWYR6R3620002132)
- `PLATFORM_VERSION` (ej. 13)
- `APP_PACKAGE` (por defecto: com.hihonor.calculator)
- `APP_ACTIVITY` (por defecto: com.hihonor.calculator.Calculator)
- `APPIUM_SERVER` (por defecto: http://127.0.0.1:4723)


Ejemplos:


```bash
# Por variables de entorno
export UDID=AWYR6R3620002132
export APPIUM_SERVER=http://192.168.100.40:4723
mvn -q -Dtest=CalculatorTests test


# O con -D propiedades
mvn -q -DUDID=AWYR6R3620002132 -DAPPIUM_SERVER=http://192.168.100.40:4723 \
-DAPP_PACKAGE=com.hihonor.calculator -DAPP_ACTIVITY=com.hihonor.calculator.Calculator \
-Dtest=CalculatorTests test