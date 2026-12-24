# Práctica 2 - Algoritmos de Búsqueda II: Trabajo Coordinado entre Humanos

> **Material docente en abierto de la Universidad Rey Juan Carlos**
>
> - **Asignatura:** Algoritmos de Búsqueda II - Grado en Inteligencia Artificial (URJC), curso 2026-2027
> - **Autores:** Sergio Cavero Díaz, José Manuel Colmenar Verdugo, Eduardo García Pardo, Javier Yuste Moure
> - **Fecha:** diciembre de 2026
> - **Depósito:** BURJC Digital, https://hdl.handle.net/10115/544177 , y Software Heritage
> - **Licencia:** MIT (véase el fichero `LICENSE`)


Este proyecto resuelve el problema de secuenciación de tótems en cadenas de humanos usando algoritmos de enjambre y evolutivos.

## Pasos para completar la práctica

1. **Completar el método de evaluación**
   - El método `evaluate` se encuentra en la clase `Evaluator` (`src/main/java/es/urjc/grafo/ABII/Model/Evaluator.java`).
   - Este método calcula el makespan (tiempo de finalización del último tótem en el último humano) para una secuencia dada.
   - Es fundamental que este método esté correctamente implementado antes de desarrollar cualquier algoritmo.

2. **Implementar los algoritmos 1 y 2**
Los estudiantes deben implementar los algoritmos necesarios para encontrar soluciones aproximadas al problema propuesto. 
La propuesta algorítmica estará basada en una metodología metaheurística. En particular, el alumno puede escoger entre
las metodologías vistas en clase pertenecientes a los bloques III y IV de la asignatura: algoritmos de enjambre y algoritmos 
evolutivos.

---

**Recomendación:**
- Antes de probar o entregar la práctica, asegúrate de que el método de evaluación funciona correctamente y que los algoritmos generan soluciones factibles y eficientes.
