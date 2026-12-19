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

## PR #2 — Mutation testing

| Үзүүлэлт | Before | After |
|---|---:|---:|
| Generated mutants | 31 | 31 |
| Killed mutants | 31 | 31 |
| Survived mutants | 0 | 0 |
| Mutation score | 100% | 100% |
| Test strength | 100% | 100% |

PR #1-ийн EP/BVA тестүүд бүх мутантыг устгасан.
Иймээс PR #2 дээр нэмэлт тест бичих шаардлага гараагүй.

ConditionalsBoundaryMutator-ийн 7 мутантыг
зааг утгын тестүүд илрүүлсэн.
MathMutator-ийн 4 мутантыг үнийн яг утгыг
шалгасан assertEquals тестүүд илрүүлсэн.

Бусад нөхцөл болон буцаах утгын мутантуудыг
спецификацид тулгуурласан тестүүд илрүүлсэн.

100% mutation score нь PIT-ийн үүсгэсэн бүх
мутантыг илрүүлснийг харуулах боловч программ
бүх боломжит алдаанаас ангид гэдгийг батлахгүй.

Нотолгоо:
- results/pit-before.txt
- results/pit-after.txt
