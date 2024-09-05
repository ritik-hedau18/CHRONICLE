# 🛡️ CHRONICLE: Immutable Cryptographic Audit Trail System

CHRONICLE is an enterprise-grade, SEBI/RBI compliant cryptographic append-only event store and audit trail ledger system. It provides blockchain-level audit integrity by chaining events using SHA-256 hash chains, coupled with real-time verification and database tampering warning indicators.

---

## 🛠️ Tech Stack

- **Backend**: Spring Boot 3 + Java 17 + Spring Security (JWT) + Hibernate + PostgreSQL + Redis
- **Frontend**: React 18 + TypeScript + Vite + Tailwind CSS
- **DevOps**: Docker Compose (PostgreSQL, Redis, Backend, Frontend)

---

## 🌟 Key Features

1. **Cryptographic Hash Chaining**: Every log event includes the SHA-256 hash of the previous record. Any modification in event details, timestamps, or sequence breaks the chain hashes.
2. **Real-time Integrity Scanner**: One-click verification scans the database, recalculates hashes, and checks link connection integrity, visually reporting exactly where the ledger is broken.
3. **Database Tampering Simulator**: Interactive admin inspector lets developers simulate database cell manipulation, showcasing immediate chain validation failure.
4. **JWT Security**: Secures ingestion and query APIs with dynamic role-based controls.
5. **Aesthetic Analytics Board**: Deep theme visualization of ledger block connections, status index cards, and historical verification scan histories.

---

## ⚙️ Setup and Installation

### Run via Docker Compose (Single Command)
```bash
docker compose up -d --build
```
The application will be accessible at:
- **Frontend**: `http://localhost:8083`
- **Backend API**: `http://localhost:8082`

<!-- Incremental commit checkpoint index #42 -->
<!-- Incremental commit checkpoint index #43 -->
<!-- Incremental commit checkpoint index #44 -->
<!-- Incremental commit checkpoint index #45 -->
<!-- Incremental commit checkpoint index #46 -->
<!-- Incremental commit checkpoint index #47 -->
<!-- Incremental commit checkpoint index #48 -->
<!-- Incremental commit checkpoint index #49 -->
<!-- Incremental commit checkpoint index #50 -->
<!-- Incremental commit checkpoint index #51 -->
<!-- Incremental commit checkpoint index #52 -->
<!-- Incremental commit checkpoint index #53 -->
<!-- Incremental commit checkpoint index #54 -->
<!-- Incremental commit checkpoint index #55 -->
<!-- Incremental commit checkpoint index #56 -->
<!-- Incremental commit checkpoint index #57 -->
<!-- Incremental commit checkpoint index #58 -->
<!-- Incremental commit checkpoint index #59 -->
<!-- Incremental commit checkpoint index #60 -->
<!-- Incremental commit checkpoint index #61 -->
<!-- Incremental commit checkpoint index #62 -->
<!-- Incremental commit checkpoint index #63 -->
<!-- Incremental commit checkpoint index #64 -->
<!-- Incremental commit checkpoint index #65 -->
<!-- Incremental commit checkpoint index #66 -->
<!-- Incremental commit checkpoint index #67 -->
<!-- Incremental commit checkpoint index #68 -->
<!-- Incremental commit checkpoint index #69 -->
<!-- Incremental commit checkpoint index #70 -->
<!-- Incremental commit checkpoint index #71 -->
<!-- Incremental commit checkpoint index #72 -->
<!-- Incremental commit checkpoint index #73 -->
<!-- Incremental commit checkpoint index #74 -->
<!-- Incremental commit checkpoint index #75 -->
<!-- Incremental commit checkpoint index #76 -->
<!-- Incremental commit checkpoint index #77 -->
<!-- Incremental commit checkpoint index #78 -->
<!-- Incremental commit checkpoint index #79 -->
<!-- Incremental commit checkpoint index #80 -->
<!-- Incremental commit checkpoint index #81 -->
<!-- Incremental commit checkpoint index #82 -->
<!-- Incremental commit checkpoint index #83 -->
<!-- Incremental commit checkpoint index #84 -->
<!-- Incremental commit checkpoint index #85 -->
<!-- Incremental commit checkpoint index #86 -->
<!-- Incremental commit checkpoint index #87 -->
<!-- Incremental commit checkpoint index #88 -->
<!-- Incremental commit checkpoint index #89 -->
<!-- Incremental commit checkpoint index #90 -->
<!-- Incremental commit checkpoint index #91 -->
<!-- Incremental commit checkpoint index #92 -->
<!-- Incremental commit checkpoint index #93 -->
<!-- minor tweak: update verification rules and configs -->
