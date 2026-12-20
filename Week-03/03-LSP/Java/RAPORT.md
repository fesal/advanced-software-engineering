# LSP - Pagesa me kupon

Te 1 dhe 99 cent, Card e pranonte pagesen kurse Voucher e refuzonte. Voucher kerkonte te pakten 100 cent, edhe pse sipas kontrates mjafton qe shuma te jete pozitive. Kjo e shkel LSP sepse kur e nderrojme karten me kupon, nje pagese e vlefshme deshton.

E ndryshova kushtin ne cents > 0. Tash Student2 e paguan centin qe i mbetet pas burses dhe e merr vendin e fundit. Zero dhe vlerat negative prape refuzohen.

Si rast shtese i provova 101 cent, nje cent mbi kufirin e vjeter. Te dyja e pranuan pagesen.

## Para

~~~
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
~~~

## Pas

~~~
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
~~~
