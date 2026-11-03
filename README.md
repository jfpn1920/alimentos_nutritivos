<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=260&section=header&text=Alimentos%20nutritivos&desc=Bienvenidos%20usuarios%20a%20mi%20proyecto&fontSize=43&fontColor=ffffff&descSize=18&fontAlignY=38&descAlignY=58&animation=fadeIn"/>

<p align="justify">Este proyecto, llamado <b>Alimentos Nutritivos</b>, fue desarrollado en <b>Java</b> como un ejercicio práctico para fortalecer la lógica de programación mediante la creación de un sistema de gestión de alimentos desde la consola. El programa cuenta con un menú principal de seis opciones que permite <b>registrar, editar, listar, buscar y eliminar alimentos</b>, además de finalizar la ejecución del sistema. Cada alimento almacena información como el nombre, el tipo, la cantidad en gramos, las calorías, las proteínas, los carbohidratos y las grasas, utilizando siete arreglos paralelos con una capacidad de <b>10 posiciones cada uno</b>. Durante su desarrollo se aplicaron conceptos fundamentales de programación, como variables, arreglos, estructuras condicionales, ciclos repetitivos y estructuras de selección, además de procesos para buscar, modificar, eliminar y organizar registros. Este proyecto permite poner en práctica los conocimientos adquiridos en Java y sirve como base para desarrollar sistemas de gestión más avanzados utilizando otros lenguajes y tecnologías.</p>

<h2 align="center">⚙️ Funcionamiento del menú principal</h2>

### ➕ Registrar alimento

<p align="justify">La opción <b>1) registrar alimento</b> permite almacenar un nuevo alimento en el sistema. Primero, el programa calcula el identificador del registro mediante la variable <b>id</b>, utilizando la operación <b>total + 1</b>. Después, solicita el <b>nombre, tipo, cantidad en gramos, calorías, proteínas, carbohidratos y grasas</b> del alimento. Estos datos se almacenan en la posición correspondiente de sus respectivos arreglos: <b>nombres, tipos, cantidades, calorias, proteinas, carbohidratos y grasas</b>. Finalmente, muestra el mensaje <b>"Alimento registrado correctamente."</b> e incrementa la variable <b>total</b> en uno para actualizar la cantidad de alimentos registrados. Los arreglos tienen una capacidad de 10 posiciones, pero el programa no incluye una comprobación para impedir registros que superen esa capacidad.</p>

### ✏️ Editar alimento

<p align="justify">La opción <b>2) editar alimento</b> permite modificar la información de un alimento registrado. Primero, el programa comprueba si existen alimentos almacenados mediante la condición <b>total == 0</b>. Si no hay registros, muestra el mensaje <b>"No existen alimentos registrados."</b>. En caso contrario, presenta una lista con el ID, nombre, tipo, cantidad, calorías, proteínas, carbohidratos y grasas de cada alimento. Después, solicita el ID del alimento que se desea editar y comprueba que esté dentro del rango permitido mediante la condición <b>idBuscar &gt;= 1 &amp;&amp; idBuscar &lt;= total</b>. Si la selección es válida, calcula la posición correspondiente mediante <b>posicion = idBuscar - 1</b> y solicita los nuevos datos del alimento. Estos valores actualizan directamente los siete arreglos correspondientes. Finalmente, muestra el mensaje <b>"Alimento actualizado correctamente."</b>. Si el ID introducido no corresponde a un alimento registrado, presenta el mensaje <b>"ID no encontrada."</b>.</p>

### 📋 Listar alimentos

<p align="justify">La opción <b>3) listar alimentos</b> permite visualizar todos los alimentos registrados actualmente en el sistema. Antes de mostrar la información, el programa comprueba si la variable <b>total</b> es igual a cero. Si no existen registros, presenta el mensaje <b>"No existen alimentos registrados."</b>. Si hay alimentos disponibles, utiliza un ciclo <b>for</b> para recorrer los arreglos desde la primera posición hasta el número total de alimentos registrados. Durante el recorrido, muestra el ID, el nombre, el tipo, la cantidad en gramos, las calorías, las proteínas, los carbohidratos y las grasas de cada alimento. Esta función facilita consultar los registros existentes sin necesidad de buscar cada alimento individualmente.</p>

### 🔎 Buscar alimento

<p align="justify">La opción <b>4) buscar alimento</b> permite localizar un alimento mediante su ID. Primero, el programa comprueba si existen alimentos registrados utilizando la condición <b>total == 0</b>. Si no hay registros, muestra el mensaje <b>"No existen alimentos registrados."</b>. En caso contrario, solicita el ID del alimento que se desea buscar y verifica que se encuentre dentro del rango permitido mediante la condición <b>idBusqueda &gt;= 1 &amp;&amp; idBusqueda &lt;= total</b>. Si el ID es válido, calcula la posición correspondiente con <b>posicion = idBusqueda - 1</b> y muestra la información completa del alimento encontrado: <b>nombre, tipo, cantidad, calorías, proteínas, carbohidratos y grasas</b>. Si el ID introducido no corresponde a un registro existente, presenta el mensaje <b>"ID no encontrada."</b>. La búsqueda se realiza mediante el identificador del alimento y no mediante su nombre.</p>

### 🗑️ Eliminar alimento

<p align="justify">La opción <b>5) eliminar alimento</b> permite eliminar un alimento registrado mediante su ID. Antes de comenzar, el programa comprueba si existen alimentos almacenados. Si no hay registros, muestra el mensaje <b>"No existen alimentos registrados."</b>. Si existen alimentos disponibles, presenta una lista con los datos de cada registro. Después, solicita el ID del alimento que se desea eliminar y comprueba que esté dentro del rango permitido mediante la condición <b>idEliminar &gt;= 1 &amp;&amp; idEliminar &lt;= total</b>. Si el alimento existe, calcula su posición mediante <b>posicion = idEliminar - 1</b> y utiliza un ciclo <b>for</b> para desplazar una posición hacia la izquierda los datos de los alimentos posteriores en los siete arreglos: <b>nombres, tipos, cantidades, calorias, proteinas, carbohidratos y grasas</b>. Posteriormente, disminuye la variable <b>total</b> en uno y muestra el mensaje <b>"Alimento eliminado correctamente."</b>. El programa no limpia explícitamente la última posición después del desplazamiento, sino que únicamente actualiza el contador de registros.</p>

### 🚪 Salir del menú principal

<p align="justify">La opción <b>6) salir</b> permite finalizar la ejecución del programa y muestra el mensaje <b>"Gracias por utilizar Alimentos Nutritivos."</b>. El menú principal se encuentra dentro de una estructura repetitiva <b>do-while</b>, que mantiene el programa en funcionamiento mientras la opción seleccionada sea diferente de <b>6</b>. Cuando el usuario selecciona esta opción, el ciclo termina y posteriormente se ejecuta la instrucción <b>entrada.close()</b>, que cierra el objeto Scanner utilizado para recibir los datos ingresados por teclado.</p>

<h2 align="center">🧠 Temas aplicados en el proyecto</h2>

### 📦 Variables

<p align="justify">En este proyecto se utilizan variables para almacenar la opción seleccionada en el menú, controlar la cantidad de alimentos registrados, recorrer los arreglos, generar los identificadores y seleccionar las posiciones de los alimentos que se desean editar, buscar o eliminar. Cada variable cumple una función específica dentro de las operaciones de gestión de alimentos.</p>

🔢 **Opcion:** Almacena la opción seleccionada por el usuario en el menú principal.

📊 **Total:** Controla la cantidad actual de alimentos registrados.

🆔 **Id:** Genera el identificador del nuevo alimento utilizando el total de registros más uno.

🔄 **I:** Funciona como contador en los ciclos `for` y permite recorrer los arreglos.

✏️ **IdBuscar:** Almacena el identificador del alimento que se desea editar.

🔎 **IdBusqueda:** Almacena el identificador del alimento que se desea buscar.

🗑️ **IdEliminar:** Almacena el identificador del alimento que se desea eliminar.

📍 **Posicion:** Calcula la posición del alimento dentro de los arreglos a partir de su ID.

### 🗃️ Arreglos

<p align="justify">En este proyecto se utilizan siete arreglos paralelos para almacenar la información nutricional de cada alimento. Cada arreglo tiene una capacidad de <b>10 posiciones</b> y utiliza el mismo índice para representar los datos correspondientes a un mismo registro. Por ejemplo, la información de un alimento almacenado en la posición <b>0</b> se encuentra distribuida entre <b>nombres[0], tipos[0], cantidades[0], calorias[0], proteinas[0], carbohidratos[0] y grasas[0]</b>. Esta organización permite recorrer, buscar, modificar, mostrar y eliminar los alimentos de manera ordenada.</p>

📝 **Nombres[10]:** Almacena los nombres de los alimentos registrados.

🏷️ **Tipos[10]:** Almacena los tipos de alimentos.

⚖️ **Cantidades[10]:** Almacena las cantidades de los alimentos en gramos.

🔥 **Calorias[10]:** Almacena las calorías de cada alimento en kcal.

💪 **Proteinas[10]:** Almacena las cantidades de proteínas en gramos.

🍞 **Carbohidratos[10]:** Almacena las cantidades de carbohidratos en gramos.

🥑 **Grasas[10]:** Almacena las cantidades de grasas en gramos.

### 🔀 Estructuras condicionales

<p align="justify">En este proyecto se utilizan las estructuras <b>if</b> y <b>else</b> para comprobar si existen alimentos registrados antes de realizar determinadas operaciones y verificar que el ID seleccionado corresponda a un alimento almacenado. Estas condiciones permiten controlar el flujo del programa según la cantidad de registros disponibles y la validez del identificador introducido por el usuario. También se utiliza la estructura <b>default</b> del <b>switch</b> para mostrar un mensaje cuando se introduce una opción que no corresponde a ninguna de las disponibles en el menú.</p>

### 🔄 Estructuras repetitivas

<p align="justify">En este proyecto se utilizan los ciclos <b>do-while</b> y <b>for</b>. El ciclo <b>do-while</b> mantiene activo el menú principal y permite ejecutar diferentes operaciones hasta que el usuario selecciona la opción de salida. Por otro lado, los ciclos <b>for</b> permiten recorrer los arreglos para mostrar los alimentos registrados y presentar sus datos durante las operaciones de edición y eliminación. También se utilizan para desplazar los registros posteriores una posición hacia la izquierda cuando se elimina un alimento.</p>

### 🎯 Estructura switch

<p align="justify">El programa utiliza la estructura <b>switch</b> para evaluar el valor almacenado en la variable <b>opcion</b> y ejecutar el bloque de instrucciones correspondiente. Cada caso representa una operación específica del sistema: <b>registrar, editar, listar, buscar, eliminar o salir</b>. También se utiliza el bloque <b>default</b> para mostrar el mensaje <b>"Opcion no valida."</b> cuando el usuario introduce un número que no coincide con las opciones definidas en el menú.</p>

### 🔢 Dimensionamiento de arreglos

<p align="justify">El programa utiliza la creación de arreglos en Java mediante la instrucción <b>new</b> para establecer la capacidad de los espacios destinados a almacenar la información de los alimentos. Se definieron <b>siete arreglos de 10 posiciones cada uno</b>, utilizando los tipos de datos <b>String</b> para los nombres y tipos de alimentos, y <b>double</b> para las cantidades, calorías, proteínas, carbohidratos y grasas. La cantidad de posiciones ocupadas se controla mediante la variable <b>total</b>, que permite identificar cuántos alimentos se encuentran registrados durante la ejecución.</p>

### 🔄 Reorganización de registros

<p align="justify">Cuando se selecciona un alimento para eliminarlo, el programa utiliza un ciclo <b>for</b> que comienza en la posición seleccionada y continúa mientras <b>i &lt; total - 1</b>. En cada repetición, los datos de la posición siguiente se copian sobre la posición actual en los siete arreglos: <b>nombres, tipos, cantidades, calorias, proteinas, carbohidratos y grasas</b>. Después de completar el desplazamiento, la variable <b>total</b> disminuye en uno. De esta manera, los alimentos posteriores ocupan las posiciones anteriores y se mantiene organizado el conjunto de registros activos. La última posición no se limpia explícitamente, ya que el programa únicamente disminuye el contador de alimentos registrados.</p>

<h2 align="center">¿Cómo se implementaron las operaciones CRUD en el proyecto?</h2>

<p align="justify">Las operaciones <b>CRUD</b> se implementaron mediante las opciones del menú principal, permitiendo administrar la información nutricional de los alimentos registrados. La operación <b>crear</b> corresponde a <b>registrar alimento</b>, donde se introducen los datos de un nuevo alimento; <b>leer</b> se realiza mediante las opciones <b>listar alimentos y buscar alimento</b>, que permiten consultar los registros existentes; <b>actualizar</b> corresponde a <b>editar alimento</b>, donde se modifican los datos de un alimento registrado; y <b>eliminar</b> se realiza mediante la opción <b>eliminar alimento</b>, que permite retirar un registro y reorganizar los arreglos. Estas operaciones utilizan variables, arreglos, condicionales y ciclos para gestionar la información almacenada temporalmente durante la ejecución del programa.</p>

<h2 align="center">Diagrama de flujo del proyecto</h2>

<img src="./alimentos_nutritivos.png" alt="diagrama de flujo de alimentos nutritivos" width="100%">

<h2 align="center">🛡️ Validaciones del programa</h2>

### 📭 No existen alimentos registrados

<p align="justify">Esta validación se utiliza en las opciones de <b>editar, listar, buscar y eliminar alimentos</b>. El programa comprueba si la variable <b>total</b> es igual a <b>0</b> y, si no existen alimentos registrados, muestra el mensaje <b>"No existen alimentos registrados."</b>. Esta comprobación evita continuar con las operaciones que necesitan información almacenada cuando el sistema se encuentra vacío.</p>

### 🔢 Selección de alimentos

<p align="justify">El programa utiliza las variables <b>idBuscar, idBusqueda e idEliminar</b> para identificar el alimento que se desea editar, buscar o eliminar. Antes de realizar estas operaciones, comprueba que el identificador introducido sea mayor o igual a <b>1</b> y menor o igual al valor de <b>total</b>. Si la selección está fuera de ese rango, muestra el mensaje <b>"ID no encontrada."</b>. Esta validación evita modificar, buscar o eliminar posiciones que no corresponden a alimentos registrados.</p>

### ⚠️ Capacidad de los arreglos

<p align="justify">Los siete arreglos utilizados en el programa tienen una capacidad de <b>10 posiciones</b>. Sin embargo, el código no incluye una condición que compruebe si existe espacio disponible antes de registrar un nuevo alimento. Por esta razón, si se intenta registrar un alimento cuando ya se han ocupado las 10 posiciones, el programa puede generar una excepción al intentar acceder a una posición fuera de los límites del arreglo.</p>

### ❌ Opción inválida

<p align="justify">La estructura <b>switch</b> incluye el bloque <b>default</b>, que muestra el mensaje <b>"Opcion no valida."</b> cuando el usuario introduce un número que no corresponde a ninguna de las opciones definidas en el menú principal. De esta manera, el programa informa cuando se selecciona una opción que no está disponible.</p>

<h2 align="center">🎯 Objetivo del proyecto</h2>

<p align="justify">El objetivo principal de este proyecto es fortalecer la <b>lógica de programación</b> mediante el desarrollo de un sistema de gestión de alimentos nutritivos en <b>Java</b>. A través de su construcción se busca aplicar los conocimientos adquiridos sobre variables, arreglos, estructuras condicionales, ciclos repetitivos y estructuras de selección, integrándolos para resolver un problema de manera organizada. Además, el proyecto permite comprender cómo registrar, consultar, modificar y eliminar información nutricional mediante una aplicación de consola, estableciendo una base para desarrollar sistemas de gestión más completos con otros lenguajes y tecnologías.</p>

<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=110&section=footer&text=%C2%A9%202026%20%7C%20L%C3%B3gica%20de%20programaci%C3%B3n%20hecha%20en%20Java%20%7C%20alimentos%20nutritivos&fontSize=14&fontColor=FFFFFF&fontAlignY=87.5"/>