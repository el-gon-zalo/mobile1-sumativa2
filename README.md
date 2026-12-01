SUMATIVA 2

Aplicación Android para una tienda de veterinaria, desarrollada en Kotlin con Jetpack Compose. 

FUNCIONALIDADES

- Registro de cliente con validación de nombre, apellido, RUT, correo, teléfono y clave (ofuscada).
- Catálogo de productos con precio, categoría, stock y etiquetas de promoción.
- Pedido con detalle de la compra, descuentos aplicados y total a pagar.
- Descuentos automáticos: promoción por producto (definida con la anotación @Promocionable), 10% sobre el total al comprar 3 o más productos y 15% por el evento especial de noviembre de 2026.
- Control de stock y límite de 100 productos por pedido.
- Interfaz dinámica: menú desplegable (DropdownMenu) en la barra superior, Snackbar al registrarse, indicador de progreso al agregar productos y animaciones fade in / fade out entre pantallas y al cargar las tarjetas.

ARQUITECTURA MODULAR

El proyecto está dividido en cuatro módulos:

- app: punto de entrada (MainActivity) y manifiesto.
- ui: pantallas Compose, navegación y ViewModel. Contiene los paquetes screen (Navegacion, RegistroScreen, CatalogoScreen, PedidoScreen, BarraSuperior) y viewmodel (TiendaViewModel).
- data: modelos y lógica de negocio. Contiene Cliente, Producto, Pedido, Promocionable, CalculadoraCostos y RepositorioTienda.
- utils: funciones reutilizables. Contiene Validadores, Resultado y ejecutarSeguro (manejo de errores) y extensiones como comoPesos y toIntSeguro.

Dependencias entre módulos: app depende de ui, ui depende de data, y data depende de utils.

TECNOLOGÍAS

- Kotlin y Jetpack Compose (Material 3)
- Navigation Compose (NavHost con rutas y transiciones)
- ViewModel y estado de Compose (mutableStateOf)
- Kotlin Coroutines
- Gradle (Groovy) con estructura multi-módulo


Requisitos: JDK 17, minSdk 26 y compileSdk 35.

FLUJO DE USO

1. Registro: se completan los datos; si son válidos, la app muestra un aviso y pasa al catálogo.
2. Catálogo: se agregan productos al pedido
3. Pedido: se revisa el detalle, los descuentos y el total, y se finaliza la compra.
4. Menú superior: permite moverse entre Registro, Productos y Pedido.
