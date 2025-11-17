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
   

3. **Copia‑enganxa** manualment el contingut dels fitxers `InventoryManagerTest` i `ProductTest` des d’aquest repositori cap al teu projecte.


4. Implementa el codi necessari fins que **tots els tests passin**.


5. Quan s’acabi el temps, **compara** la teva solució amb el solucionari inclòs aquí i pren notes dels punts de millora.



**Bona sort i molts ànims! 🍀**

---

# 📝 Prova Tècnica Java — Inventari de Fruitas
Durada estimada: 40 minuts

---

## 🎯 Context
Estàs desenvolupant un sistema per gestionar l’inventari d’una botiga de fruita. Has d’implementar les classes necessàries perquè les següents **històries d’usuari** es compleixin i els tests proporcionats passin correctament.

### 👤 Històries d’Usuari

> **Història 1 - Com a responsable d’inventari, vull poder registrar productes peribles i no peribles.**
- Un producte té un nom, un preu i una quantitat en estoc.
- ELs productes peribles tenen una data de caducitat.
- Ha d’existir una manera de saber si un producte perible està caducat.


---
> **Història 2 – Com a responsable d’inventari, vull poder consultar productes pel seu nom.**
- He de poder cercar un producte pel nom, sense importar majúscules/minúscules.
- Si el producte no existeix, el sistema ha de llençar un error específic.
---
> **Història 3 – Com a responsable d’inventari, vull identificar productes amb poc estoc.**
- He de poder obtenir una llista de tots els productes amb una quantitat inferior a un llindar configurable.
---
> **Història 4 – Com a responsable d’inventari, vull conèixer el valor total de l’inventari.**
- He de poder obtenir la suma de (preu × quantitat) de tots els productes emmagatzemats.
---
> **Història 5 - Com a responsable d’inventari, vull poder aplicar descomptes personalitzats als productes.**
- He de poder obtenir el preu final del producte.
- He de poder mostrar un missatge amb el motiu del descompte realitzat.
- Si el producte és perible, el descompte aplicat ha d’incloure un 2% extra automàticament.


