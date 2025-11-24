# Evaluación Sumativa 2 S5 - DOO I

## Autor del Proyecto
- **Nombre:** Javier Flores Soriano
- **Sección:** 003A
- **Carrera:** Analista Programador Computacional
- **Sede:** Online

---

## Descripción de Proyecto
Este proyecto corresponde a la evaluación sumativa 2 de la S5 del ramo DOO I.
Es un sistema creado en Java Maven que tiene como propósito leer, almacenar, organizar e imprimir datos desde un archivo xlsx.

## Estructura del Proyecto

```plaintext
📁 src/
 ├── 📁 main/
      ├──  📁 java/
            ├──  📁 com.salmonttmvn/
                  ├── ui/          # Clase principal con el método main.
                  ├── model/       # Clase de dominio con Salmones como producto.
                  ├── data/        # Clase encargada de leer y gestionar datos de la fuente de texto.

            ├──  📁 resources/
                  ├── produccion.xlsx/   # Contiene archivo Excel con datos de producción de salmones.

````
### **Model: Salmones**
La clase **Salmones** representa al pez con distintos atributos:
- 'String tipoSalmon' indica su nombre.
- 'int kg' indica disponibilidad del pez en kg.
- 'String criadero' indica centro de cultivo.
- 'String provincia' indica el lugar de origen.

Incluye:
- Encapsulamiento con atributos privados.
- Getters y Setter.
- Validaciones en Setters y Constructor.
- Método toString para correcta impresión.

### **Data: GestorDatos**
Es responsable de:
- Almacenar salmones en una **lista genérica `ArrayList<listaSalmones>`**.
- Registrar nuevos objetos.
- Entregar la lista para impresión o consultas.

Este componente implementa una **relación de composición**:  
El `GestorDatos` *contiene y administra* la colección de salmones.

### **UI: Main**
Permite imprimir datos obtenidos por GestorDatos.

## 🖥 Ejemplo de salida por consola

<img width="1301" height="431" alt="imagen" src="https://github.com/user-attachments/assets/e81bcf6c-da7d-4873-8d5c-a01b314b5af8" />

---

## Importante!
Código del Proyecto se encuentra en **master branch** *no* en main branch

## Instrucciones para clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:
   
```bash
git clone https://github.com/FloresEng/ProductosSalMontt.git
```
2. Abre el proyecto en IntelliJ IDEA.

3. Verifica que los archivos `.txt` estén correctamente ubicados.

4. Ejecuta el archivo `Main.java` desde el paquete `app`.

5. Sigue las instrucciones en consola o en la interfaz gráfica (si corresponde).


---

**Repositorio GitHub:** \[https://github.com/FloresEng/ProductosSalMontt.git]
**Fecha de entrega:** \[12/11/2025]

---
