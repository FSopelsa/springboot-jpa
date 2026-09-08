```mermaid
---
title: Entity Relationship Diagram
---

erDiagram users ||--|| user_profiles : "has one"

    users {
        bigint id PK
        varchar(100) email UK
        varchar(100) full_name
        datetime(6) create_date
    }

    user_profiles {
        bigint id PK
        varchar(100) nickname
        varchar(20) phone_number
        varchar(500) bio
        varchar(255) address
        bigint user_id FK,UK
        mediumblob profile_image
    }
```

```mermaid
---
title: Class Diagram
---
classDiagram
direction RL
class User {
  + User() 
  + User(Long, String, String, Instant) 
  - String fullName
  - Long id
  - String email
  - Instant createDate
  ~ preUpdate() void
  ~ prePersist() void

    // Getters, Setters, ToString, Equals & HashCode is omitted
}
class UserProfile {
  + UserProfile() 
  + UserProfile(Long, String, String, String, String, byte[], User) 
  - String phoneNumber
  - String address
  - Long id
  - String bio
  - User user
  - byte[] profileImage
  - String nickname
    //Getters, Setters, ToString, Equals & HashCode is omitted
}


```

