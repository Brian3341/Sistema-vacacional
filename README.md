# Proyecto Final - Curso Java (The Coca-Cola Company)
Cálculo de días de vacaciones — Interfaz gráfica con Java Swing

## Estructura del proyecto
```
CocaColaVacaciones/
├── src/
│   ├── Main.java                 -> Punto de arranque
│   ├── Bienvenida.java           -> Interfaz 1: pantalla de bienvenida
│   ├── TerminosCondiciones.java  -> Interfaz 2: términos y condiciones
│   └── PantallaPrincipal.java    -> Interfaz 3: cálculo de vacaciones
└── README.md
```

## Cómo compilar y ejecutar (línea de comandos)
Necesitás tener el JDK instalado (versión 8 o superior).

```bash
cd CocaColaVacaciones
javac -d bin src/*.java
cp -r src/resources bin/resources
java -cp bin Main
```

> El paso `cp -r src/resources bin/resources` es necesario porque el logo
> (`logo.jpg`) y el ícono de la aplicación (`icono.png`) se cargan como
> recursos desde el classpath. Si usás un IDE (NetBeans/Eclipse/IntelliJ)
> esto se hace automáticamente al compilar.

## Cómo importarlo en NetBeans / Eclipse / IntelliJ
1. Creá un proyecto nuevo de tipo "Java Application".
2. Copiá los 4 archivos de `src/` dentro de la carpeta `src` de tu proyecto
   (sin paquete, o ajustá el `package` si tu IDE lo pide).
3. Marcá `Main.java` como clase principal (Main Class).
4. Ejecutá el proyecto (Run).

## Flujo de la aplicación
1. **Bienvenida**: el usuario escribe su nombre. No se puede avanzar sin nombre.
2. **Términos y Condiciones**: se muestra el nombre del usuario. El botón
   "Continuar" está deshabilitado hasta tildar el checkbox de aceptación;
   el botón "No aceptar" hace lo inverso y regresa a Bienvenida.
3. **Pantalla Principal**: se cargan nombre, apellidos, departamento y
   antigüedad, y se calcula el resultado según el tabulador:

   | Departamento          | 1 año | 2-6 años | 7+ años |
   |------------------------|-------|----------|---------|
   | Atención al cliente    | 6     | 14       | 20      |
   | Logística               | 7     | 15       | 22      |
   | Gerentes                | 10    | 20       | 30      |

   Desde el menú superior se puede: limpiar campos, volver a Bienvenida,
   cambiar el tamaño de fuente (personalización) y ver los datos del
   desarrollador en "Ayuda > Acerca de".

## Notas / posibles mejoras
- El logotipo se dibuja con texto (fuente cursiva) y el ícono de la app se
  genera por código (círculo rojo con "C"), para no depender de imágenes
  externas. Si tenés el logo oficial en PNG, podés reemplazarlo así:
  ```java
  ImageIcon logo = new ImageIcon("ruta/a/tu/logo.png");
  ```
- Podés agregar tu nombre como desarrollador en `PantallaPrincipal.java`,
  dentro del método `crearMenu()`, en el texto del diálogo "Acerca de".
- Si tu curso usaba `JFrame` generados visualmente por NetBeans (con
  `initComponents()` autogenerado), esta versión está escrita a mano pero
  es 100% compatible: podés pegarla directo en un proyecto nuevo.
