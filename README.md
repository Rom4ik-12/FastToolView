<div align="center">

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="assets/readme/hero-dark.svg">
  <img src="assets/readme/hero-light.svg" width="100%" alt="FastToolView — мгновенное переключение предметов для Minecraft Fabric">
</picture>

<br/>
<br/>

<a href="https://github.com/Rom4ik-12/FastToolView/releases"><picture><source media="(prefers-color-scheme: dark)" srcset="assets/readme/btn-download-dark.svg"><img src="assets/readme/btn-download-light.svg" height="44" alt="Скачать JAR"></picture></a>&#8202;<a href="https://github.com/Rom4ik-12/FastToolView/issues"><picture><source media="(prefers-color-scheme: dark)" srcset="assets/readme/btn-issues-dark.svg"><img src="assets/readme/btn-issues-light.svg" height="44" alt="Issues"></picture></a>

</div>

---

## Возможности

<div align="center">

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="assets/readme/features-dark.svg">
  <img src="assets/readme/features-light.svg" width="100%" alt="Возможности FastToolView">
</picture>

</div>

## Поддерживаемые версии

Мод ориентирован на линейку **Minecraft Fabric** от `1.21.1` до `26.4`:

| Ветка Minecraft | Загрузчик | Java | Маппинги | Статус |
|---|---|---|---|---|
| `1.21.1` | Fabric `>=0.16.0` | Java 21 | Yarn (`1.21.1+build.3`) | Текущая сборка в `main` |
| `1.21.4` – `1.21.11` | Fabric `>=0.16.0` | Java 21 | Yarn | Планируется отдельная ветка / релиз |
| `26.1` – `26.4` | Fabric `>=0.20.1` | Java 25 | Loom 1.19+ / Gradle 9.8+ | Требует Java 25 и Gradle 9.8+ |

## Настройки

Через **Mod Menu** + **Cloth Config** (или напрямую в `config/fasttoolview.json`):

| Параметр | По умолчанию | Диапазон | Описание |
|---|---|---|---|
| `instant` | `true` | `true` / `false` | Полностью отключает анимацию опускания/поднятия предметов |
| `speed` | `2.0` | `0.1` – `10.0` | Множитель скорости анимации (активен при `instant: false`) |

<details>
<summary><b>Как это работает</b></summary>
<br/>

Мод использует клиентский Fabric Mixin для перехвата `HeldItemRenderer.updateHeldItems()`:

- При `instant = true` сравнивает текущие `ItemStack` в основной и левой руках с кэшированными значениями рендерера; при изменении мгновенно обновляет стек и выставляет `equipProgressMainHand` / `equipProgressOffHand` в `1.0f`.
- При `instant = false` и `speed != 1.0f` масштабирует шаг анимации (`0.4f * speed`) с ограничением через `MathHelper.clamp`.
- Серверные пакеты и игровая логика не затрагиваются.

</details>

## Сборка

### 1.21.1 (текущая конфигурация `main`)

Требования: **JDK 21+**, **Gradle 8.8+** (в репозитории отсутствует `gradle-wrapper.jar`, поэтому можно использовать системный `gradle`).

```bash
git clone https://github.com/Rom4ik-12/FastToolView.git
cd FastToolView

gradle build    # build/libs/fasttoolview-1.0.0.jar
```

> Для **Minecraft 26.4** необходимы **JDK 25**, **Gradle 9.8.0+**, **Fabric Loom 1.19+** и **Fabric Loader 0.20.1+**.

---

## Лицензия

Проект распространяется под лицензией **MIT**.
