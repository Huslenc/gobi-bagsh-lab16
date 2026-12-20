# Лаб 16 — Эцсийн нэгтгэсэн даалгавар

**Овог нэр:** О. Хүслэн  
**Оюутны код:** B242270073  
**Хичээл:** F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест (2026)

## Ажиллуулсан орчин

```text
openjdk version "21.0.13.1" 2026-11-17
OpenJDK Runtime Environment (build 21.0.13.1+2-1-deb13u1-Debian)
OpenJDK 64-Bit Server VM (build 21.0.13.1+2-1-deb13u1-Debian, mixed mode, sharing)
Apache Maven 3.9.9
Maven home: /usr/share/maven
Java version: 21.0.13.1, vendor: Debian, runtime: /usr/lib/jvm/java-21-openjdk-amd64
Default locale: en_US, platform encoding: UTF-8
OS name: "linux", version: "6.12.121+deb13-amd64", arch: "amd64", family: "unix"
```

Эх сурвалж: [results/versions.txt](results/versions.txt)

## Тест дизайн

Кино театрын тасалбарын үнийг TicketPricing классын Javadoc спецификацитай тулган шалгав.
[EP/BVA хүснэгт, тестийн төлөвлөгөө](test-design.md) нь PR #1-ийн тестийн өөрчлөлтийн өмнөх дизайн юм.
Starter-ын 8 регресс тестийг хадгалж, age, weekend, groupSize-ийн зөв ба буруу ангилал, зааг, хослолыг JUnit 5-ийн параметржүүлсэн тестээр шалгав.

## Илрүүлсэн алдаа ба засварын төлөвлөгөө

| Алдаа | Starter кодын мөр | Спецификаци ба засвар | Барьсан тест ба улаан үр дүн | Төрөл |
|---|---|---|---|---|
| 1 | 36: `if (age <= 6)` | 0–5 нас үнэгүй, 6–17 нас 5000 ₮. `age <= 5` болгохоор төлөвлөв. | `basePriceAtBoundaries(6, 5000)`: `expected: <5000> but was: <0>` | Off-by-one |
| 2 | 42: `if (age > 65)` | 65–120 нас 4000 ₮. `age >= 65` болгохоор төлөвлөв. | `basePriceAtBoundaries(65, 4000)`: `expected: <4000> but was: <10000>` | Off-by-one |
| 3 | 55: `price = price + price / 20` | Амралтын өдөр 20% нэмэх ёстой; 5% нэмэгдэж байсан. `price + price * 20 / 100` болгохоор төлөвлөв. | `finalPriceMatchesSpecification(30, true, 1, 12000)`: `expected: <12000> but was: <10500>` | Буруу тогтмол / арифметик |

Алдаа тус бүр кодын өөр байрлалд байсан. Нэг алдаа олон тестийг унагааж болохыг [улаан тестийн гаралт](results/mvn-test-red.txt) харуулна.

