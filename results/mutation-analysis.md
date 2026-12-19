# Lab 16 — Mutation testing analysis

| Үзүүлэлт | Starter | Final |
|---|---:|---:|
| JUnit tests | 8 | 41 |
| Generated mutants | 31 | 31 |
| Killed mutants | 23 | 31 |
| Survived mutants | 8 | 0 |
| Line coverage | 100% | 100% |
| Mutation score | 74% | 100% |
| Test strength | 74% | 100% |

## Дүгнэлт

Анхны 8 тестийн line coverage 100% байсан боловч
mutation score 74% байсан бөгөөд 8 mutant амьд үлдсэн.

EP болон BVA аргад тулгуурласан 33 шинэ тест нэмсэн.
Спецификацийн гурван бодит алдааг зассан.
Эцсийн 41 тест бүгд амжилттай ажилласан.
PIT-ийн үүсгэсэн 31 mutant бүгд устсан.
Mutation score 74%-аас 100% болж өссөн.

Кодын хамралт өндөр байх нь дангаараа тестийн
чанарыг баталгаажуулахгүй болохыг харуулсан.
100% mutation score нь бүх боломжит алдаагүй
гэдгийг батлахгүй.

## Evidence

- results/pit-start.txt
- results/pit-green.txt
- results/jacoco-green.csv
- results/mvn-verify-red.txt
- results/mvn-verify-green.txt
