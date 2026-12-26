# Rezultate • 02 Notifier Extended

## Gjendja fillestare

| Kontrollet | FAIL |
|---|---|
| Lab | 0 / 13 |
| ExtendedLab | 15 / 19 |
| ExtendedLab extra | 19 / 23 |

## Pas TODO 1–6

| Kontrollet | FAIL |
|---|---|
| Lab | 0 / 13 |
| ExtendedLab | 0 / 19 |
| ExtendedLab extra | 0 / 23 |

## Historiku

- L1 `Retry(Logging(Email))`: `[START, FAILED, START, SUCCESS]`
- L2 `Logging(Retry(Email))`: `[START, SUCCESS]`

L1 dokumenton çdo tentativë, sepse Logging është brenda Retry.

## F5

Pagesa dhe ruajtja kryhen para njoftimit. Kur emaili dështon pas të gjitha riprovimeve, rezervimi mbetet i ruajtur dhe statusi është `SAVED_UNSENT`. Njoftimi nuk e kthen pagesën.
