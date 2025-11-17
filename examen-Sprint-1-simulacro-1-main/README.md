# 📚 Repositori de pràctica — Sprint 1

Benvingut! Aquest repositori conté un **model d’examen** juntament amb una possible implementació correcta (el “solucionari”).

L’objectiu és que puguis **avaluar** els conceptes apresos durant l’Sprint 1 mitjançant la metodologia **TDD (Test‑Driven Development)**.

Els fitxers `InventoryManagerTest` i `ProductTest` formen part de l’enunciat de l’examen, juntament amb les **històries d’usuari** que trobaràs més avall ⬇️.

Els tests **no** s’han de modificar; el teu repte és fer que tots els tests passin ✅.


---

## 🚀 Com fer-lo servir (simulacre d’examen)

1. **Crea un projecte Java des de zero** a la IDE que prefereixis, utilitzant **Maven** o **Gradle**.


2. **Programa un temporitzador d’1 hora**.
    - T’ajudarà a registrar el temps invertit i a simular la pressió real de l’examen.


3. **Copia‑enganxa** manualment el contingut dels fitxers `PetParentTest` i `PetTest` des d’aquest repositori cap al teu projecte.


4. Implementa el codi necessari fins que **tots els tests passin**.


5. Quan s’acabi el temps, **compara** la teva solució amb el solucionari inclòs aquí i pren notes dels punts de millora.



**Bona sort i molts ànims! 🍀**

---

# 📝 Prova Tècnica Java — Clínica veterinària
Durada estimada: 40 minuts

---

## 🎯 Context
Una clínica veterinària vol gestionar el registre de les mascotes ateses, indicant si estan vacunades o no. Cada mascota està associada a una persona responsable.

### 👤 Històries d’Usuari

> **Història 1 - Com a veterinari, vull registrar les dades de cada mascota (nom, data de naixement i responsable), per tenir un control del cens d’animals.**

---
> **Història 2 – Com a veterinari, vull registrar les dades del responsable de cada mascota (nom, telèfon i DNI), per contactar en cas necessari.**

---
> **Història 3 – Com a veterinari, vull saber si una mascota està vacunada o no, per controlar el seu estat sanitari.**

---
> **Història 4 – Com a veterinari, vull evitar vacunar mascotes per sota de la seva edat recomanada, per complir la normativa sanitària.**
> - Els gos menors de 40 dies no es poden vacunar.
> - Els gats menors de 50 dies no es poden vacunar.
---
> **Història 5 - Com a veterinari, vull poder registrar comportaments específics segons l’espècie de la mascota, per oferir serveis adaptats:**
> - Algunes mascotes poden participar en sessions d’entrenament. Exemple: els gossos.
> - Es mostrarà per consola un missatge amb el nom de l'animal i el tipus d'entrenament. Exemple:
"Cosmos is training Jumps".

---

### ✅ Criteris d’acceptació generals
- [ ] He de poder registrar i consultar si una mascota està vacunada.
- [ ] He de poder evitar vacunar mascotes menors de 40 dies.
- [ ] He de poder associar cada mascota a una persona responsable.
- [ ] He de poder executar comportaments específics segons l’espècie mitjançant interfícies.