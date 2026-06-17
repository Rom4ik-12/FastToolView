# FastToolView

[English](#english) | [Русский](#русский)

---

## English

**FastToolView** is a lightweight, client-side Minecraft mod built for the Fabric loader. It completely eliminates the re-equip (raise/lower) bobbing animation when switching items in your hotbar, making item transitions visually instant and seamless.

This mod is ideal for PvP players, speedrunners, or anyone who prefers clean, rapid visual feedback without hand bobbing animations.

### 🌟 Features
- **Instant Item Switching**: Skips the visual equip animation entirely.
- **Client-Side Only**: 100% safe to use on any multiplayer server (Hypixel, vanilla servers, etc.).
- **Highly Compatible**: Works alongside PvP clients, custom HUDs, and render mods.
- **Ultra Lightweight**: Negligible footprint, zero impact on frame rates.

### 🛠️ How it Works
The mod utilizes a Fabric Mixin to hook into Minecraft's `ItemInHandRenderer.tick()` method:
- It tracks the current item stacks in both the main hand and the offhand.
- When an item swap is detected, it immediately updates the renderer's cached item stack and forces the hand height values (`mainHandHeight` and `offHandHeight`) to `1.0f` (fully equipped).
- This bypasses the default downward-upward transition animation.

### ⚙️ Requirements & Building
- **Minecraft**: `>=1.21.0` (Recommended: `1.21.1`)
- **Fabric Loader**: `>=0.16.0`
- **Java**: `>=21`

To compile the mod from source, clone this repository and run:
```bash
./gradlew build
```
The compiled `.jar` file will be located in `build/libs/`.

---

## Русский

**FastToolView** — это легковесный клиентский мод для Minecraft на базе Fabric Loader. Он полностью отключает визуальную анимацию опускания и поднятия предметов (эффект покачивания) при переключении хотбара, делая смену инструментов мгновенной и плавной.

Мод идеально подходит для PvP-игроков, спидраннеров и всех, кто предпочитает быстрый визуальный отклик без лишних анимаций рук на экране.

### 🌟 Особенности
- **Мгновенное переключение**: Полностью пропускает анимацию экипировки предметов.
- **Только на стороне клиента**: Абсолютно безопасен для игры на любых мультиплеерных серверах.
- **Высокая совместимость**: Совместим с PvP-клиентами, текстур-паками и кастомными интерфейсами.
- **Максимальная оптимизация**: Не влияет на производительность и FPS.

### 🛠️ Как это работает
Мод использует Fabric Mixin для вмешательства в метод `ItemInHandRenderer.tick()` клиента игры:
- Он отслеживает предметы в правой и левой руках игрока.
- При обнаружении смены предмета мод мгновенно перезаписывает кэшированный предмет рендерера и выставляет высоту рук (`mainHandHeight` и `offHandHeight`) в значение `1.0f` (полностью экипировано).
- В результате анимация переключения пропускается.

### ⚙️ Требования и Сборка
- **Minecraft**: `>=1.21.0` (Рекомендуется: `1.21.1`)
- **Fabric Loader**: `>=0.16.0`
- **Java**: `>=21`

Для сборки мода из исходников выполните в терминале:
```bash
./gradlew build
```
Готовый файл `.jar` будет находиться в папке `build/libs/`.

---

### 📄 License / Лицензия
This project is licensed under the **MIT License**.
Этот проект распространяется под лицензией **MIT**.
