# Encuentra+ — IntelliJ IDEA y JavaFX 21

Aplicación de escritorio JavaFX 21 con FXML editable en Scene Builder, arquitectura por capas y soporte para SQL Server. El modo inicial es `mock`, de modo que todas las pantallas funcionan sin instalar una base de datos.

El proyecto integra en la rama `main` la configuración de **IntelliJ IDEA y Java 21** de `Objetos_Perdidos_JavaFX21`, junto con los módulos de usuarios, reclamos y custodia.

## Requisitos

- JDK 21. En el equipo de desarrollo actual está disponible en `C:\Users\angel\.jdks\ms-21.0.12.1`.
- Maven no necesita instalación global: el proyecto incluye Maven Wrapper.
- Scene Builder 21 o posterior es opcional para editar los FXML.
- SQL Server 2019 o posterior solo es necesario para el modo conectado.

## Clonar o actualizar

Para obtener el proyecto por primera vez:

```powershell
git clone --branch main https://github.com/Adrian-Anampa/ProyectoCIB02M.git Objetos_Perdidos
cd Objetos_Perdidos
```

Para actualizar un clon existente, guardar o confirmar primero los cambios propios y ejecutar:

```powershell
git switch main
git pull --ff-only origin main
```

## Compilar y ejecutar

Desde PowerShell, ubicado en la carpeta del proyecto:

```powershell
$env:JAVA_HOME = 'C:\Users\angel\.jdks\ms-21.0.12.1'
.\mvnw.cmd clean test
.\mvnw.cmd javafx:run
```

Usuarios del modo demostración:

| Rol | Correo | Contraseña |
|---|---|---|
| Administrador | `admin@uni.edu.pe` | `123456` |
| Estudiante de demostración | `estudiante@demo.pe` | `Demo123*` |

Los estudiantes pueden crear una cuenta desde la pantalla de registro y luego iniciar sesión.

## IntelliJ IDEA

1. En IntelliJ IDEA, elegir **File > Open** y seleccionar la carpeta del clon (`Objetos_Perdidos`) o su archivo `pom.xml`. Si se solicita, importar como proyecto Maven.
2. Abrir **File > Project Structure > Project** y comprobar **SDK: ms-21** (JDK 21 ya registrado en este equipo) y **Language level: 21**. En otro equipo, agregar cualquier JDK 21 mediante **Add SDK > JDK**.
3. En **Settings > Build, Execution, Deployment > Build Tools > Maven**, usar **Maven Wrapper**. En **Runner**, seleccionar **JRE: Project JDK**; en **Importing**, también elegir el JDK del proyecto si aparece esa opción.
4. En la ventana **Maven**, pulsar **Reload All Maven Projects** y esperar a que se descarguen/importen las dependencias.
5. En el selector superior, elegir **Encuentra+ - JavaFX 21** y pulsar **Run** (o `Shift+F10`). También se puede abrir `src/main/java/pe/edu/objetoshallados/Launcher.java` y ejecutar su método `main` con el triángulo verde.
6. Para verificar el proyecto, ejecutar la configuración **Encuentra+ - Pruebas**.

Se incluyen tres configuraciones compartidas en `.run/`: ejecución directa, ejecución Maven (`javafx:run`) y pruebas (`clean test`). La ejecución directa fija `APP_MODE=mock` para la demostración. No es necesario agregar manualmente el SDK de JavaFX ni configurar `--module-path`: Maven aporta los módulos 21.0.6. Para depurar, usar **Debug** sobre la configuración directa.

Si una configuración indica que falta el módulo, recargar Maven y comprobar que esté seleccionado el módulo `objetos-perdidos` en **Run > Edit Configurations**. Si aparece `release version 21 not supported`, el compilador o Maven está usando otro JDK: seleccionar JDK 21 también en las opciones de Maven.

Guía oficial: [JavaFX en IntelliJ IDEA](https://www.jetbrains.com/help/idea/javafx.html) y [JavaFX con Maven](https://openjfx.io/openjfx-docs/).

## Visual Studio Code

1. Abrir esta carpeta completa con VS Code.
2. Instalar las extensiones recomendadas cuando VS Code lo solicite: **Extension Pack for Java** y **Maven for Java**.
3. Seleccionar el JDK 21 con `Java: Configure Java Runtime`.
4. Ejecutar la configuración **Ejecutar Objetos Perdidos (JavaFX)**, que usa `pe.edu.objetoshallados.Launcher`, o ejecutar `javafx:run` desde la vista Maven o la terminal.

La carpeta `.vscode` contiene recomendaciones y una configuración de ejecución.

## Funcionalidades de objetos, fotos, QR y avisos

- El catálogo permite buscar por palabra clave, categoría, lugar, fecha y estado. Se pueden publicar objetos y editar publicaciones propias mientras estén disponibles.
- Las fotos PNG/JPG se validan (máximo 5 MB) y se copian a `data/images/` con un nombre UUID. La base de datos conserva la ruta de la copia.
- El detalle muestra un QR escaneable con el identificador `OBJ-00001` del objeto.
- Los avisos de reclamos resueltos aparecen en la pantalla de avisos y se pueden marcar como leídos. Los indicadores muestran publicados, disponibles, reclamos pendientes, devueltos y objetos por categoría.

## Scene Builder

Los diseños están en `src/main/resources/fxml/` y los estilos en `src/main/resources/css/app.css`. En Scene Builder se puede abrir cualquier `.fxml` directamente. Si solicita el classpath, agrega `target/classes` después de compilar una vez.

## SQL Server

La ejecución en IntelliJ se valida en modo demostración. El inicio de sesión y registro todavía usan `FakeUsuarioRepository`, incluso si se selecciona `APP_MODE=sqlserver`; no se ha completado ni validado la integración de usuarios con SQL Server.

1. Ejecutar `database/01-schema-and-seed.sql` en SQL Server Management Studio o Azure Data Studio.
2. Mantener las credenciales fuera del código y definirlas antes de arrancar:

```powershell
$env:APP_MODE = 'sqlserver'
$env:APP_DB_URL = 'jdbc:sqlserver://localhost:1433;databaseName=ObjetosPerdidosDB;encrypt=true;trustServerCertificate=true'
$env:APP_DB_USER = 'sa'
$env:APP_DB_PASSWORD = 'tu-clave'
.\mvnw.cmd javafx:run
```

Si no se define `APP_MODE=sqlserver`, la aplicación usa datos simulados. La interfaz nunca consulta SQL directamente: los controladores llaman servicios y estos delegan en el repositorio.

Los scripts de la rama `database` se conservaron en `database/avance-database/`. Definen `ObjetosPerdidosUNI`, con tablas diferentes al esquema `ObjetosPerdidosDB` que espera este repositorio JDBC. Se guardan como referencia; no deben ejecutarse como sustituto de `01-schema-and-seed.sql` para esta aplicación.

Los datos de demostración, incluidas las cuentas registradas, viven en memoria y se reinician al cerrar la aplicación. Las fotos copiadas a `data/images/` permanecen en disco.

## Estructura

```text
src/main/java/.../controller   Controladores JavaFX
src/main/java/.../service      Validaciones y casos de uso
src/main/java/.../repository   Mock y JDBC SQL Server
src/main/resources/fxml        Pantallas editables en Scene Builder
src/main/resources/css         Identidad visual común
database                       Esquema JDBC de la rama funcional
database/avance-database       Scripts preservados de la carpeta original
.idea                          SDK 21, compilador y codificación para IntelliJ
.run                           Configuraciones compartidas de ejecución y pruebas
.vscode                        Configuración de ejecución y extensiones recomendadas
docs                           Requisitos, arquitectura, informes y UML
data/images                    Imágenes persistidas en desarrollo (ignoradas por Git)
.github                        Plantilla de pull request del equipo
```

El contrato entre la interfaz, los servicios y la persistencia está definido en
`src/main/java/pe/edu/objetoshallados/repository/AppRepository.java`. Las implementaciones
pueden cambiar entre datos de demostración y SQL Server sin modificar los FXML.

## Verificación

Ejecutar `.\mvnw.cmd clean verify` con JDK 21 para compilar, ejecutar las **11 pruebas** y generar `target/objetos-perdidos-1.0.0.jar`. La suite carga las 16 vistas FXML con sus controladores y comprueba autenticación, registro, repositorio de demostración, edición, imágenes, QR y avisos. Este JAR requiere sus dependencias y se ejecuta mediante IntelliJ o `javafx:run`.

El proyecto usa Maven Wrapper 3.9.9 y Maven Central; se necesita conexión para la primera descarga de dependencias. La conexión a SQL Server requiere una validación independiente con una instancia configurada.
