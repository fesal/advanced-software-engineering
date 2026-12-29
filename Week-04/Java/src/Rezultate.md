# Metrics dhe Retry

Ne A, Metrics(Retry(Email)), pres nje thirrje te Metrics edhe kur emaili provohet dy here.
Ne B, Retry(Metrics(Email)), pres nje thirrje per secilen tentative.

| Rasti | Deshtime te simuluara | Thirrje te pritura | Thirrje te matura | Suksese | Tentativa emaili | Rezervime | Rezultati |
|---|---:|---:|---:|---:|---:|---:|---|
| A | 0 | 1 | 1 | 1 | 1 | 1 | CONFIRMED |
| B | 0 | 1 | 1 | 1 | 1 | 1 | CONFIRMED |
| A | 1 | 1 | 1 | 1 | 2 | 1 | CONFIRMED |
| B | 1 | 2 | 2 | 1 | 2 | 1 | CONFIRMED |
| A | 2 | 1 | 1 | 0 | 2 | 1 | SAVED_UNSENT |
| B | 2 | 2 | 2 | 0 | 2 | 1 | SAVED_UNSENT |

BookingFacade e ruan rezervimin para se ta dergoje emailin. Kur ndodh TemporaryFailure,
RetryNotifier e perserit vetem send(). Prandaj edhe kur deshtojne te dyja tentativat,
rezervimi mbetet i ruajtur nje here.

Kaluan te 13 kontrollet. Adresa bosh dha gabim qe ne tentativen e pare dhe nuk u riprovua.
