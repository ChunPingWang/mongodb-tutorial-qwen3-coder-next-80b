# M03 - 開發環境架設

## 學習目標

- 掌握 MongoDB 安裝與配置
- 學會使用 Docker/Testcontainers 進行測試
- 建立開發、測試、生產環境的統一管理

## 文件清單

- `M03-DOC-01-Installation.md` - MongoDB 安裝指南
- `M03-DOC-02-Docker-Setup.md` - Docker 環境架設
- `M03-DOC-03-Testcontainers.md` - Testcontainers 整合測試

## Lab 實作

### M03-LAB-01: MongoDB Docker 環境

使用 Docker Compose 架設 MongoDB 開發環境:
- MongoDB 單機
- MongoDB Replica Set (測試用)
- MongoDB Atlas 雲端連線

### M03-LAB-02: Testcontainers 整合

使用 Testcontainers 進行整合測試:
- Cucumber BDD 測試框架
- Spring Boot Test 整合
- 測試資料隔離

## 執行測試

```bash
./gradlew :m03-environment-setup:test
```
