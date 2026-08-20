# Cómo cambiar el logo de la aplicación

El proyecto ya viene con el logo oficial de Coca-Cola cargado:

- `src/resources/logo.jpg` → logo horizontal, usado en las 3 pantallas.
- `src/resources/icono.png` → logo redondo, usado como ícono de la app
  (barra de título / taskbar).

Si en algún momento querés reemplazarlos por otras imágenes (por ejemplo,
si tu profesor te pide otra variante del logo), seguí estos pasos.

## 1. Conseguí tu imagen

- Formato recomendado: **PNG con fondo transparente**.
- Para el **logo dentro de las pantallas**: algo tipo 300x100 px funciona bien.
- Para el **ícono de la aplicación** (el que aparece en la barra de título /
  taskbar): usá una imagen cuadrada, por ejemplo 64x64 px o 128x128 px.

## 2. Reemplazá los archivos dentro de `src/resources/`

La carpeta ya existe con esta estructura:

```
CocaColaVacaciones/
├── src/
│   ├── resources/
│   │   ├── logo.jpg       <- logo horizontal para las pantallas
│   │   └── icono.png      <- ícono redondo de la aplicación
│   ├── Main.java
│   ├── Bienvenida.java
│   ├── TerminosCondiciones.java
│   └── PantallaPrincipal.java
```

Para cambiar el logo, **lo más simple es sobrescribir estos 2 archivos**
con tus nuevas imágenes, manteniendo exactamente los mismos nombres
(`logo.jpg` e `icono.png`). Así no hace falta tocar ni una línea de código:
las clases `Bienvenida.cargarLogo(...)` y `Bienvenida.crearIconoApp()` ya
apuntan a esas rutas.

Si preferís usar otro nombre de archivo o otro formato (por ejemplo
`logo.png`), sí vas a tener que editar el código:

- En `Bienvenida.java`, dentro del método `cargarLogo(...)`, cambiá la
  ruta `"/resources/logo.jpg"`.
- En el mismo archivo, dentro de `crearIconoApp()`, cambiá la ruta
  `"/resources/icono.png"`.

Como las 3 pantallas llaman a `Bienvenida.cargarLogo(...)` y
`Bienvenida.crearIconoApp()`, con ese único cambio se actualiza el logo y
el ícono en toda la aplicación.

## 3. (Opcional) Ajustar el tamaño del logo en cada pantalla

En cada clase (`Bienvenida.java`, `TerminosCondiciones.java`,
`PantallaPrincipal.java`) vas a encontrar una línea así:

```java
JLabel lblLogo = new JLabel(Bienvenida.cargarLogo(240, 136));
```

Los dos números son ancho y alto en píxeles. Si tu nueva imagen tiene una
proporción distinta (por ejemplo, más cuadrada), ajustá estos valores para
que no se vea estirada o achicada.

## 4. Si compilás por línea de comandos, incluí la carpeta `resources`

El `getResource(...)` busca el archivo dentro del **classpath**, así que al
compilar tenés que copiar la carpeta `resources` a la carpeta de salida
(`bin`):

```bash
javac -d bin src/*.java
cp -r src/resources bin/resources
java -cp bin Main
```

Si usás NetBeans / Eclipse / IntelliJ, alcanza con que `resources` esté
dentro de `src` (o de la carpeta configurada como "Sources Root"): el IDE la
copia automáticamente al compilar.

## Resumen rápido

| Qué cambiar          | Dónde                                              |
|-----------------------|-----------------------------------------------------|
| Logo de las pantallas  | Sobrescribir `src/resources/logo.jpg` (o editar `cargarLogo()` en `Bienvenida.java`) |
| Ícono de la aplicación | Sobrescribir `src/resources/icono.png` (o editar `crearIconoApp()` en `Bienvenida.java`) |
| Tamaño del logo mostrado | Parámetros de `Bienvenida.cargarLogo(ancho, alto)` en cada pantalla |
