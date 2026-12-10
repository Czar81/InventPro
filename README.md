# Sistema Gestor de Inventario - InventPro

**Descripción:** Sistema en Java para controlar productos, entradas, salidas, pedidos pendientes y productos retirados. Usa estructuras de datos implementadas a mano con nodos: un árbol binario de búsqueda para los productos, una lista doble para los movimientos, una cola para los pedidos por stock mínimo y una pila para los retirados. La interacción con el usuario es por cuadros de diálogo (`JOptionPane`).

Curso: SC-304 Estructura de Datos, Universidad Fidélitas. Grupo 5.

## Integrantes

| Persona | Integrante | Parte |
|---|---|---|
| 1 | Jeremy Elizondo Ramos | Árbol BST: `Producto`, `NodoArbol`, `ArbolBST` (opciones a, b, c, g) |
| 2 | Siani Obando Delgado | Lista doble: `Movimiento`, `NodoLista`, `ListaDoble` (opciones d, e, f) |
| 3 | Camila Orozco Barrientos | Cola y pila: `Pedido`, `NodoCola`, `ColaPedidos`, `Retiro`, `NodoPila`, `PilaRetiros` (opciones h, i, j, k) |
| 4 | Ian Zúñiga Alfaro | Integración: `GestorInventario`, `MenuOp`, `Principal`, `Validador` (opción l), README y repositorio |

## Cómo ejecutar

**NetBeans:** abrir la carpeta del repositorio como proyecto y ejecutar (Run). La clase principal es `interfaz.Principal`.

**Consola:**

```
javac -d build/classes src/*/*.java
java -cp build/classes interfaz.Principal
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

Las clases están organizadas en cuatro paquetes dentro de `src/`:

| Paquete | Clases |
|---|---|
| `interfaz` | `Principal` (main), `MenuOp` (menú con JOptionPane) |
| `logica` | `GestorInventario` (conecta las cuatro estructuras), `Validador` |
| `estructuras` | `ArbolBST`, `NodoArbol`, `ListaDoble`, `NodoLista`, `ColaPedidos`, `NodoCola`, `PilaRetiros`, `NodoPila` |
| `modelo` | `Producto`, `Movimiento`, `Pedido`, `Retiro` |

Los nodos de la lista, la cola y la pila (`NodoLista`, `NodoCola`, `NodoPila`) van en `estructuras`, y las clases de datos van en `modelo`.

## Cómo se conectan las estructuras

`GestorInventario` tiene una referencia a cada estructura (`arbol`, `historial`, `pedidos`, `retiros`):

- **Entrada (d):** suma la cantidad al producto en el árbol y guarda un movimiento `ENTRADA` en la lista doble.
- **Salida (e):** valida que no supere la existencia, resta en el árbol y guarda un movimiento `SALIDA` en la lista. Si con esa salida el producto **llega** al stock mínimo, muestra la alerta y **encola un pedido** de reposición (lo necesario para llegar al doble del stock mínimo). Solo se genera el pedido al cruzar el mínimo, para no repetir pedidos del mismo producto en cada salida.
- **Revisar stock mínimo (h):** recorre el árbol y lista los productos con `cantidad <= stockMinimo`.
- **Pedidos (i):** muestra la cola. Si el usuario confirma, atiende el pedido del frente: lo desencola, suma la mercadería al producto en el árbol y lo registra como `ENTRADA` en la lista.
- **Retiro (j):** pide confirmación, resta la cantidad en el árbol y apila el retiro (código, motivo, fecha y cantidad). También revisa el stock mínimo.
- **Ver retirados (k):** muestra la pila desde la cima y el retiro de la cima (`verCima`).
- **Registrar (a) y modificar (c):** si el producto queda en el stock mínimo (por la cantidad inicial o por un nuevo stock mínimo) también se muestra la alerta y se encola un pedido; en ese caso se pide la fecha del pedido.
- **Modificar (c):** cambia nombre, categoría, precio y stock mínimo. La cantidad solo cambia con entradas, salidas, pedidos y retiros, para que todo cambio de existencias quede en el historial.

## Validaciones (`Validador`)

- Código: no vacío, solo letras y números, máximo 10 caracteres (ej: `P001`). Se guarda en mayúsculas, así que `p001` y `P001` son el mismo código. No se permiten códigos duplicados.
- Campos de texto: no pueden quedar vacíos.
- Cantidades: enteros no negativos (entradas, salidas y retiros deben ser mayores que cero).
- Precio: número no negativo, con punto decimal opcional.
- Salidas y retiros: no pueden superar la existencia.
- Fechas: se guardan como `String` con formato `dd/mm/aaaa`.
- Opciones del menú: una letra de la `a` a la `l`, en mayúscula o minúscula.
- Confirmación (escribir `S` o `N`) antes de retirar productos y antes de salir.

## Reglas del proyecto

- **No se usa ningún arreglo ni colección** (`ArrayList`, `Stack`, `Queue`, `Map`, `String[]`, etc.). Todo se hace con nodos propios. La única excepción es la firma obligatoria `main(String[] args)`.
- Solo se usa lo visto en clase: `JOptionPane` para la interacción (sin `Scanner`), `charAt` para recorrer textos (sin `Character`, `split` ni `substring`); se usan `trim`, `toUpperCase` y `toLowerCase` solo para limpiar lo que escribe el usuario y recursividad en el árbol.
- Los recorridos y los métodos `mostrar` devuelven un `String` para mostrarlo en un `JOptionPane`.

## Estructuras y sus operaciones

| Estructura | Nodo | Operaciones |
|---|---|---|
| `ArbolBST` (productos por código) | `NodoArbol` | `insertar`, `buscar`, `modificar`, `existe`, `inorden`, `preorden`, `postorden`, `calcularValorTotal` |
| `ListaDoble` (movimientos) | `NodoLista` | `vacia`, `insertar` (al final), `mostrarAdelante`, `mostrarAtras` |
| `ColaPedidos` (pedidos, FIFO) | `NodoCola` | `vacia`, `encolar`, `desencolar`, `verFrente`, `mostrar` |
| `PilaRetiros` (retirados, LIFO) | `NodoPila` | `vacia`, `apilar`, `desapilar`, `verCima`, `mostrar` |

Cada movimiento guarda código (`M1`, `M2`, ...), tipo, producto (código y nombre), cantidad, fecha y responsable.

## Flujo de trabajo con Git

- Cada integrante trabaja en su propia rama `feature/...` y hace sus propios commits.
- Ramas: `feature/arbol-bst` (Persona 1), `feature/lista-doble` (Persona 2), `feature/cola-pila` (Persona 3), `feature/integracion-menu` (Persona 4).
- Antes de unir, cada quien prueba su estructura con un main temporal.
- Los cambios entran a `main` por pull request.
