# Lab 16 — Human and AI Code Review

## AI мэдээлэл

- AI: Google Gemini
- Model: Тодорхой хувилбар баталгаажаагүй
- Date: 2026-12-19
- Prompt: results/ai-review-prompt.txt
- Response: results/ai-review-response.md

## Олдворын үнэлгээ

| Олдвор | Ангилал | Шийдвэр |
|---|---|---|
| Integer truncation | False positive | int тооцоолол нь шаардлага |
| Integer overflow | Future risk | Одоогийн үнийн утгад халилтгүй |
| Age validation | Correct | Спецификацид нийцсэн |
| Weak assertTrue | Valid finding | Exact-value тестээр нөхсөн |
| Duplicate tests | Improvement | Starter тестүүдийг хадгалсан |
| Additional boundaries | Improvement | Нэмэлт өргөтгөлийн боломж |
| Encoding | Not confirmed | Гурван Java файл UTF-8 OK |
| Magic numbers | Improvement | Спецификацийн зөрчил биш |
| Maven quality gates | Correct | Бодит үр дүнгээр батлагдсан |

## Human болон AI review

Хүний review нь насны заагийн алдаа болон
амралтын өдрийн нэмэгдлийн сул тестэд төвлөрсөн.

AI review нь сул assertion, давхардсан тест,
ирээдүйн overflow эрсдэл болон уншигдах байдлыг
нэмэлтээр авч үзсэн.

Integer truncation нь одоогийн спецификацийн
зөрчил биш тул AI-ийн саналыг хэрэгжүүлээгүй.

Encoding олдворыг Python ашиглан шалгахад
гурван Java файл UTF-8 OK гарсан.

Одоогийн хамгийн их завсрын үржвэр 1020000
тул integer overflow үүсэхгүй.

Эцсийн 41 тест амжилттай ажиллаж,
JaCoCo 100%, PIT mutation score 100% гарсан.

AI review-ийн санал бүрийг бодит шаардлага,
эх код болон тестийн үр дүнтэй тулгаж үнэлсэн.
