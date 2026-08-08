## 2026-06-01 - Default Eager Fetching in Spring Boot Data JPA
**Learning:** JPA @ManyToOne annotations use EAGER fetching by default, which can cause significant performance bottlenecks due to N+1 query problems and unnecessary JOINs, especially for fields that are ignored in API responses (@JsonIgnore).
**Action:** Always explicitly specify fetch = FetchType.LAZY for @ManyToOne relationships, particularly when the related entity is not needed in the immediate context or is omitted from serialization.
