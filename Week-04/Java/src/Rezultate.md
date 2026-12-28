# Week 04 — Metrics dhe Retry (Java)

`MetricsNotifier` numëron çdo hyrje në `send`; një sukses shtohet vetëm kur njoftuesi i mbështjellur kthehet normalisht. `RetryNotifier` bën maksimumi një riprovim dhe vetëm pas `TemporaryFailure`.

| Dështime fillestare | Zinxhiri | calls | successes | attempts | saved | status |
|---:|---|---:|---:|---:|---:|---|
| 0 | A — Metrics(Retry(Email)) | 1 | 1 | 1 | 1 | CONFIRMED |
| 0 | B — Retry(Metrics(Email)) | 1 | 1 | 1 | 1 | CONFIRMED |
| 1 | A — Metrics(Retry(Email)) | 1 | 1 | 2 | 1 | CONFIRMED |
| 1 | B — Retry(Metrics(Email)) | 2 | 1 | 2 | 1 | CONFIRMED |
| 2 | A — Metrics(Retry(Email)) | 1 | 0 | 2 | 1 | SAVED_UNSENT |
| 2 | B — Retry(Metrics(Email)) | 2 | 0 | 2 | 1 | SAVED_UNSENT |

Në A, `MetricsNotifier` sheh një thirrje të vetme të `RetryNotifier`, pavarësisht sa herë provohet emaili. Në B, çdo përpjekje e riprovimit kalon edhe nëpër `MetricsNotifier`, prandaj `calls` numëron tentativat.

Rezervimi ruhet vetëm një herë sepse `BookingFacade.reserve()` e ruan para se të dërgojë njoftimin. Riprovimi bëhet brenda `RetryNotifier`, pa thirrur përsëri `reserve()`. Nëse dërgimi prapë dështon, rezervimi mbetet i ruajtur me statusin `SAVED_UNSENT`.

Nga `Week-04/Java/src`:

```text
javac -encoding UTF-8 -d out *.java
java -cp out Lab
```
