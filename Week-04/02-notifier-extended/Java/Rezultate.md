# Week 04 — Notifier Extended (Java)

## Pjesa bazë: Metrics dhe Retry

| Dështime fillestare | Zinxhiri | calls | successes | attempts | saved | status |
|---:|---|---:|---:|---:|---:|---|
| 0 | A — Metrics(Retry(Email)) | 1 | 1 | 1 | 1 | CONFIRMED |
| 0 | B — Retry(Metrics(Email)) | 1 | 1 | 1 | 1 | CONFIRMED |
| 1 | A — Metrics(Retry(Email)) | 1 | 1 | 2 | 1 | CONFIRMED |
| 1 | B — Retry(Metrics(Email)) | 2 | 1 | 2 | 1 | CONFIRMED |
| 2 | A — Metrics(Retry(Email)) | 1 | 0 | 2 | 1 | SAVED_UNSENT |
| 2 | B — Retry(Metrics(Email)) | 2 | 0 | 2 | 1 | SAVED_UNSENT |

Rezervimi ruhet vetëm një herë sepse `BookingFacade` e ruan para njoftimit; riprovimi është brenda zinxhirit të njoftuesve dhe nuk përsërit pagesën ose ruajtjen.

## Historiku i njoftimeve

- `Retry(Logging(Email))` pas një dështimi të përkohshëm: `START, FAILED, START, SUCCESS` — regjistrohet secila tentativë.
- `Logging(Retry(Email))` pas një dështimi të përkohshëm: `START, SUCCESS` — regjistrohet operacioni i plotë.

## Facade

`F5` provon dështimin e të gjitha përpjekjeve të emailit. Statusi është `SAVED_UNSENT`, ndërsa rezervimi mbetet i ruajtur. Riprovimi ndodh pas ruajtjes, ndaj nuk përsëritet pagesa dhe rezervimi nuk shtohet për herë të dytë.

## Timing (20 përsëritje për renditje)

Çdo përsëritje përdori njoftues dhe matës të rinj, me një dështim të përkohshëm të emailit.

| Zinxhiri | Matje | Mediana |
|---|---:|---:|
| Retry(Timing(Email)) | 40 (dy për çdo riprovim) | 2 400 ns |
| Timing(Retry(Email)) | 20 (një për operacion) | 3 000 ns |

Matjet janë një ekzekutim lokal i simulimit; nuk janë krahasim performance për dërgim real.

## Verifikimi

- `Lab`: 13/13 kontrolle kalojnë.
- `ExtendedLab`: 19/19 kontrolle kalojnë.
- `ExtendedLab extra`: 23/23 kontrolle kalojnë (përfshirë Timing dhe kanalet email/SMS).
- `FacadeBoundaryTest`: kursi i panjohur refuzohet para pagesës, pa ndryshuar rezervimet ose vendet.
