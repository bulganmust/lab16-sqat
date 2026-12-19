# Лаб 16 — Тест дизайны хүснэгт

## 1. Equivalence partitioning (EP)

### basePrice(age)

| ID | Анги | Муж | Хүлээгдэх үр дүн |
|---|---|---|---|
| E1 | Хүчингүй доод | age < 0 | IllegalArgumentException |
| E2 | Багачууд | 0-5 | 0 |
| E3 | Хүүхэд | 6-17 | 5000 |
| E4 | Том хүн | 18-64 | 10000 |
| E5 | Ахмад | 65-120 | 4000 |
| E6 | Хүчингүй дээд | age > 120 | IllegalArgumentException |

### finalPrice(age, weekend, groupSize)

| ID | Анги | Муж/утга | Хүлээгдэх нөлөө |
|---|---|---|---|
| F1 | Энгийн өдөр | false | Нэмэгдэлгүй |
| F2 | Амралтын өдөр | true | 20% нэмэгдэл |
| F3 | Хүчингүй бүлэг | groupSize < 1 | IllegalArgumentException |
| F4 | Жижиг бүлэг | 1-9 | Хөнгөлөлтгүй |
| F5 | Том бүлэг | groupSize >= 10 | 15% хөнгөлөлт |

## 2. Boundary value analysis (BVA)

| Зааг | Тестлэх утгууд | Яагаад |
|---|---|---|
| -1 / 0 | -1, 0, 1 | Хүчингүй болон багачууд |
| 5 / 6 | 4, 5, 6, 7 | Багачууд болон хүүхэд |
| 17 / 18 | 16, 17, 18, 19 | Хүүхэд болон том хүн |
| 64 / 65 | 63, 64, 65, 66 | Том хүн болон ахмад |
| 120 / 121 | 119, 120, 121 | Ахмад болон хүчингүй |
| 0 / 1 | -1, 0, 1, 2 | Хүчингүй болон зөв бүлэг |
| 9 / 10 | 8, 9, 10, 11 | Хөнгөлөлтийн зааг |

## 3. Тестийн төлөвлөгөө

| ID | Дуудлага | Хүлээгдэх үр дүн | EP/BVA |
|---|---|---|---|
| T01 | basePrice(-1) | Exception | E1 |
| T02 | basePrice(0) | 0 | E2 |
| T03 | basePrice(1) | 0 | E2 |
| T04 | basePrice(4) | 0 | E2 |
| T05 | basePrice(5) | 0 | E2 |
| T06 | basePrice(6) | 5000 | E3 |
| T07 | basePrice(7) | 5000 | E3 |
| T08 | basePrice(16) | 5000 | E3 |
| T09 | basePrice(17) | 5000 | E3 |
| T10 | basePrice(18) | 10000 | E4 |
| T11 | basePrice(19) | 10000 | E4 |
| T12 | basePrice(63) | 10000 | E4 |
| T13 | basePrice(64) | 10000 | E4 |
| T14 | basePrice(65) | 4000 | E5 |
| T15 | basePrice(66) | 4000 | E5 |
| T16 | basePrice(119) | 4000 | E5 |
| T17 | basePrice(120) | 4000 | E5 |
| T18 | basePrice(121) | Exception | E6 |
| T19 | finalPrice(30,false,-1) | Exception | F3 |
| T20 | finalPrice(30,false,0) | Exception | F3 |
| T21 | finalPrice(30,false,1) | 10000 | F1,F4 |
| T22 | finalPrice(30,false,2) | 10000 | F4 |
| T23 | finalPrice(30,false,8) | 10000 | F4 |
| T24 | finalPrice(30,false,9) | 10000 | F4 |
| T25 | finalPrice(30,false,10) | 8500 | F5 |
| T26 | finalPrice(30,false,11) | 8500 | F5 |
| T27 | finalPrice(30,true,1) | 12000 | F2,F4 |
| T28 | finalPrice(30,true,10) | 10200 | F2,F5 |
| T29 | finalPrice(12,true,10) | 5100 | E3,F2,F5 |
| T30 | finalPrice(70,true,10) | 4080 | E5,F2,F5 |
| T31 | finalPrice(3,true,10) | 0 | E2,F2,F5 |
| T32 | finalPrice(-1,false,1) | Exception | E1 |
| T33 | finalPrice(121,false,1) | Exception | E6 |

## 4. Хүлээгдэх үр дүнгийн тооцоо

- Том хүн, амралтын өдөр: 10000 * 120 / 100 = 12000
- Том хүн, амралтын өдөр, бүлэг: 12000 * 85 / 100 = 10200
- Хүүхэд, амралтын өдөр, бүлэг: 6000 * 85 / 100 = 5100
- Ахмад, амралтын өдөр, бүлэг: 4800 * 85 / 100 = 4080

Бүх хүлээгдэх үр дүнг одоогийн хэрэгжүүлэлтээс бус,
Javadoc спецификациас тооцсон.
