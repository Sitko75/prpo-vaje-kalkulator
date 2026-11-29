# prpo-vaje-kalkulator

Preprost Quarkus kalkulator s tremi storitvami: `Racunalo`, `Sestevalnik` in `Mnozilnik`.

## Zagon

```
mvn quarkus:dev
```

## Uporaba

```
GET http://localhost:8080/api/v1/kalkulator/sestej?a=2&b=3   -> 5.0
GET http://localhost:8080/api/v1/kalkulator/zmnozi?a=2&b=3   -> 6.0
```
