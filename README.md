# Лаборатори №16 — Эцсийн нэгтгэсэн даалгавар

**Хичээл:** F.CSA313 Программ хангамжийн чанарын баталгаа ба тест

**Оюутан:** Ж.Булган

**Оюутны код:** B232270062

**GitHub:** https://github.com/bulganmust/lab16-sqat

## 1. Ажиллах орчин

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment (build 17.0.21.1+2-1-26.04.1-Ubuntu)
OpenJDK 64-Bit Server VM (build 17.0.21.1+2-1-26.04.1-Ubuntu, mixed mode, sharing)
[1mApache Maven 3.9.12[m
Maven home: /usr/share/maven
Java version: 17.0.21.1, vendor: Ubuntu, runtime: /usr/lib/jvm/java-17-openjdk-amd64
Default locale: en, platform encoding: UTF-8
OS name: "linux", version: "6.18.33.1-microsoft-standard-wsl2", arch: "amd64", family: "unix"
```

## 2. Лабораторийн зорилго

TicketPricing системийн спецификацид тулгуурлан
EP болон BVA тест дизайн боловсруулах, нуугдсан
алдааг илрүүлж засах, кодын хамралт болон mutation
score хэмжих, GitHub CI болон code review ашиглан
программ хангамжийн чанарыг баталгаажуулах.

## 3. Тест дизайн

- Equivalence Partitioning (EP)
- Boundary Value Analysis (BVA)
- Анхны 8 regression тестийг хадгалсан.
- Спецификацид тулгуурласан 33 шинэ тест нэмсэн.
- Нийт 41 тесттэй болсон.

Тестийн дэлгэрэнгүй: [test-design.md](test-design.md)

## 4. Илрүүлсэн алдаанууд

| ID | Алдаатай код | Спецификаци | Баригч тест | Expected / Actual | Төрөл |
|---|---|---|---|---|---|
| D01 | 36-р мөр: age <= 6 | 0–5 нас үнэгүй, 6 наснаас 5000 | ageSix | 5000 / 0 | Зааг |
| D02 | 42-р мөр: age > 65 | 65 наснаас 4000 | ageSixtyFive | 4000 / 10000 | Зааг |
| D03 | 55-р мөр: price + price / 20 | Амралтын өдөр 20% нэмэгдэнэ | weekendExactPrice | 12000 / 10500 | Тооцоолол |

Алдааны засвар:

- age <= 6 нөхцөлийг age <= 5 болгосон.
- age > 65 нөхцөлийг age >= 65 болгосон.
- price / 20 илэрхийллийг price / 5 болгосон.

RED commit: 76aebab

GREEN commit: 62c6912

[Алдааны дэлгэрэнгүй тайлан](results/defect-report.md)

## 5. Тест болон CI үр дүн

| Үзүүлэлт | Starter | RED | GREEN |
|---|---:|---:|---:|
| Нийт тест | 8 | 41 | 41 |
| Амжилттай | 8 | 35 | 41 |
| Амжилтгүй | 0 | 6 | 0 |
| Build | SUCCESS | FAILURE | SUCCESS |

Эцсийн Checkstyle violations: 0

| JaCoCo үзүүлэлт | Хамралт |
|---|---:|
| Instruction coverage | 100% |
| Branch coverage | 100% |
| Line coverage | 100% |
| Method coverage | 100% |
| Complexity coverage | 100% |

CI-ийн гурван хаалга:

1. Checkstyle
2. JUnit tests
3. JaCoCo coverage threshold

### CI нотолгоо

![RED CI](evidence/ci-red.png)

![GREEN CI](evidence/ci-green.png)

## 6. Mutation testing

| Үзүүлэлт | Starter | PR #2 Before | PR #2 After |
|---|---:|---:|---:|
| Generated | 31 | 31 | 31 |
| Killed | 23 | 31 | 31 |
| Survived | 8 | 0 | 0 |
| Mutation score | 74% | 100% | 100% |
| Line coverage | 100% | 100% | 100% |
| Test strength | 74% | 100% | 100% |

PR #1 дээр нэмсэн EP/BVA тестүүд PIT-ийн бүх
мутантыг илрүүлсэн тул PR #2 дээр нэмэлт тест
бичих шаардлага гараагүй.

ConditionalsBoundaryMutator-ийн 7 мутант,
MathMutator-ийн 4 мутант болон бусад нөхцөл,
буцаах утгын мутантууд бүгд устсан.

- [PIT starter](results/pit-start.txt)
- [PIT before](results/pit-before.txt)
- [PIT after](results/pit-after.txt)
- [Mutation analysis](results/mutation-analysis.md)

## 7. GitHub workflow

- Main branch protection идэвхтэй.
- Pull request заавал ашиглана.
- Build status check шаардлагатай.
- Шууд push хийх оролдлого GH006 алдаагаар татгалзсан.
- PR #1 дээр RED болон GREEN CI түүх хадгалагдсан.
- PR #1 дээр хоёр inline review сэтгэгдэл бичсэн.

[PR #1](https://github.com/bulganmust/lab16-sqat/pull/1)

[Branch protection нотолгоо](results/direct-push-rejected.txt)

## 8. Human болон AI review

Self-review болон AI review-ийн үр дүнг харьцуулсан.
AI-ийн илрүүлсэн саналуудыг спецификаци, эх код,
тестийн бодит үр дүнтэй тулган үнэлсэн.
Бүх AI саналыг шууд алдаа гэж үзээгүй.

- [Review checklist](review-checklist.md)
- [AI prompt](results/ai-review-prompt.txt)
- [AI response](results/ai-review-response.md)
- [Review comparison](results/review-comparison.md)

## 9. Дахин ажиллуулах команд

```bash
mvn -B clean verify
mvn -B test-compile org.pitest:pitest-maven:mutationCoverage
```

## 10. Дүгнэлт
Энэхүү лабораториор программын чанарыг олон
түвшинд шалгах нэгдсэн процессыг хэрэгжүүлсэн.
EP арга нь оролтын өгөгдлийг утгатай ангиудад
хувааж тест боловсруулахад тусалсан.
BVA арга нь 6 болон 65 насны заагийн алдааг
илрүүлсэн.
Үнийн яг утгыг шалгасан тестүүд амралтын өдрийн
нэмэгдлийн алдааг илрүүлсэн.
Анхны 8 тест бүхэлдээ ногоон байсан боловч
шаардлагын бүх зааг болон тооцооллыг шалгаагүй.
33 шинэ тест нэмснээр гурван бодит алдааг
илрүүлж, засварын дараа 41 тест бүгд давсан.
Анхны line coverage 100% байсан ч mutation score
74% байсан нь хамралт дангаараа хангалтгүйг харуулсан.
Эцсийн mutation score 100% болсон нь үүсгэсэн
31 мутантыг бүгдийг илрүүлснийг баталсан боловч
бүх боломжит алдаагүй гэсэн баталгаа биш юм.
Branch protection, CI болон code review нь
чанаргүй өөрчлөлтийг үндсэн салбарт оруулахаас
сэргийлэхэд тусалсан.
Энэ процессыг бодит төсөлд ашигласнаар алдааг
эрт илрүүлж, засварыг нотолгоотой баталгаажуулах
боломжтой.

