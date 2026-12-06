# Sistema Gestor de Inventario - InventPro

**Descripción:** Sistema en Java para controlar productos, entradas, salidas, pedidos pendientes y productos retirados. Usa estructuras de datos implementadas a mano con nodos: un árbol binario de búsqueda para los productos, una lista doble para los movimientos, una cola para los pedidos por stock mínimo y una pila para los retirados. La interacción con el usuario es por cuadros de diálogo (`JOptionPane`).

Curso: SC-304 Estructura de Datos, Universidad Fidélitas. Grupo 5.

## Integrantes

| Persona | Integrante | Parte |
|---|---|---|
| 1 | _(nombre)_ | Árbol BST: `Producto`, `NodoArbol`, `ArbolBST` (opciones a, b, c, g) |
| 2 | _(nombre)_ | Lista doble: `Movimiento`, `NodoLista`, `ListaDoble` (opciones d, e, f) |
| 3 | _(nombre)_ | Cola y pila: `Pedido`, `NodoCola`, `ColaPedidos`, `Retiro`, `NodoPila`, `PilaRetiros` (opciones h, i, j, k) |
| 4 | _(nombre)_ | Integración: `GestorInventario`, `MenuOp`, `Principal`, `Validador` (opción l), README y repositorio |

## Cómo ejecutar

**NetBeans:** abrir la carpeta del repositorio como proyecto y ejecutar (Run). La clase principal es `inventpro.Principal`.

**Consola:**

```
javac -d build/classes src/inventpro/*.java
java -cp build/classes inventpro.Principal
```

## Menú

```
a) Registrar producto          g) Ver árbol de productos
b) Buscar producto             h) Revisar stock mínimo
c) Modificar producto          i) Ver pedidos pendientes (y atender el primero)
d) Registrar entrada           j) Retirar producto
e) Registrar salida            k) Ver productos retirados
f) Ver movimientos             l) Salir
```

Después de cada operación el menú vuelve al inicio. Si se presiona Cancelar mientras se piden datos, la operación se cancela y se vuelve al menú.

## Estructura del proyecto

Todas las clases están en el paquete `inventpro` (`src/inventpro/`):

| Nivel | Clases |
|---|---|
| Control | `Principal` (main), `MenuOp` (menú con JOptionPane), `Validador` |
| Gestor | `GestorInventario` (conecta las cuatro estructuras) |
| Estructuras | `ArbolBST`, `ListaDoble`, `ColaPedidos`, `PilaRetiros` |
| Nodos | `NodoArbol`, `NodoLista`, `NodoCola`, `NodoPila` |
| Datos | `Producto`, `Movimiento`, `Pedido`, `Retiro` |

## Cómo se conectan las estructuras

`GestorInventario` tiene una referencia a cada estructura (`arbol`, `historial`, `pedidos`, `retiros`):

- **Entrada (d):** suma la cantidad al producto en el árbol y guarda un movimiento `ENTRADA` en la lista doble.
- **Salida (e):** valida que no supere la existencia, resta en el árbol y guarda un movimiento `SALIDA` en la lista. Si con esa salida el producto **llega** al stock mínimo, muestra la alerta y **encola un pedido** de reposición (lo necesario para llegar al doble del stock mínimo). Solo se genera el pedido al cruzar el mínimo, para no repetir pedidos del mismo producto en cada salida.
- **Revisar stock mínimo (h):** recorre el árbol y lista los productos con `cantidad <= stockMinimo`.
- **Pedidos (i):** muestra la cola. Si el usuario confirma, atiende el pedido del frente: lo desencola, suma la mercadería al producto en el árbol y lo registra como `ENTRADA` en la lista.
- **Retiro (j):** pide confirmación, resta la cantidad en el árbol y apila el retiro (código, motivo, fecha y cantidad). También revisa el stock mínimo.
- **Modificar (c):** cambia nombre, categoría, precio y stock mínimo. La cantidad solo cambia con entradas, salidas, pedidos y retiros, para que todo cambio de existencias quede en el historial.

## Validaciones (`Validador`)

- Código: no vacío, solo letras y números, máximo 10 caracteres. Se guarda en mayúsculas. No se permiten códigos duplicados.
- Campos de texto: no pueden quedar vacíos.
- Cantidades: enteros no negativos (entradas, salidas y retiros deben ser mayores que cero).
- Precio: número no negativo, con punto decimal opcional.
- Salidas y retiros: no pueden superar la existencia.
- Fechas: se guardan como `String` con formato `dd/mm/aaaa`.
- Opciones del menú: una letra de la `a` a la `l`.
- Confirmación antes de retirar productos y antes de salir.

## Reglas del proyecto

- **No se usa ningún arreglo ni colección** (`ArrayList`, `Stack`, `Queue`, `Map`, `String[]`, etc.). Todo se hace con nodos propios. La única excepción es la firma obligatoria `main(String[] args)`.
- Los textos se recorren con `charAt` (sin `split` ni `toCharArray`).
- Los recorridos y los métodos `mostrar` devuelven un `String` para mostrarlo en un `JOptionPane`.

## Contrato con las estructuras de Persona 2 y Persona 3

El gestor ya está programado contra estos métodos (según el UML del Avance 1). Mientras no estén listas, en la rama de integración hay **esqueletos temporales** con estos mismos métodos, marcados con `ESQUELETO TEMPORAL`, para que el proyecto compile. Cada persona reemplaza esos archivos con su versión final y agrega su clase nodo.

| Clase | Métodos que usa el gestor |
|---|---|
| `Movimiento` | `Movimiento()`, setters de `codigoProducto`, `tipo`, `cantidad`, `fecha`, `responsable`, y `toString()` |
| `ListaDoble` | `vacia()`, `insertar(Movimiento)` al final, `mostrarAdelante(): String`, `mostrarAtras(): String` |
| `Pedido` | `Pedido()`, setters/getters de `codigoProducto`, `cantidad`, `fecha`, y `toString()` |
| `ColaPedidos` | `vacia()`, `encolar(Pedido)`, `desencolar(): Pedido`, `verFrente(): Pedido`, `mostrar(): String` |
| `Retiro` | `Retiro()`, setters/getters de `codigoProducto`, `motivo`, `cantidad`, `fecha`, y `toString()` |
| `PilaRetiros` | `vacia()`, `apilar(Retiro)`, `desapilar(): Retiro`, `verCima(): Retiro`, `mostrar(): String` |

## Flujo de trabajo con Git

- Cada integrante trabaja en su propia rama `feature/...` y hace sus propios commits.
- Ramas: `feature/arbol-bst` (Persona 1), `feature/lista-doble` (Persona 2), `feature/cola-pila` (Persona 3), `feature/integracion-menu` (Persona 4).
- Antes de unir, cada quien prueba su estructura con un main temporal.
- Para Persona 2 y Persona 3 lo más fácil es crear su rama desde `feature/integracion-menu` y reemplazar los esqueletos: así su cambio es una modificación del archivo y no hay conflictos al unir.
- Los cambios entran a `main` por pull request.
