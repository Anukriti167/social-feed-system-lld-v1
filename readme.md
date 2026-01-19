# Instagram / Social Feed System – Low Level Design (LLD)

This document describes the **Low Level Design (LLD)** of a simplified **Instagram-like Social Feed system**, designed with **SDE-2 interview expectations** in mind.

The focus is on:

* Clean object modeling
* Clear responsibility separation
* Extensibility for future features
* Practical, interview-friendly design (not over-engineered)

---

## 🎯 Scope & Assumptions

**In Scope**

* Users
* Posts
* Comments
* Likes
* Feed generation (chronological)
* View & like operations
* Extensibility to Stories & Reactions

**Out of Scope**

* Ads
* Chat / DMs
* ML-based feed ranking
* Media storage (images/videos)
* Frontend / UI

**Assumptions**

* Backend-only design
* Users follow other users
* Feed is time-ordered (most recent first)
* System is read-heavy

---

## 🧩 Core Entities

### 👤 User

**Responsibilities**

* Create posts
* Follow / unfollow other users
* Like and comment on posts

**Does NOT**

* Generate feed
* Handle feed ranking logic

---

### 📝 Post (Aggregate Root)

**Responsibilities**

* Hold content
* Track likes
* Track comments
* Track view count

All interactions (like, comment, view) happen **through Post**.

---

### 💬 Comment

**Responsibilities**

* Store comment text
* Track author
* Belongs to a Post

---

### ❤️ Like

**Responsibilities**

* Represents a user liking a post
* Prevents duplicate likes

(Implementation can be a `Set<UserId>` internally.)

---

## 📰 Feed Generation

### What is a Feed?

> A feed is a list of posts created by users I follow, ordered by time.

### Design Choice

Feed generation is handled by a **dedicated service**, not by User or Post.

### FeedService Responsibilities

* Fetch followed users
* Fetch recent posts from followed users
* Merge and sort posts
* Return paginated results

This avoids tight coupling between User and Post.

---

## 👍 Like & 👀 View Operations

### Like Flow

```
User → Post.like(user)
```

* Post owns likes
* Prevents duplicate likes
* Ensures consistency

### View Flow

```
FeedService → Post.incrementViewCount()
```

* View count is eventually consistent
* No complex business rules required

---

## 🧱 Text-Based Design Diagram

```
User
 ├── follows → User
 └── creates → Post

Post
 ├── has → Comment
 ├── has → Like
 └── owned by → User

FeedService
 └── aggregates → Post
```

---

## 🔌 Extensibility

### 🟡 Stories Support

**Key Characteristics**

* Expire after 24 hours
* Not part of main feed

**Design**

* Introduce new `Story` entity
* Use a separate `StoryService`
* No change to Post or FeedService

```
Story
 ├── author
 ├── content
 └── expiryTime
```

---

### 🟡 Reactions Support

**Problem**
Likes are binary. Reactions are multi-type.

**Solution**
Replace `Like` with `Reaction` abstraction.

```
Reaction
 ├── userId
 └── reactionType (LIKE, LOVE, WOW, etc.)
```

Post internally stores:

```
Map<ReactionType, Set<UserId>>
```

This allows adding new reactions without modifying core logic.

---

## 🧠 Design Principles Followed

* **Single Responsibility Principle (SRP)**
* **Open–Closed Principle (OCP)**
* **Composition over Inheritance**
* **Encapsulation of domain logic**
* **Separation of concerns (Controller / Service / Model)**

---

## 🎯 Design Patterns Used

| Problem                  | Pattern               |
| ------------------------ | --------------------- |
| Feed generation logic    | Service Pattern       |
| Like / Reaction behavior | Strategy (conceptual) |
| Aggregate consistency    | Aggregate Root (DDD)  |
| Extensibility            | Composition           |

Patterns are applied **only when justified**, avoiding over-engineering.

---

## 🧪 Interview Notes

If asked **why this design works well**:

> "I separated feed generation from core entities, modeled Post as an aggregate root, and designed extensions like Stories and Reactions without modifying existing code."

This highlights **clarity, extensibility, and maturity**.

---

## 🙋‍♀️ LLD Question

* Design Instagram / Social Feed System Cover: 
* Post, Comment, Like, User entities 
* Feed generation logic 
* View/like operations 
* How to extend to support stories or reactions

---

## ✅ Summary

This LLD:

* Models real-world behavior cleanly
* Avoids tight coupling
* Supports future extensions
* Matches SDE-2 interview expectations

---

