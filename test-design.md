# Лаб 16 — Тест дизайн

Эх сурвалж: `TicketPricing.java`-гийн Javadoc спецификаци. Бүх хүлээгдэх үнэ төгрөгөөр, бүхэл тоогоор тооцогдсон.

## 1. Equivalence partitioning (EP)

| № | Анги | Муж | Хүлээгдэх үр дүн |
|---|---|---|---|
| E1 | Хүчингүй доод | age < 0 | IllegalArgumentException |
| E2 | Багачууд | 0–5 | 0 |
| E3 | Хүүхэд | 6–17 | 5000 |
| E4 | Том хүн | 18–64 | 10000 |
| E5 | Ахмад | 65–120 | 4000 |
| E6 | Хүчингүй дээд | age > 120 | IllegalArgumentException |

| № | Анги | Муж/утга | Хүлээгдэх нөлөө |
|---|---|---|---|
| F1 | Ажлын өдөр | weekend = false | Суурь үнэд нэмэгдэлгүй |
| F2 | Амралтын өдөр | weekend = true | Суурь үнэд 20% нэмнэ |
| F3 | Хүчингүй бүлэг | groupSize < 1 | IllegalArgumentException |
| F4 | Энгийн бүлэг | 1–9 | Хөнгөлөлтгүй |
| F5 | Том бүлэг | groupSize ≥ 10 | Нэмэгдлийн дараах үнээс 15% хасна |

`finalPrice` нь насны E1–E6 ангиллыг мөн ашиглана. Хүчинтэй оролтод эхлээд суурь үнэ, дараа нь 20% нэмэгдэл, эцэст нь 15% хөнгөлөлт тооцно. Жишээ: 10000 × 120 / 100 × 85 / 100 = 10200.

## 2. Boundary value analysis (BVA)

| Зааг | Тестлэх утгууд | Яагаад |
|---|---|---|
| -1 / 0 | -2, -1, 0, 1 | Хүчингүй доод / багачууд |
| 5 / 6 | 4, 5, 6, 7 | Үнэгүй / хүүхэд |
| 17 / 18 | 16, 17, 18, 19 | Хүүхэд / том хүн |
| 64 / 65 | 63, 64, 65, 66 | Том хүн / ахмад |
| 120 / 121 | 119, 120, 121, 122 | Ахмад / хүчингүй дээд |
| 0 / 1 (groupSize) | -1, 0, 1, 2 | Хүчингүй / энгийн бүлэг |
| 9 / 10 (groupSize) | 8, 9, 10, 11 | Хөнгөлөлтгүй / хөнгөлөлттэй |
| weekend | false, true | Нэмэгдэлгүй / 20% нэмэгдэл |

## 3. Тестийн төлөвлөгөө

Мөр бүр нь `TicketPricingSpecTest`-ийн нэг параметржүүлсэн тестийн дуудлага. Starter-ын 8 регресс тестийг хэвээр хадгална.

| ID | Дуудлага | Хүлээгдэх үр дүн | EP/BVA эх |
|---|---|---|---|
| T01 | `basePrice(-2)` | IllegalArgumentException | E1 / BVA |
| T02 | `basePrice(-1)` | IllegalArgumentException | E1 / BVA |
| T03 | `basePrice(0)` | 0 | E2 / BVA |
| T04 | `basePrice(1)` | 0 | E2 / BVA |
| T05 | `basePrice(4)` | 0 | E2 / BVA |
| T06 | `basePrice(5)` | 0 | E2 / BVA |
| T07 | `basePrice(6)` | 5000 | E3 / BVA |
| T08 | `basePrice(7)` | 5000 | E3 / BVA |
| T09 | `basePrice(16)` | 5000 | E3 / BVA |
| T10 | `basePrice(17)` | 5000 | E3 / BVA |
| T11 | `basePrice(18)` | 10000 | E4 / BVA |
| T12 | `basePrice(19)` | 10000 | E4 / BVA |
| T13 | `basePrice(63)` | 10000 | E4 / BVA |
| T14 | `basePrice(64)` | 10000 | E4 / BVA |
| T15 | `basePrice(65)` | 4000 | E5 / BVA |
| T16 | `basePrice(66)` | 4000 | E5 / BVA |
| T17 | `basePrice(119)` | 4000 | E5 / BVA |
| T18 | `basePrice(120)` | 4000 | E5 / BVA |
| T19 | `basePrice(121)` | IllegalArgumentException | E6 / BVA |
| T20 | `basePrice(122)` | IllegalArgumentException | E6 / BVA |
| T21 | `finalPrice(-2, true, 10)` | IllegalArgumentException | E1 / BVA, F2, F5 |
| T22 | `finalPrice(-1, true, 10)` | IllegalArgumentException | E1 / BVA, F2, F5 |
| T23 | `finalPrice(121, true, 10)` | IllegalArgumentException | E6 / BVA, F2, F5 |
| T24 | `finalPrice(122, true, 10)` | IllegalArgumentException | E6 / BVA, F2, F5 |
| T25 | `finalPrice(30, false, -1)` | IllegalArgumentException | E4, F1, F3 / BVA |
| T26 | `finalPrice(30, false, 0)` | IllegalArgumentException | E4, F1, F3 / BVA |
| T27 | `finalPrice(30, false, 1)` | 10000 | E4, F1, F4 / EP+BVA |
| T28 | `finalPrice(30, false, 2)` | 10000 | E4, F1, F4 / EP+BVA |
| T29 | `finalPrice(30, false, 8)` | 10000 | E4, F1, F4 / EP+BVA |
| T30 | `finalPrice(30, false, 9)` | 10000 | E4, F1, F4 / EP+BVA |
| T31 | `finalPrice(30, false, 10)` | 8500 | E4, F1, F5 / EP+BVA |
| T32 | `finalPrice(30, false, 11)` | 8500 | E4, F1, F5 / EP+BVA |
| T33 | `finalPrice(30, true, 1)` | 12000 | E4, F2, F4 / EP+BVA |
| T34 | `finalPrice(30, true, 9)` | 12000 | E4, F2, F4 / EP+BVA |
| T35 | `finalPrice(30, true, 10)` | 10200 | E4, F2, F5 / EP+BVA |
| T36 | `finalPrice(30, true, 11)` | 10200 | E4, F2, F5 / EP+BVA |
| T37 | `finalPrice(5, true, 10)` | 0 | E2, F2, F5 / EP+BVA |
| T38 | `finalPrice(6, true, 10)` | 5100 | E3, F2, F5 / EP+BVA |
| T39 | `finalPrice(17, true, 9)` | 6000 | E3, F2, F4 / EP+BVA |
| T40 | `finalPrice(65, false, 10)` | 3400 | E5, F1, F5 / EP+BVA |
| T41 | `finalPrice(70, true, 10)` | 4080 | E5, F2, F5 / EP+BVA |
| T42 | `finalPrice(120, true, 1)` | 4800 | E5, F2, F4 / EP+BVA |
