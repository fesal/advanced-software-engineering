# RAPORT · LSP · Rezervimi i kursit Java Advanced

## Komandat

```bash
cd Week-03/03-LSP/Java
javac -encoding UTF-8 -d out src/lab/*.java
java -cp out lab.LspLab
```

## Dalja PARA korrigjimit

Programi dështon te kontrata e pagesës (`AssertionError: Kontrata e pagesës`).

```text
Java Advanced   100,00 €   1 vend i lirë
CONFIRMED   Student1, Java Advanced u konfirmua për 90,00 €
Student2   FULL   vende të lira 0
Card      9000 centë  pritet true   rezultati true   OK
Card         1 centë  pritet true   rezultati true   OK
Card        99 centë  pritet true   rezultati true   OK
Card       100 centë  pritet true   rezultati true   OK
Card         0 centë  pritet false  rezultati false  OK
Card        -1 centë  pritet false  rezultati false  OK
Voucher   9000 centë  pritet true   rezultati true   OK
Voucher      1 centë  pritet true   rezultati false  SHKELJE
Voucher     99 centë  pritet true   rezultati false  SHKELJE
Voucher    100 centë  pritet true   rezultati true   OK
Voucher      0 centë  pritet false  rezultati false  OK
Voucher     -1 centë  pritet false  rezultati false  OK
Shkelje në rastet e provuara 2
Student2 me kupon, 0,01 €  DECLINED, vende të lira 1
Rezervime 0, SMS 0
Exception in thread "main" java.lang.AssertionError: Kontrata e pagesës
	at lab.LspLab.check(LspLab.java:15)
	at lab.LspLab.main(LspLab.java:70)
```

Dy hyrjet me SHKELJE janë **Voucher me 1 cent** dhe **Voucher me 99 cent**.
Si pasojë, Student2 me planin GRANT (1 cent) merr `DECLINED`, vendi mbetet i lirë dhe nuk ruhet rezervim.

## Korrigjimi

Vetëm te `Voucher.java` (testet nuk u ndryshuan):

```diff
-        return cents >= 100;
+        return cents > 0;
```

## Dalja PAS korrigjimit

```text
Java Advanced   100,00 €   1 vend i lirë
CONFIRMED   Student1, Java Advanced u konfirmua për 90,00 €
Student2   FULL   vende të lira 0
Card      9000 centë  pritet true   rezultati true   OK
Card         1 centë  pritet true   rezultati true   OK
Card        99 centë  pritet true   rezultati true   OK
Card       100 centë  pritet true   rezultati true   OK
Card         0 centë  pritet false  rezultati false  OK
Card        -1 centë  pritet false  rezultati false  OK
Voucher   9000 centë  pritet true   rezultati true   OK
Voucher      1 centë  pritet true   rezultati true   OK
Voucher     99 centë  pritet true   rezultati true   OK
Voucher    100 centë  pritet true   rezultati true   OK
Voucher      0 centë  pritet false  rezultati false  OK
Voucher     -1 centë  pritet false  rezultati false  OK
Shkelje në rastet e provuara 0
Student2 me kupon, 0,01 €  CONFIRMED, vende të lira 0
Rezervime 1, SMS 1
```

Shkelje 0. Student2 me kupon merr `CONFIRMED`, vendet e lira bëhen 0, ruhet 1 rezervim dhe dërgohet 1 SMS.

## Arsyetimi për LSP

Klienti është `ReservationService`. Ai e thërret `payment.charge(total)` dhe e merr rezultatin si garanci:
`true` për çdo shumë pozitive dhe `false` për zero e vlera negative. Kjo është kontrata e `PaymentPort`
në simulim, dhe kompajleri nuk e kontrollon, sepse tipi `boolean` nuk thotë asgjë për kushtet.

`Card` e respekton kontratën. `Voucher` shtonte një **parakusht më të fortë** (minimumi 100 cent) që klienti
nuk e njeh. Kështu `Voucher` nuk ishte i zëvendësueshëm me `Card`: një shumë e vlefshme si 1 cent, që e llogarit rregulli
i bursës, refuzohej dhe rezervimi dështonte, edhe pse tarifa ishte e saktë. LSP kërkon që nëntipi të mos forcojë
parakushtet dhe të mos dobësojë postkushtet. Zgjidhja ishte heqja e kufirit të fshehur nga `Voucher`.
Nëse një ofrues real ka vërtet minimum, ai duhet të modelohet haptas në kontratë (p.sh. rezultat me arsyen e refuzimit)
dhe jo me `instanceof Voucher` te `reserve`, që do të ishte i brishtë.

Testi `checkContract` përdor të njëjtën listë hyrjesh për të dy ofruesit, prandaj zbulon dallimin
pa e njohur klasën konkrete.

## Rast shtesë kufitar

Provuam vlerat ekstreme të `int` me të dy ofruesit (kontroll jashtë repos, me të njëjtin rregull `c > 0`):

| Shuma (cent) | Pritet | Card | Voucher |
|---:|:---:|:---:|:---:|
| 2147483647 (`Integer.MAX_VALUE`) | true | true | true |
| -2147483648 (`Integer.MIN_VALUE`) | false | false | false |
| 2 | true | true | true |

Të dy ofruesit sillen njësoj edhe në skajet e tipit `int`, kështu që `Voucher` tani është i zëvendësueshëm me `Card`.
