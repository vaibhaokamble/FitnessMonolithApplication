## 2026-06-02 - Default Eager Fetching in Spring Boot
**Learning:** JPA `@ManyToOne` fields default to `FetchType.EAGER`, leading to silent N+1 queries when entities are fetched, which is particularly bad if the fetched entity is not even used or needed (e.g., hidden from JSON responses).
**Action:** Always explicitly specify `fetch = FetchType.LAZY` for `@ManyToOne` and `@OneToOne` mappings unless eager loading is demonstrably required and measured for the use case.
