# spring-practice
프론트엔드 개발자 입장에서 배워본 **스프링(Spring)**입니다.

- 대상 강의는 ["스프링 입문 - 코드로 배우는 스프링 부트, 웹 MVC, DB 접근 기술
"](https://www.inflearn.com/course/%EC%8A%A4%ED%94%84%EB%A7%81-%EC%9E%85%EB%AC%B8-%EC%8A%A4%ED%94%84%EB%A7%81%EB%B6%80%ED%8A%B8/)
- 스프링의 전반적인 동작 방법과 그림을 그려보기 위한 프로젝트

*Kotlin으로 작성해보는 것도 흥미로워 보여서 강의 내 Java를 Kotlin으로 작성해 보았습니다.* 

# 커리큘럼 복기

요약 및 궁금하거나 흥미로웠던 점,

## 2. 프로젝트 환경설정

- [Spring Initializr](https://start.spring.io/)에서 손쉽게 프로젝트를 생성할 수 있음.
  - 필요한 라이브러리를 선택하고 빠르게 프로젝트를 구성할 수 있다는 점이 편리했음.

|     Key      | Value                                        |
|:------------:|:---------------------------------------------|
|   Project    | Gradle-Kotlin                                |
|   Language   | Kotlin                                       |
|  Packaging   | jar                                          |
|     Java     | 17                                           |
| Dependencies | Spring Web(WEB), Thymeleaf(TEMPLATE ENGINES) |

## 3. 스프링 웹 개발 기초

- `html`로 정의된 정적 콘텐츠들은 url 상으로도 바로 접근 가능
- `Model`에 attribute를 추가해서 thymeleaf 템플릿을 활용하는 방법
- `Controller`에서 `return` 해주는 값이 `viewResolver` 에게 전달
  - 전달되는 `viewName`은 resources > templates > {viewName}.html 과 1:1 mapping 필요
- Endpoint을 `Controller`에서 정의
- Reflection을 이용한 annotation 기능이 굉장히 편리하고 잘 되어있다고 느껴짐
  - Flutter를 개발하면서 Dart는 reflection을 지원하지 않기 때문에 @annotation을 주로 코드 생성하는 데만 쓰지 run-time 때 결정되는 게 없기 때문에 흥미로웠음
  - `@ResponseBody`, `@RequestParam` 보다 객체에 집중할 수 있게 만들어 주는게 좋았음 

> 화면 관련 Endpoint, API Endpoint도 모두 `Controller`에서 정의할 수 있는데, 나눠서 관리하는 게 좋을 거 같은데 관심사가 같으면 동일한 Controller에서 관리할 수 있겠다는 생각 💬
>> 그럼 FE에서 만드는 UI처럼 View 역할을 해주는 건 어디에 있지?

## 4. 회원관리 예제 - 백엔드 개발

- Domain은 비즈니스 로직에서 다루는 핵심 Entity
- Repository는 데이터를 조회/수정/삭제를 할 수 있는 저장소
- Service는 비즈니스 로직
- `Assertion`(junit) 과 `assertThat`(assertj)을 활용한 유닛테스트 작성  

> Service는 Flutter에서 보면 정해진 명명법은 없는 듯 하다. 반면에 Spring에서는 어떤 역할을 하는 지 정확히 명시되어 있음.
>> Flutter에서는 chopper 라이브러리 사용 시 데이터 레이어에 위치하게 되고, AuthService, LoggingService 등 일종의 컨트롤러 역할을 하기도 함.

## 5. 스프링 빈과 의존관계

- 의존성 주입을 하는 방법:
  - 컴포넌트 스캔(Component Scan)
  - Configuration를 활용한 Bean 등록

여러 구현체가 있을 때 '컴포넌트 스캔'을 활용한다면 어떤 구현체가 우선순위를 갖는지가 궁금했음. 

명시적으로 Configuration으로 Bean으로 등록하는 방법이 아니라면, 런타임에 스프링이 어떤 기준으로 구현체를 선택하게 되는 거지? 궁금해서 찾아본 방법:
- `@Primary`
- `@Qualifier`

`@Primary`는 기본으로 사용할 구현체를 지정할 수 있는 반면 `@Qualifier`는 특정 구현체를 명시적으로 선택하는 방법.

```kotlin
@Repository("jpaMemberRepository")
class JpaMemberRepository : MemberRepository { ... }

@Repository("memoryMemberRepository")
class MemoryMemberRepository : MemberRepository { ... }

@Service
class MemberService(
    private val jpaMemberRepository: MemberRepository  // 변수명으로 매칭!
)
```

변수명으로 매핑되는 점이 흥미로웠음.

그 외로 `@Profile`을 설정해서 환경 별로 구성하는 것도 가능하다고 함.

**<Claude 답변>**

= Kotlin은 간결하고 편리함을 추구하면서 '컴포넌트 스캔' 방법을 더 선호한다고 하는데, 명시적인 게 좋은 나는 'Bean 등록' 방법도 DI 컨테이너 같은 걸 만들어서 하면 좋겠다는 생각이 듬. 

## 6. 회원관리예제 - 웹 MVC 개발

- thymeleaf 템플릿을 활용한 화면과 컨트롤러 연동

> SSR을 활용한 화면 연동을 어떻게 하는 걸까? 궁금함 html을 벗어난 상태?

## 7. 스프링 DB 접근 기술

- H2라는 가벼운 메모리의 데이터 베이스를 활용, 로컬 환경이나 테스트하기 정말 용이해 보임
- 순수 JDBC 방법은 매 작업마다 커넥션(Connection)을 생성하고 릴리즈 해주는 작업이 번거롭기도 함. 후반 강의에 배우는 AOP 방법을 활용해서 이런 번거로움을 줄일 수 있지 않을까 하는 생각도 들었지만, `proceed()`(ProceedingJoinPoint) 로 커넥션을 전달해주기도 해야하니 번거로운 건 매한가지 일 거 같음.
- Integration Test(통합 테스트)를 Flutter E2E 보다 간편하게 할 수 있음. (너무 좋았덙 점)
- `@Transactional` 으로 트랜잭션 단위 테스트 데이터 관리가 가능한 점, `@AfterTest`, `@BeforeTest` 같은 걸 활용해도 되지만 하나의 어노테이션으로 관리도 가능한 게 좋았음.
- 매번 커넥션을 생성하고 릴리즈하는 작업을 JdbcTemplate를 활용한다면 길었던 코드가 거의 3줄 이내로 종료됨. 편리함.
  - 간단한 쿼리는 작성하거나 `SimpleJdbcInsert` 같은 걸 써서 간단하게 insert 문을 작성할 수 있음
  - 이 또한 편리함. 개발자는 비즈니스 로직에 집중할 수 있게 됨.
- 이를 또 간편하게 만들어 주는 **JPA**가 등장.
  - domain에서 관리하는 객체를 `@Entity`로 등록해 보다 객체에 집중해서 사용할 수 있다는 장점이 있음
  - Primary Key가 아닌 다른 컬럼을 다루는 경우에는 SQL를 작성해줘야 하지만 그래도 간편하고 직관적인 코드 작성 가능
- 이를 더 간편하게 만들어 주는 **Spring Data JPA** 등장
  - 이건 interface를 정의해서 다중 상속을 받으면 프록시 구현체를 자동으로 런타임에 구성해줌.
  - 적극적으로 활용하기 위해서는 학습이 필요
  - 문제 해결을 위해 실무에서는 복잡한 동적 쿼리는 Querydsl, JPA가 제공하는 네이티브 쿼리, JdbcTemplate를 조합해서 사용한다고 함
  - `JpaRepository` 내에는 지원해주는 다양한 기능이 있음 e.g. Pagination, CRUD, ...

## 8. AOP

- 반복적인 작업을 관리 포인트 하나로 줄여 줄 수 있음
- 프록시 컨테이너의 장점을 살린 DI의 끝판왕(?)