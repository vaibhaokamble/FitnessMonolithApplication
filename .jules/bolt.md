## 2026-06-09 - Silent N+1 Queries on Ignored Fields
**Learning:** Default `@ManyToOne` EAGER fetching on fields annotated with `@JsonIgnore` causes silent N+1 query performance bottlenecks. The database wastes resources loading relational data that never reaches the client response.
**Action:** Always inspect JPA entities containing `@JsonIgnore` fields to ensure relational mappings (like `@ManyToOne` and `@OneToOne`) explicitly use `fetch = FetchType.LAZY` to avoid unnecessary eager data retrieval.
