# Proyecto JDBC con MySQL y Derby

---

## Descripción
Este proyecto implementa una aplicación Java que gestiona clientes, productos y facturación utilizando **DAOs**.  
El sistema es compatible con **MySQL** y **Apache Derby**, permitiendo alternar entre motores de base de datos mediante una configuración centralizada.

---

## Características
- Conexión a múltiples bases de datos mediante *ConnectionFactory* (patrón Singleton).  
- Creación de DAOs con **DAOFactory** (patrón Factory).  
- Carga inicial de datos desde archivos **CSV**.  
- Consultas como:
  - Producto con mayor recaudación.  
  - Clientes ordenados por facturación.  

---

## Tecnologías utilizadas
- Java 21  
- JDBC  
- MySQL  
- Apache Derby  
- Maven  

---

## Estructura del proyecto

```
src/ main/ java
 ┣ AppMySQL.java    → Punto de entrada MySQL
 ┣ AppDerby.java    → Punto de entrada Derby
 ┣ daos             → Interfaces DAO y DAOFactory
 ┃ ┗ MySQL          → Implementaciones DAO MySQL
 ┃ ┗ Derby          → Implementaciones DAO Derby
 ┣ model            → Entidades
 ┣ service          → ConnectionFactory
   ┗ loaderCSV      → Loaders

src/ main/ resources
 ┣ clientes.csv
 ┣ productos.csv
 ┣ facturas.csv
 ┣ facturas-productos.csv
```

---

## Configuración y ejecución
1. Clonar el repositorio:
   ```
   git clone https://github.com/Melanie-SanRoman/arqui_web_tp1_grupo2.git
   ```
   
2. Configurar la base de datos:
  - Crear la base de datos tpIntegrador1 en MySQL (Derby se crea automaticamente).
  - Ajustar credenciales en ConnectionFactory.java si es necesario.

3. Compilar y ejecutar:
    ```
    javac -d bin src/**/*.java
    java -cp bin App
    ```

---

## Documentacion
La documentación del código está generada con Javadoc.
Podés generarla con:
    ```
    javadoc -d docs -sourcepath src src/**/*.java
    ```
Luego abrir `docs/index.html` en el navegador.

---

## Colaboradores
> * Langenheim, Geronimo V.
> * Lopez, Micaela N.
> * San Roman, Emanuel.
> * San Roman, Melanie.
