# problemes de proves unitàries

solucions dels problemes de proves unitàries d'enginyeria del programari, en java amb junit. cada problema té el seu package, amb el codi a `src/main/java` i les proves a `src/test/java`.

1. dictionary: `dictionary`
2. merger: `merger`
3. receipt bàsic: `receipt`
4. task scheduling: `tasks`
5. receipt searchable: `searchablereceipt`
6. forest-fire: `forestfire`
7. apocalipsi: `apocalypse`
8. receipt printable: `printablereceipt`

al problema 1 es pregunta quina altra excepció convindria definir. en faria una per quan s'afegeix a una paraula una definició que ja té, per exemple `AlreadyDefinedException`.

per executar les proves cal java 21 i maven:

```
mvn test
```
