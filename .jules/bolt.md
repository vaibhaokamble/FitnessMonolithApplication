## 2024-06-03 - [Missing LAZY Fetch on @ManyToOne Relationships]
**Learning:** JPA's `@ManyToOne` annotation defaults to `FetchType.EAGER`. This causes an N+1 query issue when retrieving a list of entities (like `RecommendationModel`s), as the associated entity (`ActivityModel`) is eagerly fetched via an individual SELECT statement for each list item.
**Action:** Always explicitly specify `fetch = FetchType.LAZY` for `@ManyToOne` (and `@OneToOne`) associations unless EAGER fetching is absolutely required for performance in a specific, documented path.
