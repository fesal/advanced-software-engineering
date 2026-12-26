# Raport LSP — Java

## Para korrigjimit

Kontrolli i kontratës dështoi te `Voucher`:

```text
Voucher 1 cent: pritet true, rezultati false — SHKELJE
Voucher 99 cent: pritet true, rezultati false — SHKELJE
Shkelje në rastet e provuara: 2
Rezervimi me kupon 1 cent: DECLINED, vendet e lira 1
AssertionError: Kontrata e pagesës
```

## Korrigjimi dhe arsyeja

`PaymentPort` pranon çdo shumë pozitive dhe refuzon zero ose shumat negative. `Card` e respektonte këtë kontratë, ndërsa `Voucher` kishte kusht shtesë prej 100 centësh. Prandaj `Voucher` nuk mund të zëvendësonte `Card` pa ndryshuar sjelljen e sistemit. Kushti u ndryshua që kuponi të pranojë çdo shumë mbi zero.

Pas korrigjimit, të gjashtë rastet e kontratës kalojnë për të dy ofruesit. Rezervimi i bursës me pagesë 1 cent konfirmohet, ruhet dhe dërgon njoftim.

## Rast kufitar shtesë

Një rezervim me çmim 0 cent refuzohet. Nuk regjistrohet pagesë apo rezervim, vendi mbetet i lirë dhe nuk dërgohet njoftim. Ky rast verifikohet nga `LspBoundaryTest`.

## Ekzekutimi

Nga dosja `Week-03/03-LSP/Java`:

```bash
javac -encoding UTF-8 -d out "@sources.txt"
java -cp out lab.LspLab
java -cp out lab.LspBoundaryTest
```
