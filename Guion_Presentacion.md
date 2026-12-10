# Guion de la presentación de InventPro (15 minutos)

Reparto: Ian hace solo la demostración. Jeremy presenta la portada y el problema; Siani, el menú y el flujo del pedido; Camila, los paquetes y el cierre. Las estructuras las explican Jeremy, Siani y Camila.
Los minutos son acumulados desde el inicio.

| Parte | Diapositivas | Quién | Minutos |
|---|---|---|---|
| Introducción | Portada, problema, menú | Jeremy y Siani | 0:00 a 2:00 |
| Exposición del código | Separador, paquetes, estructuras, flujo | Camila, Jeremy, Siani | 2:00 a 6:00 |
| Demostración | Separador, demostración | Ian | 6:00 a 13:30 |
| Cierre | Preguntas | Camila resume, todos responden | 13:30 a 15:00 |

---

## 1. Portada (Jeremy, 0:00 a 0:30)

"Buenas. Somos el grupo 5 de Estructura de Datos. Les presentamos InventPro, un gestor de inventario hecho en Java, con cuadros de diálogo. Lo hicimos Jeremy, Siani, Camila e Ian. Vamos a empezar con una introducción corta, después vemos cómo está organizado el código y terminamos ejecutando el programa."

## 2. El problema (Jeremy, 0:30 a 1:15)

"Una bodega necesita responder tres preguntas. Qué tiene: un catálogo de productos que se busque rápido por código. Qué pasó: cada entrada, salida y retiro tiene que quedar anotado, en orden. Y qué falta: cuando un producto llega a su mínimo, el pedido tiene que generarse solo. Cada pregunta la resolvimos con una estructura de datos distinta."

## 3. El menú (Siani, 1:15 a 2:00)

"El programa tiene un menú con doce opciones, de la a a la l. Se agrupan en productos, movimientos, pedidos y retiros. Todo se hace con cuadros de diálogo de JOptionPane, no usamos Scanner. Si el usuario escribe algo inválido o cancela, el programa lo avisa o vuelve al menú, sin cerrarse."

## 4. Los paquetes (Camila, 2:00 a 3:00)

Antes, en la diapositiva separadora "Exposición del código": "Ahora vemos cómo está organizado el código y cómo funciona."

"El código está en cuatro paquetes. Modelo tiene los datos: Producto, Movimiento, Pedido y Retiro. Estructuras tiene el árbol, la lista doble, la cola y la pila, armadas a mano con nodos, sin arreglos ni colecciones. Lógica tiene el GestorInventario, que une las estructuras, y el Validador. Interfaz tiene el menú. La regla es que el menú nunca toca una estructura directamente: le pide todo al gestor."

## 5. Las cuatro estructuras (3:00 a 5:00)

**Jeremy (3:00 a 3:40):** "El árbol binario de búsqueda guarda el catálogo de productos, ordenado por código. Al buscar o insertar, compara el código con el del nodo actual: si es menor sigue por la izquierda, si es mayor por la derecha. Así descarta una rama en cada paso. No acepta códigos repetidos, y lo recorremos en inorden, preorden y postorden."

**Siani (3:40 a 4:20):** "La lista doble guarda el historial de movimientos. Cada nodo conoce al anterior y al siguiente, así que podemos mostrar el historial desde el primero hasta el último, o al revés. Cada entrada, salida y retiro agrega un movimiento al final."

**Camila (4:20 a 5:00):** "La cola guarda los pedidos pendientes: el primero que se pide es el primero que se atiende. La pila guarda los retiros: el último que se registra es el primero que se consulta."

## 6. El flujo del pedido (Siani, 5:00 a 6:00)

"Esta es la regla que une todo. Cuando una salida o un retiro baja la cantidad, el gestor la compara con el stock mínimo. Si el producto llega al mínimo, genera un pedido y lo mete en la cola. Después, en la opción i, se atiende el pedido del frente: sale de la cola y se suma la mercadería. También pasa si se registra o modifica un producto que ya está en su mínimo. Esto lo van a ver funcionando en la demo."

## 7. Demostración (Ian, 6:00 a 13:30)

En la diapositiva separadora "Demostración": "Pasamos a ejecutar el programa." Dejar NetBeans listo antes de avanzar.

Ian ejecuta `interfaz.Principal` desde NetBeans y explica cada paso mientras lo hace. Datos de prueba: LAP01 Laptop (cantidad 10, mínimo 5), MOU02 Mouse (cantidad 8, mínimo 6), TEC03 Teclado (cantidad 20, mínimo 5).

**Productos (6:00 a 8:00)**
- "Opción a: registro tres productos." Ingresar LAP01, MOU02 y TEC03.
- "Opción g: el árbol en inorden sale ordenado por código, y abajo está el valor total del inventario."
- "Opción b: busco MOU02." "Opción c: modifico un dato, por ejemplo el precio."
- "Pruebo registrar LAP01 otra vez: el árbol rechaza el código repetido."

**Pedido automático (8:00 a 9:30)**
- "Opción e: salida de 2 unidades de MOU02. Queda en 6, que es su mínimo, y el sistema genera el pedido."
- "Opción h: aparece en las alertas de stock mínimo."
- "Opción i: veo el pedido y lo atiendo. La cantidad sube."

**Historial (9:30 a 11:00)**
- "Opción d: registro una entrada de TEC03."
- "Opción f: el historial hacia adelante, del movimiento más antiguo al más nuevo. Ahora hacia atrás."
- "Cada movimiento tiene código, tipo, producto, cantidad, fecha y responsable."

**Retiros (11:00 a 12:00)**
- "Opción j: retiro un producto, con motivo y cantidad."
- "Opción k: la pila muestra primero el último retiro, y arriba aparece el último retiro en la cima."

**Errores y salida (12:00 a 13:30)**
- "Ahora los errores. Una opción que no existe: avisa y vuelve al menú."
- "Un código con minúsculas o espacios: el menú los limpia."
- "Una fecha mal escrita, como 5-3-26: la rechaza y pide el formato dd/mm/aaaa."
- "Cancelar en cualquier cuadro: regresa al menú sin cambiar nada."
- "Opción l: salir."

Los demás miran la pantalla y no hablan durante la demo. Si falla algo en vivo, Ian lo resuelve o dice "lo vemos en las preguntas".

## 8. Cierre (13:30 a 15:00)

**Camila:** "Resumiendo: un árbol para el catálogo, una lista doble para el historial, una cola para los pedidos y una pila para los retiros, todo conectado por el gestor. Cumplimos las reglas: sin Scanner, sin arreglos, con validaciones. Gracias, quedamos atentos a las preguntas."

**Quién responde qué:** Árbol BST, Jeremy. Lista doble, Siani. Cola y pila, Camila. Menú, validaciones e integración, Ian.

---

## Antes de presentar
- Probar la demo completa una vez en NetBeans con estos mismos datos.
- Tener los datos de prueba anotados en un papel.
- Si algo falla en vivo, Cancelar vuelve al menú: sigan con el paso siguiente.
- Ensayar con cronómetro: la demo es el tramo que más se alarga.
- Confirmar con la profesora que `trim`, `toUpperCase` y `toLowerCase` están permitidos.
