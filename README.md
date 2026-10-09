# Interprete

***Intrprete de un lenguaje de programacion simple implementado en Java con Maven. El proyecto analiza y ejecuta programas escritos con sintaxis en español.***
### Proyecto compilado
![imagen de mi proyecto ya compilado](readMeIMG/img1.png "imagen de mi proyecto ya compilado")

### Proyecto otro ejercicio
![imagen de mi proyecto ya compilado](readMeIMG/img2.png "imagen de mi proyecto ya compilado")

***gran parte de este proyecto fue creado a mano junto al ingeniero quien nos explico todas las funciones que debia tener y como el codigo en espanol debia reaccionar al momento de compilarse, esta materia fue bastante complicada en ese aspecto, tabien se vio algunos diagramas de flujo bastan raros de como es que un lenguaje de programacion logra entender las funciones variables o una simple coma o un parentesis o un mayorQue o que pueda reconocer los simbolos de aritmetica basica***

## Estructura del proyecto

```
Interprete/
├── pom.xml                          # Configuracion de Maven (Java 23)
├── src/main/java/micompilador/
│   ├── Main.java                    # Punto de entrada
│   ├── Interprete.java              # Interprete principal (sintaxis y ejecución)
│   ├── Analex.java                  # Analizador léxico (scanner)
│   ├── Multilinea.java              # Manejador de archivo como matriz de caracteres
│   ├── Token.java                   # Representación de un token
│   ├── IdentificadoresToken.java    # Enumeración de tipos de token
│   ├── TablaSimbolos.java           # Tabla de símbolos (variables)
│   ├── TipoID.java                  # Entrada individual en la tabla de símbolos
│   ├── TablaPrivada.java            # Tabla de palabras reservadas
│   └── RegistroPR.java              # Registro de palabra reservada
└── target/                          # Compilados
```

## Descripción de archivos

### `Main.java`
Punto de entrada de la aplicación. Crea una instancia de `Interprete` e inicia la ejecución llamando a `programa()`.

### `Interprete.java`
Nucleo del interprete. Implementa el analisis sintactico y la ejecucion mediante un **recorrido recursivo descendente** sobre la secuencia de tokens. Incluye:

- **`programa()`** — bucle principal que consume sentencias hasta agotar el archivo
- **`sentencia()`** — despacha segun el token actual a la rutina correspondiente
- **`asignacion()`** — `ID := Expr`
- **`lectura()`** — `ENTRADA(ID)` (entrada por `JOptionPane`)
- **`impresion()`** — `IMPRIMIR(expr, literal, ...)` (salida por consola)
- **`condicional()`** — `SI condicion sentencia`
- **`mientras()`** — `MIENTRAS condicion ... FINM`
- **`expr()` / `expr1()` / `operando()` / `operador()`** — evaluación de expresiones aritméticas
- **`condicion()`** — evaluacion de operadores relacionales (`>`, `<`, `>=`, `<=`, `=`)
- Métodos `saltar*()` — permiten saltar sentencias cuando la condicion de un `SI` es falsa

### `Analex.java`
Analizador lexico (scanner). Lee el archivo fuente caracter por caracter mediante un **automata finito determinista** y produce tokens. Reconoce:

- Identificadores y palabras reservadas
- Números enteros y reales
- Literales entre comillas dobles
- Operadores aritmeticos (`+`, `-`, `*`, `/`)
- Operadores relacionales (`>`, `<`, `>=`, `<=`, `=`)
- Parentesis, coma, asignación (`:=`), dos puntos
- Espacios y saltos de lnea (ignorados)
- Final de archivo (`FIN`) y errores léxicos (`ERROR`)

Mantiene una tabla de símbolos (`TS`) para variables y una tabla privada (`TP`) para palabras reservadas.

### `Multilinea.java`
Abstracción del archivo fuente como una matriz bidimensional de caracteres (filas × columnas). Permite:

- Cargar un archivo de texto línea por linea
- Navegar con un "cabezal" de lectura (fila/columna actual)
- Obtener el caracter actual (`cc()`) y avanzar (`avanzar()`)
- Posicionar el cabezal en una coordenada específica (`Posicionar()`)
- Consultar cantidad de filas y caracteres por fila

### `Token.java`
Representa un token con tres campos:
- **`tokenID`** — tipo de token (`IdentificadoresToken`)
- **`atr`** — valor asociado (para números es el valor numerico; para identificadores es la posición en la tabla de símbolos)
- **`lexema`** — cadena de texto original (para literales)

### `IdentificadoresToken.java`
Enumeración con todos los tipos de token del lenguaje:

| Token      | Significado                                      |
|------------|--------------------------------------------------|
| `ID`       | Identificador (variable)                         |
| `NUM`      | Número                                           |
| `ENTRADA`  | Palabra reservada `ENTRADA`                      |
| `IMPRIMIR` | Palabra reservada `IMPRIMIR`                     |
| `PA`, `PC` | Paréntesis abierto/cerrado                       |
| `SI`       | Palabra reservada `SI`                           |
| `MIENTRAS` | Palabra reservada `MIENTRAS`                     |
| `FINM`     | Fin de bucle `MIENTRAS`                          |
| `SUMA`, `RESTA`, `POR`, `DIV` | Operadores aritméticos        |
| `MAYOR`, `MENOR`, `MAYORI`, `MENORI` | Operadores relacionales|
| `IGUAL`    | Operador `=`                                     |
| `ASIGNACION` | Operador `:=`                                  |
| `LITERAL`  | Cadena entre comillas                            |
| `COMA`     | Coma `,`                                         |
| `FIN`      | Fin de archivo                                   |
| `ERROR`    | Error léxico                                     |
| `NADA`     | Token vacío por defecto                          |

### `TablaSimbolos.java`
Tabla de símbolos que almacena las variables del programa. Cada variable se guarda como un `TipoID` con su nombre y valor numerico. Permite instalar nuevas variables, buscar por nombre, y obtener/modificar su valor por posicion.

### `TipoID.java`
Estructura de datos simple con dos campos: `nombre` (String) y `valor` (double).

### `TablaPrivada.java`
Contiene las palabras reservadas del lenguaje: `ENTRADA`, `IMPRIMIR`, `SI`, `MIENTRAS`, `FINM`. Permite verificar si una cadena corresponde a una palabra reservada y obtener su token asociado.

## Compilación y ejecución
> ejecutar `Main.java` desde el IDE
