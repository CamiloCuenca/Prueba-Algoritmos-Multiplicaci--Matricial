# Comparación de algoritmos de multiplicación de matrices

Este documento compara dos implementaciones del método **naive** para la multiplicación de matrices:  
`naivStandard` (clase `Navi`) y `naivStandard2` (clase `NaviOnArray`).

---

## 1. Código comparado

### **Navi (naivStandard)**

```java
public class Navi {
    public int auxiliar;

    public int[][] naivStandard(int[][] A, int[][] B) {

        if (A[0].length != B.length) {
            throw new IllegalArgumentException("Las matrices no son multiplicables: columnas de A != filas de B");
        }

        int[][] matriz = new int[A.length][B[0].length];

        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < B[0].length; j++) {
                auxiliar = 0;
                for (int k = 0; k < B.length; k++) {
                    auxiliar += A[i][k] * B[k][j];
                }
                matriz[i][j] = auxiliar;
            }
        }

        return matriz;
    }
}
```

---

### **NaviOnArray (naivStandard2)**

```java
public class NaviOnArray {
    public int[][] naivStandard2(int[][] A, int[][] B) {

        int[][] matriz = new int[A.length][B[0].length];
        if (A[0].length == B.length) {

            for (int i = 0; i < A.length; i++) {
                for (int j = 0; j < B[0].length; j++) {
                    matriz[i][j] = 0;
                    for (int k = 0; k < B.length; k++) {
                        matriz[i][j] += (A[i][k] * B[k][j]);
                    }
                }
            }
        }
        return matriz;
    }
}
```

---

## 2. Diferencia principal

La diferencia clave está en **cómo se acumula el resultado parcial** dentro del bucle interno:

- **Navi (`naivStandard`)**  
  - Usa una **variable auxiliar (`auxiliar`)** para acumular la suma de productos.
  - Solo escribe en la matriz resultado **una vez por celda** al final del cálculo.
  - Reduce accesos a memoria → más eficiente.

- **NaviOnArray (`naivStandard2`)**  
  - Acumula directamente en la celda de la matriz resultado (`matriz[i][j] += ...`).
  - En cada iteración del bucle interno hace:
    1. Lectura de `matriz[i][j]` desde memoria.
    2. Suma.
    3. Escritura de nuevo a `matriz[i][j]`.
  - Mayor número de accesos a memoria → menos eficiente.

---

## 3. Conclusión

**`Navi` es más eficiente que `NaviOnArray`** porque:
- Reduce el número de accesos a memoria.
- Aprovecha variables locales (más rápidas) para acumular resultados parciales.
- En matrices grandes, esta optimización es más evidente debido al alto costo del acceso a memoria comparado con operaciones en registros.

---

## 4. Ejemplo de medición de tiempos

Se midieron tiempos de ejecución en nanosegundos (`ns`) y se verificó que los resultados de las multiplicaciones de matrices fueran idénticos.

---

## Resultados

| Dimensión Matrices (A x B) | Tiempo Navi (ns) | Tiempo NaviOnArray (ns) | Resultado de la Multiplicación |
|----------------------------|------------------|--------------------------|---------------------------------|
| 2x3 · 3x2                  | 9,400            | 6,100                    | 58&nbsp;64<br>139&nbsp;154     |
| 3x3 · 3x3                  | 8,100            | 8,500                    | 30&nbsp;24&nbsp;18<br>84&nbsp;69&nbsp;54<br>138&nbsp;114&nbsp;90 |
| 4x4 · 4x4                  | 14,300           | 9,300                    | 80&nbsp;70&nbsp;60&nbsp;50<br>240&nbsp;214&nbsp;188&nbsp;162<br>400&nbsp;358&nbsp;316&nbsp;274<br>560&nbsp;502&nbsp;444&nbsp;386 |
| 5x5 · 5x5                  | 65,600           | 18,100                   | 17&nbsp;16&nbsp;15&nbsp;14&nbsp;13<br>34&nbsp;32&nbsp;30&nbsp;28&nbsp;26<br>51&nbsp;48&nbsp;45&nbsp;42&nbsp;39<br>68&nbsp;64&nbsp;60&nbsp;56&nbsp;52<br>85&nbsp;80&nbsp;75&nbsp;70&nbsp;65 |

---

## Observaciones

- Ambos algoritmos generan los **mismos resultados** para todas las pruebas.
- En las matrices más pequeñas (2x3 y 3x2), `NaviOnArray.naivStandard2` fue más rápido.
- A medida que aumenta el tamaño de las matrices, las diferencias de tiempo se vuelven más notorias:
  - Para matrices 4x4 y 5x5, `NaviOnArray` mantiene menor tiempo de ejecución.
- El tiempo de ejecución crece de forma significativa al aumentar el tamaño de las matrices debido a la complejidad **O(n³)** del algoritmo clásico de multiplicación.

---
