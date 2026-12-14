# Appliance_Store

## პროექტის აღწერა

Appliance_Store არის საყოფაცხოვრებო ტექნიკის ონლაინ მაღაზიის ვებ-სისტემა. ის წყვეტს პრობლემას, როდესაც მყიდველს უჭირს სხვადასხვა მოდელის შედარება და შეკვეთის გაფორმება ერთ ადგილას, მაღაზიას კი შეკვეთებისა და მარაგის მართვა ხელით უწევს. სისტემა განკუთვნილია მყიდველებისთვის, მაღაზიის ადმინისტრატორებისა და მენეჯერებისთვის. მყიდველს შეუძლია კატალოგში ძებნა, კალათაში დამატება და შეკვეთის გაფორმება, ადმინისტრატორი მართავს პროდუქტებსა და შეკვეთებს, ხოლო მენეჯერი ხედავს გაყიდვების ანგარიშებს.

## Stakeholder-ები

| როლი | ტიპი | რა აინტერესებს |

| მყიდველი | იყენებს, იხდის შეძენისას | სწრაფად იპოვოს სასურველი ტექნიკა, შეადაროს ფასები და უსაფრთხოდ გააფორმოს შეკვეთა. |
| ადმინისტრატორი | იყენებს | მარტივად დაამატოს და შეცვალოს პროდუქტები და სწრაფად დაამუშაოს შეკვეთები. |
| მაღაზიის მფლობელი/მენეჯერი | აფინანსებს, აქვს ვეტო | გაიზარდოს გაყიდვები, აკონტროლოს მარაგი და ნახოს გაყიდვების ანგარიშები. |
| გადახდის პროვაიდერი (ბანკი) | გარე მხარე, აქვს ვეტო პირობებზე | სისტემამ დაიცვას გადახდის უსაფრთხოების სტანდარტები. |

## Backlog

GitHub Projects დაფა: [Appliance Store Board](https://github.com/users/Meishvili/projects/3/views/8)

User story-ები და მათი acceptance criteria (Given/When/Then) ჩაწერილია დაფის Issue-ებში.

| # | Story | როლი | MoSCoW | ქულა |

| 1 | რეგისტრაცია და ავტორიზაცია | მყიდველი | Must | 5 |
| 2 | კატალოგის ნახვა კატეგორიებით | მყიდველი | Must | 5 |
| 3 | პროდუქტის გვერდი | მყიდველი | Must | 3 |
| 4 | ძებნა და ფილტრი | მყიდველი | Should | 5 |
| 5 | კალათა | მყიდველი | Must | 5 |
| 6 | შეკვეთის გაფორმება | მყიდველი | Must | 8 |
| 7 | ნაღდი ანგარიშსწორება მიტანისას | მყიდველი | Must | 3 |
| 8 | ბარათით ონლაინ გადახდა | მყიდველი | Should | 8 |
| 9 | პროდუქტის დამატება და რედაქტირება | ადმინისტრატორი | Must | 5 |
| 10 | შეკვეთის სტატუსის მართვა | ადმინისტრატორი | Must | 5 |
| 11 | შეკვეთების ისტორია | მყიდველი | Could | 3 |
| 12 | გაყიდვების ანგარიში | მფლობელი/მენეჯერი | Should | 8 |
| 13 | პროდუქტების შედარება | მყიდველი | Won't (this time) | 5 |

## არაფუნქციური მოთხოვნები

| # | კატეგორია | მოთხოვნა |

| NFR-1 | წარმადობა | კატალოგის გვერდი იტვირთება ≤ 2 წამში მოთხოვნების 95%-ისთვის. |
| NFR-2 | დატვირთვა | სისტემა უძლებს 500 ერთდროულ მომხმარებელს შეცდომების გარეშე. |
| NFR-3 | უსაფრთხოება | პაროლები ინახება bcrypt-ით დაშიფრული (მინ. 10 რაუნდი), ღია სახით არასდროს. |
| NFR-4 | ხელმისაწვდომობა | სისტემა ხელმისაწვდომია ≥ 99% დროის განმავლობაში თვეში. |

## Definition of Done

Story დასრულებულია, როცა:

- კოდი გადახედულია (Pull Request დამტკიცებულია)
- Unit ტესტები გადის
- ყველა Given/When/Then კრიტერიუმი შემოწმებულია
- NFR-ები არ დარღვეულა
- ცვლილება გაერთიანებულია main ბრენჩში
- დოკუმენტაცია განახლებულია, საჭიროების შემთხვევაში
- Issue გადატანილია სვეტში Done

## MVP-ის სკოუპი

Must have story-ები: 1, 2, 3, 5, 6, 7, 9, 10.

ჯამური ქულა: 39 (5 + 5 + 3 + 5 + 8 + 3 + 5 + 5).



## არქიტექტურა
 სცენარი: **A. ონლაინ მაღაზია, დღესასწაულებზე 10-ჯერ მეტი დატვირთვით.**

### 1. არქიტექტურული სტილი: მოდულური მონოლითი

ერთი Spring Boot აპლიკაცია, რომელიც შიგნით მკაფიო მოდულებადაა დაყოფილი (auth, catalog, cart, orders, payments, reports) და რომლის რამდენიმე ასლი მუშაობს Load Balancer-ის უკან.

**არგუმენტები:**

1. **MVP სემესტრში უნდა აიწყოს.** მიკროსერვისები ითხოვს ცალკე deploy-ს, სერვისებს შორის კომუნიკაციას და განაწილებულ ტრანზაქციებს. მცირე გუნდისთვის ეს ზედმეტი ხარჯია.
2. **10-ჯერ მეტი პიკი მოგვარდება ჰორიზონტალური გაფართოებით.** backend სესიას არ ინახავს (stateless, JWT), ამიტომ დღესასწაულზე უბრალოდ მეტ ასლს ვუშვებთ. კატალოგის კითხვას Redis cache ამსუბუქებს (NFR-1, NFR-2).
3. **მოდულების საზღვრები მომავალს ტოვებს ღია.** თუ Payments ან Reports ცალკე სერვისად დაგვჭირდა, გამოსაყოფი საზღვარი უკვე არსებობს. შეკვეთა და მარაგი ერთ ბაზაშია, ამიტომ ერთი `@Transactional` საკმარისია.
4. **Spring Boot ბუნებრივად ერგება ამ სტილს.** პაკეტებად დაყოფა, Dependency Injection და ჩაშენებული Security ამცირებს დროს, რაც მცირე გუნდს MVP-ისთვის სჭირდება.

### 2. კომპონენტების დიაგრამა

```mermaid
flowchart TD
    B[Browser: React SPA] -->|HTTPS| CDN[CDN: სურათები, JS/CSS]
    CDN --> LB[Load Balancer: Nginx]
    LB --> API

    subgraph API[Spring Boot Backend, N ასლი, stateless]
        AUTH[auth]
        CAT[catalog]
        CART[cart]
        ORD[orders]
        PAY[payments]
        REP[reports]
        ORD --> PAY
        CART --> CAT
        ORD --> CART
    end

    API --> DB[(PostgreSQL)]
    API --> RD[(Redis cache)]
    PAY --> BANK[გადახდის პროვაიდერი: ბანკი]
```

| კომპონენტი | პასუხისმგებლობა | Story |

| auth | რეგისტრაცია, შესვლა, როლები | 1 |
| catalog | კატეგორიები, პროდუქტი, ძებნა/ფილტრი, ადმინ-CRUD | 2, 3, 4, 9 |
| cart | კალათა, მარაგის შემოწმება | 5 |
| orders | შეკვეთა, სტატუსები, ისტორია | 6, 10, 11 |
| payments | ნაღდი და ბარათით გადახდა | 7, 8 |
| reports | გაყიდვების ანგარიში | 12 |

**პროექტის სტრუქტურა**

```
src/main/java/ge/appliancestore/
├── auth/       (AuthController, AuthService, JwtService, SecurityConfig)
├── catalog/    (ProductController, ProductService, ProductRepository, Product, Category)
├── cart/       (CartController, CartService, CartRepository, Cart, CartItem)
├── orders/     (OrderController, OrderService, OrderRepository, Order, OrderStatus)
├── payments/   (PaymentStrategy, CashPaymentStrategy, CardPaymentStrategy, PaymentProviderAdapter)
├── reports/    (ReportController, ReportService)
└── common/     (GlobalExceptionHandler, DTO-ები, კონფიგურაცია)
```

მოდულები ერთმანეთის repository-ებს პირდაპირ არ იძახებენ, მხოლოდ სხვა მოდულის `Service`-ს.

### 3. Design Pattern-ები

**Backend (Spring Boot)**

| Pattern | სად გამოიყენება | რატომ |

| Layered (`@RestController` → `@Service` → `@Repository`) | ყველა მოდულში | HTTP, ბიზნესლოგიკა და ბაზა გამიჯნულია, ტესტირება მარტივია |
| Repository (Spring Data JPA) | `ProductRepository extends JpaRepository` | ბაზასთან წვდომა ერთ ინტერფეისშია, Unit ტესტში იცვლება mock-ით |
| Dependency Injection | ყველა `@Service` და `@Component` | Spring აწვდის დამოკიდებულებებს (constructor injection), კლასები ერთმანეთს არ ქმნიან |
| Strategy | `PaymentStrategy`: `CashPaymentStrategy`, `CardPaymentStrategy` | ახალი გადახდის მეთოდი არსებულ კოდს არ ცვლის (Open/Closed) |
| State | `OrderStatus` გადასვლის წესებით: RECEIVED → SHIPPED → DELIVERED | აკრძალავს არასწორ გადასვლებს |
| Adapter | `PaymentProviderAdapter` | გარე ბანკის API ერთ კლასშია იზოლირებული |
| DTO / Mapper | `OrderRequestDto`, `OrderResponseDto` (MapStruct) | entity პირდაპირ არ გადის API-ში, მაგ. `passwordHash` არასდროს გამოჩნდება |

**Frontend (React)**

| Pattern | სად გამოიყენება | რატომ |

| Container / Presentational | `ProductListContainer` + `ProductCard` | მონაცემების აღება და ვიზუალი გამოყოფილია |
| Observer (Context/Redux store) | კალათის გლობალური მდგომარეობა | ცვლილებას header-ის მრიცხველიც და კალათის გვერდიც ერთდროულად ხედავს |
| Facade | `apiClient.js` | კომპონენტები fetch-ს პირდაპირ არ იძახებენ, ტოკენსა და შეცდომებს ერთი ფენა ამუშავებს |
| Custom Hook | `useProducts(filters)` | ფილტრის ლოგიკა ხელახლა გამოიყენება |

### 4. API: 5 REST endpoint

| # | Endpoint | წვდომა | Story |

| 1 | `POST /api/auth/register` | ღია | 1 |
| 2 | `GET /api/products?category=&brand=&minPrice=&maxPrice=&q=` | ღია | 2, 3, 4 |
| 3 | `POST /api/cart/items` | მყიდველი | 5 |
| 4 | `POST /api/orders` | მყიდველი | 6, 7 |
| 5 | `PATCH /api/admin/orders/{id}/status` | ადმინისტრატორი | 10 |

**მაგალითები:**

```http
POST /api/auth/register
{ "email": "nino@mail.com", "password": "StrongPass1" }
→ 201 { "id": 12, "token": "eyJ..." }
→ 409 { "error": "ელ-ფოსტა უკვე დარეგისტრირებულია" }
```

```http
GET /api/products?category=refrigerators&brand=Samsung&minPrice=300&maxPrice=800
→ 200 { "items": [ { "id": 5, "name": "Samsung RB34", "price": 750, "stock": 4 } ], "total": 1 }
```

```http
POST /api/orders
{ "address": "თბილისი, რუსთაველის 10", "paymentMethod": "CASH" }
→ 201 { "orderNumber": "A-10045", "status": "RECEIVED", "paymentStatus": "PENDING" }
→ 400 { "error": "კალათა ცარიელია" }
```

```http
PATCH /api/admin/orders/45/status
{ "status": "SHIPPED" }
→ 200 { "id": 45, "status": "SHIPPED" }
→ 403 { "error": "წვდომა აკრძალულია" }
```

### 5. ბაზა: SQL (PostgreSQL)

**რატომ SQL:** შეკვეთის შექმნისას ერთდროულად იწერება შეკვეთა, პოზიციები და მცირდება მარაგი. ეს ერთი ტრანზაქციაა (ACID), მონაცემები მკაფიოდ რელაციურია, ხოლო ანგარიშისთვის `JOIN` და `GROUP BY` გვჭირდება.

```mermaid
erDiagram
    USERS ||--o{ ORDERS : places
    USERS ||--o| CARTS : owns
    CARTS ||--o{ CART_ITEMS : contains
    ORDERS ||--o{ ORDER_ITEMS : contains
    ORDERS ||--o{ PAYMENTS : has
    PRODUCTS ||--o{ CART_ITEMS : in
    PRODUCTS ||--o{ ORDER_ITEMS : in
    CATEGORIES ||--o{ PRODUCTS : groups
```

| ცხრილი | ძირითადი ველები |

| `users` | id PK, email UNIQUE, password_hash, role (BUYER/ADMIN/MANAGER), created_at |
| `categories` | id PK, name |
| `products` | id PK, name, brand, price, stock, description, image_url, category_id FK |
| `carts` | id PK, user_id FK |
| `cart_items` | id PK, cart_id FK, product_id FK, quantity |
| `orders` | id PK, user_id FK, address, status, total, created_at |
| `order_items` | id PK, order_id FK, product_id FK, quantity, unit_price |
| `payments` | id PK, order_id FK, method (CASH/CARD), status, provider_ref |

**ინდექსები:** `products(category_id)`, `products(brand, price)`, `orders(user_id, created_at)`, `users(email)`.

`order_items.unit_price` ინახავს შეკვეთის მომენტის ფასს, რომ პროდუქტის შემდგომმა ფასის ცვლილებამ ძველი შეკვეთები არ დააზიანოს. ბაზის მიგრაციებს მართავს Flyway.

### 6. ტექნოლოგიური სტეკი და რისკები

**სტეკი**

| ფენა | ტექნოლოგია |

| Frontend | React + TypeScript, Vite |
| Backend | Java 21, Spring Boot 3 |
| Web / API | Spring Web (REST), Bean Validation |
| უსაფრთხოება | Spring Security + JWT, `BCryptPasswordEncoder` (strength 10) |
| მონაცემთა წვდომა | Spring Data JPA (Hibernate), Flyway |
| ბაზა | PostgreSQL |
| Cache | Redis (Spring Cache) |
| Build | Maven |
| Deploy | Docker, Nginx, GitHub Actions (CI) |
| ტესტები | JUnit 5, Mockito, Spring Boot Test, Testcontainers |
| API დოკუმენტაცია | springdoc-openapi (Swagger UI) |

**3 რისკი**

| # | რისკი | გავლენა | შემცირების გზა |

| 1 | მარაგის გადაყიდვა პიკზე: ორმა მყიდველმა ერთდროულად იყიდა ბოლო ცალი | შეკვეთა პროდუქტზე, რომელიც აღარ არის | `@Transactional` + ატომური განახლება `UPDATE products SET stock = stock - :qty WHERE id = :id AND stock >= :qty` (`@Modifying @Query`); ალტერნატივა: `@Version` (optimistic locking) |
| 2 | ბაზა ხდება შეფერხების წერტილი 10-ჯერ მეტ დატვირთვაზე (NFR-1, NFR-2 ირღვევა) | გვერდი 2 წამზე ნელა იტვირთება | Redis cache (`@Cacheable` კატალოგზე), ინდექსები, HikariCP pool-ის გამართვა, დატვირთვის ტესტი (k6 ან JMeter) |
| 3 | გადახდის პროვაიდერის გაუმართაობა | ბარათით გადახდა ვერ სრულდება, შესაძლებელია ორმაგი ჩამოწერა | Resilience4j (`@Retry`, `@CircuitBreaker`), timeout, idempotency key; შეცდომისას შეკვეთა რჩება "გადასახდელი" და მყიდველს ნაღდი ანგარიშსწორება ეძლევა (Story 7) |


## Coverage

ანგარიში აგებულია JaCoCo-თი (./mvnw clean test). ანგარიშის ფაილი: target/site/jacoco/index.html.

| პაკეტი | Instruction coverage | Branch coverage |
| orders | 96% | 100% |
| catalog | 77% | n/a |
| cart | 100% | n/a |
| payment | 100% | n/a |
| appliance_store (main კლასი) | 37% | n/a |
| *სულ* | *93%* | *100%* |

### დაუფარავი ადგილი

**Order.getUserId() და Order.getAddress()** (orders პაკეტი).

*რატომ არ არის დაფარული:* ეს უბრალო getter-ებია. createOrder`-ის ტესტები შედეგიდან ამოწმებს მხოლოდ სტატუსს (getStatus()`) და ჯამს (getTotal()), მომხმარებლის id და მისამართი ტესტში არსად მოწმდება.

*რისკი:* თუ createOrder მისამართს ან მომხმარებლის id-ს არასწორად ჩაწერდა `Order`-ში, ახლანდელი ტესტები ამას ვერ დაიჭერდა.

*რა ტესტი დაფარავს:* ტესტი, რომელიც createOrder`-ის დაბრუნებულ შეკვეთაზე ამოწმებს getUserId() == 10L` და getAddress().equals("Tbilisi").

*შეგნებულად გამოტოვებული:* პაკეტი appliance_store (37%) შეიცავს მხოლოდ Spring Boot-ის გამშვებ main კლასს, რომელსაც unit/integration ტესტი არ ეშვება.
