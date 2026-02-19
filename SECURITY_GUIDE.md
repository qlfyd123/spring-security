# Spring Security 인증 시스템 구현 가이드

이 문서는 Spring Boot와 Spring Security를 사용하여 인증 시스템을 구축하는 표준 절차를 안내합니다.

## 1. 의존성 설정 (build.gradle)
Spring Security와 JPA, H2 데이터베이스를 위한 의존성을 확인합니다.
```gradle
dependencies {
    implementation 'org.springframework.boot:spring-boot-starter-security'
    implementation 'org.springframework.boot:spring-boot-starter-data-jpa'
    runtimeOnly 'com.h2database:h2'
}
```

## 2. 사용자 엔티티 매핑 (Entity)
사용자 정보를 저장할 테이블과 매핑되는 엔티티를 작성합니다. `USER`는 예약어이므로 테이블명을 `users`로 지정하는 것이 안전합니다.
```java
@Entity
@Table(name = "users")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    private String role; // 예: ROLE_USER, ROLE_ADMIN
}
```

## 3. 보안 설정 (SecurityConfig)
Spring Security의 동작 방식을 정의합니다.
- `SecurityFilterChain`을 빈으로 등록하여 경로별 권한을 설정합니다.
- 비밀번호 암호화를 위해 `BCryptPasswordEncoder`를 사용합니다.
- H2 콘솔 사용 시 CSRF 및 FrameOptions 설정을 주의해야 합니다.

```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/", "/login", "/h2-console/**").permitAll()
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/main")
            )
            .csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**"))
            .headers(headers -> headers.frameOptions(f -> f.sameOrigin()));

        return http.build();
    }
}
```

## 4. 사용자 상세 서비스 (UserDetailsService)
DB에서 사용자 정보를 조회하여 Spring Security에 전달하는 인터페이스를 구현합니다.
```java
@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user = userRepository.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return User.builder()
            .username(user.getUsername())
            .password(user.getPassword())
            .roles(user.getRole())
            .build();
    }
}
```

## 5. 초기 데이터 설정 (data.sql)
테스트를 위해 `src/main/resources/data.sql`에 초기 계정을 생성할 수 있습니다.
- 비밀번호는 반드시 암호화된 상태로 저장되어야 합니다. (테스트 시 `{noop}` 접두어로 평문 사용 가능)
```sql
INSERT INTO users (username, password, role) VALUES ('user', '{noop}1234', 'USER');
```

## 6. 주의 사항
- **리다이렉트 루프:** `/login` 경로에 대한 컨트롤러를 작성하지 않거나 `permitAll()` 설정을 누락하면 `ERR_TOO_MANY_REDIRECTS`가 발생할 수 있습니다.
- **CSRF:** REST API를 구축할 경우 CSRF를 비활성화(`csrf.disable()`)해야 할 수도 있으나, 일반적인 폼 로그인 방식에서는 활성화를 권장합니다.
