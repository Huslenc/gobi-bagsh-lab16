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

## Илрүүлж зассан алдаанууд

| Алдаа | Starter кодын мөр | Спецификаци ба засвар | Барьсан тест ба улаан үр дүн | Төрөл |
|---|---|---|---|---|
| 1 | 36: `if (age <= 6)` | 0–5 нас үнэгүй, 6–17 нас 5000 ₮. `age <= 5` болгов. | `basePriceAtBoundaries(6, 5000)`: `expected: <5000> but was: <0>` | Off-by-one |
| 2 | 42: `if (age > 65)` | 65–120 нас 4000 ₮. `age >= 65` болгов. | `basePriceAtBoundaries(65, 4000)`: `expected: <4000> but was: <10000>` | Off-by-one |
| 3 | 55: `price = price + price / 20` | Амралтын өдөр 20% нэмэх ёстой; 5% нэмэгдэж байсан. `price + price * 20 / 100` болгов. | `finalPriceMatchesSpecification(30, true, 1, 12000)`: `expected: <12000> but was: <10500>` | Буруу тогтмол / арифметик |

Алдаа тус бүр кодын өөр байрлалд байсан. Нэг алдаа олон тестийг унагааж болохыг [улаан тестийн гаралт](results/mvn-test-red.txt) харуулна.


## Чанарын хаалгууд

| Үе | Нийт тест | Унасан | Нотолгоо |
|---|---:|---:|---|
| Starter | 8 | 0 | [mvn-verify-start.txt](results/mvn-verify-start.txt) |
| PR #1 — засвараас өмнө | 50 | 11 | [mvn-test-red.txt](results/mvn-test-red.txt) |
| PR #1 — засварын дараа | 50 | 0 | [mvn-verify-fixed.txt](results/mvn-verify-fixed.txt) |
| PR #2 — эцсийн шалгалт | 57 | 0 | [mvn-verify-final.txt](results/mvn-verify-final.txt) |

Checkstyle-ийн шалгалт, Surefire JUnit тест, JaCoCo-ийн 80% шугамын хамралтын хаалгыг `mvn -B clean verify` командаар шалгав.

- Starter: 18 мөр хамрагдсан, 0 мөр хамрагдаагүй, 100% ([CSV](results/jacoco-start.csv)).
- Эцсийн: 18 мөр хамрагдсан, 0 мөр хамрагдаагүй, 100% ([CSV](results/jacoco-final.csv)).

## PIT mutation testing

| Үе | Generated | Killed | Mutation score | Нотолгоо |
|---|---:|---:|---:|---|
| Starter | 31 | 23 | 74% | [pit-start.txt](results/pit-start.txt) |
| PR #2 — өмнө | 32 | 32 | 100% | [pit-before.txt](results/pit-before.txt) |
| PR #2 — дараа | 32 | 32 | 100% | [pit-after.txt](results/pit-after.txt) |

PR #1-ийн зааг болон яг утга шалгасан тестүүд PIT-ийн үүсгэсэн бүх мутантыг аль хэдийн устгасан. Тиймээс оноог цааш нэмэх амьд мутант үлдээгүй. PR #2-т бүх хүчинтэй нас, weekend-ийн хоёр төлөв, бүлгийн зааг ба int-ийн туйлын утгыг дахин шалгасан нэмэлт тест нэмж, оноо буураагүйг баталгаажуулсан.

- Насны харьцуулалтын заагийг сольсон мутантуудыг 5/6, 17/18, 64/65, 120/121 болон -1/0 насны тестүүд устгана.
- Бүлгийн босгыг өөрчилсөн мутантуудыг 0/1 ба 9/10-ийн тестүүд устгана.
- Weekend-ийн нөхцөл болон арифметикийг өөрчилсөн мутантуудыг 10000, 12000, 8500, 10200 зэрэг яг утга шаардах тестүүд устгана.

## Git workflow

- [Шууд push татгалзсан нотолгоо](results/direct-push-rejected.txt)
- PR #1: тест дизайн → улаан тест → тусдаа кодын засварууд → ногоон CI.
- PR #2: mutation-ийн өмнөх ба дараах хэмжилт, нэмэлт тест, ногоон CI.
- Review: [зургаан чиглэлийн checklist](review-checklist.md).

## Ажиллуулах

```bash
mvn -B clean verify
mvn -B test-compile org.pitest:pitest-maven:mutationCoverage
```

PIT-ийн HTML тайлан: `target/pit-reports/index.html`.

## Дүгнэлт

EP техник нь насны бүх ангилал болон хүчингүй оролтыг системтэй ялгахад тусалсан.
BVA техникээр 6 болон 65 насны зааг дээрх хоёр off-by-one алдааг илрүүлсэн.
Үнийн яг утгыг шалгасан тестээр амралтын өдрийн нэмэгдэл 20% бус 5% байсныг олсон.
Starter-ын найман тест ангиллын дундаас утга сонгосон тул 6 ба 65 насны буруу үнийг илрүүлээгүй.
Мөн weekend-ийн тест зөвхөн үнэ нэмэгдэж байгаа эсэхийг шалгасан учраас нэмэгдлийн хэмжээг баталгаажуулаагүй.
Starter-ын шугамын хамралт 100% байсан боловч mutation score 74% байсан нь кодын мөр ажилласан эсэх ба тест алдааг мэдэрч байгаа эсэх ялгаатайг нотолсон.
Засварын дараа тестүүд ногоон болж, mutation score 100%-д хүрсэн.
Тестийг эхэлж бичих, засварыг тусдаа commit хийх нь регрессээс сэргийлж, алдааны шалтгааныг тодорхой болгосон.
Бодит төсөлд спецификацид тулгуурласан тест дизайн, автомат CI хаалга, mutation testing болон code review-г хамтад нь ашиглах нь чанарын баталгааг сайжруулна.
