## 2026-06-07 - Silent N+1 queries from JSON Ignored EAGER relationships
**Learning:** JPA entities returned directly from controllers can suffer from silent N+1 queries if default EAGER fetch associations (like @ManyToOne) are loaded from the database but ignored during serialization via @JsonIgnore. This wastes database cycles loading data that is immediately discarded.
**Action:** Always check @ManyToOne and @OneToOne mappings, especially those paired with @JsonIgnore, and explicitly set them to FetchType.LAZY.
