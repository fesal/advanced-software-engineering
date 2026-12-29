# Notifier Extended

## Kontrollet pas secilit hap

| Hapi | Kontrollet | Deshtime / 19 |
|---|---|---:|
| Fillimi | Te gjitha | 15 / 19 |
| Builder | B1-B6 | 10 / 19 |
| Singleton dhe Retry | S1, R0-R4 | 6 / 19 |
| Logging | L1, L2 | 4 / 19 |
| Facade | F1-F5 | 0 / 19 |
| Verifikimi ne fund | Te gjitha | 0 / 19 |

Ne fillim deshtuan B1-B5, S1, R2-R4, L1-L2 dhe F1-F4.
Kaluan te 13 kontrollet e Lab dhe te 23 kontrollet e ExtendedLab me extra.

## Builder dhe konfigurimi

Te build() i kemi te gjitha fushat dhe mund ta kontrollojme nese mungon ndonje kontakt
per kanalet e zgjedhura. B6 tregon qe ndryshimi i prioritetit te Builder nuk e ndryshon
rezervimin e pare, sepse rezervimi i kopjon vlerat kur krijohet.

AppConfig kthen te njejtin objekt brenda aplikacionit. Dy servere me procese te ndara
kane secili instancen e vet. Pa konfigurim mbetet nje riprovim per rastet e vjetra.
Me konfigurim lejohen edhe tri tentativa pas te pares.

| Deshtime te simuluara | 0 | 1 | 2 | 3 | 4 |
|---|---:|---:|---:|---:|---:|
| Tentativa | 1 | 2 | 3 | 4 | 4 |
| Dergime te kryera | 1 | 1 | 1 | 1 | 0 |

## Historiku me nje deshtim

- L1, Retry(Logging(Email)) regjistron secilen tentative. Lista eshte [START, FAILED, START, SUCCESS].
- L2, Logging(Retry(Email)) regjistron gjithe dergimin. Lista eshte [START, SUCCESS].

Nese Logging e fsheh gabimin, Retry e merr tentativen si te suksesshme dhe nuk provon me.

## Rezervimet

| Rasti | Statusi | Vende te lira | Rezervime |
|---|---|---:|---:|
| F1 Student1 | CONFIRMED | 0 | 1 |
| F2 Student1 perseri | ALREADY_BOOKED | 0 | 1 |
| F3 Student2 | FULL | 0 | 1 |
| F4 Pagesa refuzohet | PAYMENT_DECLINED | 1 | 0 |
| F5 Emaili deshton | SAVED_UNSENT | 0 | 1 |

Pas F3 numri i thirrjeve te pageses mbetet 1. Student2 nuk u faturua.
F4 dhe F5 nisen me kurse te reja. Te F5 rezervimi ruhet dhe vendi zihet para njoftimit.
Deshtojne te kater tentativat e emailit. Riprovimi prek vetem dergimin, prandaj pagesa
dhe ruajtja behen vetem nje here. Nese ne nje sistem real ruajtja deshton pas pageses,
duhet te anulohet ose te rimbursohet pagesa.

## Koha dhe SMS

E nisa TimingLab me 20 perseritje per secilin rast. Cdo here krijova objekte te reja
dhe simulova nje deshtim para suksesit.

| Renditja | Matje | Mediana |
|---|---:|---:|
| Retry(Timing(Email)) | 40 | 1500 ns per tentative |
| Timing(Retry(Email)) | 20 | 2000 ns per dergimin e plote |

Kohet ndryshojne nga nje ekzekutim ne tjetrin. Vetem renditja e dyte e perfshin
riprovimin ne te njejten matje me tentativen e pare.

Te M1 emaili deshtoi, por SMS u dergua nje here dhe rezultati ishte PARTIAL.
Te M2 u derguan te dyja dhe rezultati ishte CONFIRMED. Secili kanal provohet
vecmas qe riprovimi i emailit te mos e dergoje SMS dy here.
