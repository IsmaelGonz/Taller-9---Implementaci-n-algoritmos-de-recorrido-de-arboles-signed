# Taller 9 – Implementación de Algoritmos de Recorrido de Árboles

## Docente
Ing. Andrés Roberto Navas Castellanos

## Integrantes

- Mateo Fabián Silva Aguilar

- Ariel Ismael González Astudillo

## Descripción
Este proyecto corresponde al **Taller N.º 9 de la asignatura Estructura de Datos**, cuyo objetivo es implementar y comprender los distintos **algoritmos de recorrido de árboles binarios** en Java.

---
## Objetivos del Taller
- Implementar correctamente los recorridos:
    - Preorden
    - Inorden
    - Postorden
    - Por niveles (BFS)
- Construir un árbol binario a partir de un archivo de texto
- Verificar los recorridos de forma manual y automática
- Utilizar estructuras auxiliares como **colas** para BFS

---

## Requisitos de software
- **Java (OpenJDK)**
- **IntelliJ IDEA Community**
- **Git & GitHub**

---

## Estructura del Proyecto

```
src/
├── arboles/
│ ├── TreeNode.java
│ ├── BinaryTree.java
│ └── Main.java
└── data/
├── arbol_10_nodos.txt
└── otros_archivos.txt
```

---

## Funcionamiento del Programa

### Menú de selección de archivo
Al iniciar el programa, se listan automáticamente los archivos `.txt` disponibles en la carpeta `data` para que el usuario seleccione con cuál trabajar.

### Menú de recorridos
Una vez cargado el archivo, se presenta el siguiente menú:
```
1. Preorden
2. Inorden
3. Postorden
4. Por niveles
5. Cambiar archivo
0. Salir
```

Cada opción ejecuta el recorrido correspondiente y muestra el orden de visita en consola.

---

## Tipos de Recorridos Implementados

- **Preorden (Raíz – Izquierda – Derecha)**
- **Inorden (Izquierda – Raíz – Derecha)**
- **Postorden (Izquierda – Derecha – Raíz)**
- **Por niveles (BFS)**: recorrido capa por capa utilizando una cola

---

## Resultados Esperados
- Código Java funcional y ordenado
- Lectura correcta de archivos externos
- Salida clara en consola con los recorridos
- Comprensión práctica de los algoritmos de recorrido de árboles

---

## Bibliografía
- Cormen, T. H. et al. *Introduction to Algorithms*, MIT Press, 2022.
- Weiss, M. A. *Data Structures and Algorithm Analysis in Java*, Pearson, 2021.
- Oracle. *Java Documentation – Tree Structures*, 2023.

---

## Autores
**Ariel González Astudillo**  
**Mateo Fabián Silva Aguilar**

Carrera de Computación – FEIRNNR  
Universidad Nacional de Loja

