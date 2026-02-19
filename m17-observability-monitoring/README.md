# M17 - Observability 可觀測性

## 學習目標

- 掌握 MongoDB 監控指標
- 學會使用 Micrometer 整合
- 理解分散式追蹤

## 文件清單

- `M17-DOC-01-Metrics-Collection.md` - 指標收集
- `M17-DOC-02-Logging-Patterns.md` - 日誌模式
- `M17-DOC-03-Distributed-Tracing.md` - 分散式追蹤

## Lab 實作

### M17-LAB-01: 監控儀表板

整合監控:
- Spring Boot Actuator
- Micrometer MongoDB
- Prometheus + Grafana

### M17-LAB-02: 分散式追蹤

使用 OpenTelemetry 實現追蹤

## 執行測試

```bash
./gradlew :m17-observability-monitoring:test
```
