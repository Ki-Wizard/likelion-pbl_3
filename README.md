# LIKELION PBL Mission 03

작성자: 김민수

## 과제 주제

객체지향 II - 상속/다형성/추상화

역할을 묻는 조건문 대신, 역할 객체가 가진 정책에 과제 제출 가능 여부 판단을 맡기는 Java 콘솔 프로그램입니다.

## 설계 요약

- `Member`: 이름, 전공, 기수, 파트 같은 공통 속성을 관리하는 추상 클래스
- `Lion`, `Staff`, `Alumni`: 역할별 하위 클래스
- `SubmissionPolicy`: 과제 제출 가능 여부를 판단하는 정책 인터페이스
- `LionSubmissionPolicy`, `StaffSubmissionPolicy`, `AlumniSubmissionPolicy`: 역할별 정책 구현체
- `MinimumGenerationPolicy`: 특정 기수 이상만 제출 가능한 보너스 정책

`Main`은 `Member` 타입으로 객체를 다루며, 역할별 분기는 객체의 오버라이딩과 정책 위임으로 처리합니다.

## 패키지 구조

```text
class3
├── Main.java
├── role
│   ├── Member.java
│   ├── Lion.java
│   ├── Staff.java
│   └── Alumni.java
└── policy
    ├── SubmissionPolicy.java
    ├── LionSubmissionPolicy.java
    ├── StaffSubmissionPolicy.java
    ├── AlumniSubmissionPolicy.java
    └── MinimumGenerationPolicy.java
```

## 실행 방법

```bash
javac -encoding UTF-8 -d out src/class3/Main.java src/class3/role/*.java src/class3/policy/*.java
java -cp out class3.Main
```

## 체크리스트

- 추상 클래스 또는 인터페이스 정의
- 공통 속성을 부모 클래스에 분리
- `Lion`, `Staff`, `Alumni` 하위 클래스 구현
- 다형성과 오버라이딩을 활용한 역할별 동작 구현
- `instanceof`, 역할 구분용 `if/else`, `switch` 미사용
- 정책 인터페이스를 통한 기능 분리
