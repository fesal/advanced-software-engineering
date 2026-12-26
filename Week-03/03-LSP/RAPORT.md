# Raport LSP

## Dalja para korrigjimit

```
Voucher      1 centë  pritet true   rezultati false  SHKELJE
Voucher     99 centë  pritet true   rezultati false  SHKELJE
Shkelje në rastet e provuara 2
Student2 me kupon, 0,01 €  DECLINED, vende të lira 1
Rezervime 0, SMS 0
AssertionError: Kontrata e pagesës
```

## Dalja pas korrigjimit

```
Voucher      1 centë  pritet true   rezultati true   OK
Voucher     99 centë  pritet true   rezultati true   OK
Shkelje në rastet e provuara 0
Student2 me kupon, 0,01 €  CONFIRMED, vende të lira 0
Rezervime 1, SMS 1
```

## Arsyetimi

`PaymentPort` kërkon që çdo shumë pozitive të pranohet. `Card` e respekton këtë kontratë. `Voucher` e forconte kushtin dhe pranonte vetëm shuma `>= 100`, prandaj 1 dhe 99 centë dështonin. Kjo shkel LSP: klienti `ReservationService` duhet të përdorë `Voucher` aty ku pret `PaymentPort`, pa ndryshuar sjelljen e pritur.

Pas ndryshimit, `Voucher.charge` kthen `cents > 0`, njësoj si kontrata. Testet nuk u ndryshuan.

## Rast kufitar shtesë

Për `cents == 1`, kuponi duhet të konfirmojë rezervimin e bursës. Ky është kufiri më i vogël pozitiv dhe tregon se nëntipi nuk mund të refuzojë një hyrje që tipi bazë e pranon.
