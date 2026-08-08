## 2026-06-04 - EAGER fetching on @ManyToOne causes N+1 queries
**Learning:** Default EAGER fetching on `@ManyToOne` relationships in JPA (like `ActivityModel` in `RecommendationModel`) causes N+1 query performance bottlenecks, fetching data that isn't always needed (especially when it's ignored in API responses via `@JsonIgnore`).
**Action:** Always explicitly specify `fetch = FetchType.LAZY` for `@ManyToOne` relationships unless EAGER fetching is strictly necessary.
