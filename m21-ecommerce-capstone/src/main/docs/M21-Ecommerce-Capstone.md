# M21: 電商平台 Capstone

## 專案目標

建構電商核心系統，強調高併發與最終一致性。

## 架構設計

```
┌─────────────────────────────────────────────┐
│         E-Commerce Platform Architecture          │
├─────────────────────────────────────────────┤
│                                              │
│  ┌──────────┐   ┌──────────┐   ┌──────────┐│
│  │ Product  │   │  Order   │   │  Cart   ││
│  │ Catalog  │   │ Service  │   │ Service ││
│  │(MongoDB)│   │(MongoDB) │   │ (Redis) ││
│  └────┬─────┘   └────┬─────┘   └────┬─────┘│
│       │               │               │       │
│       └───────────────┼───────────────┘       │
│                       │                       │
│               ┌───────▼───────┐             │
│               │  SAGA         │             │
│               │  Orchestrator │             │
│               └───────────────┘             │
│                                              │
└─────────────────────────────────────────────┘
```

## 功能模組

1. 商品目錄 - 多型商品 + 多維搜尋
2. 購物車 - Redis + MongoDB 混合
3. 訂單 SAGA - 庫存 → 付款 → 出貨
4. CQRS - 商品列表 Read Model
5. Change Streams - 庫存變動即時同步

## 技術重點

- Polyglot Persistence
- SAGA Pattern
- CQRS Pattern
- Change Streams
- 高併發庫存扣減
