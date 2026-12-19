# Raporti per LSP (Python)

## Cka ndodhi kur e ekzekutova programin

Programi i provon dy menyrat e pageses, `Card` dhe `Voucher`, me disa shuma. Kontrata eshte e thjeshte: cdo shume pozitive duhet te pranohet, kurse 0 dhe shumat negative refuzohen.

`Card` i kaloi te gjitha. `Voucher` deshtoi te **1 cent** dhe **99 cent**:

```
Student1 CONFIRMED Student2 FULL [9000]
Card 9000 True True OK
Card 1 True True OK
Card 99 True True OK
Card 100 True True OK
Card 0 False False OK
Card -1 False False OK
Voucher 9000 True True OK
Voucher 1 True False SHKELJE
Voucher 99 True False SHKELJE
Voucher 100 True True OK
Voucher 0 False False OK
Voucher -1 False False OK
Shkelje në rastet e provuara 2
Student2 DECLINED vende 1 rezervime 0 SMS 0
AssertionError: Kontrata e pagesës
```

Per kete arsye edhe Student2 mori `DECLINED`. Bursa ia mbulon 99,99 €, i mbetet vetem 1 cent per te paguar me kupon, por kuponi nuk e pranonte.

## Ku ishte problemi

Te `voucher.py` ishte ky rresht:

```python
return cents >= 100
```

Pra kuponi pranonte vetem shuma nga 100 cent e lart. Kete kufizim interface-i `PaymentPort` nuk e ka, ai premton qe pranohet cdo shume pozitive.

E ndryshova ne:

```python
return cents > 0
```

Testet te `main.py` nuk i preka.

## Pas ndryshimit

```
Student1 CONFIRMED Student2 FULL [9000]
Card 9000 True True OK
Card 1 True True OK
Card 99 True True OK
Card 100 True True OK
Card 0 False False OK
Card -1 False False OK
Voucher 9000 True True OK
Voucher 1 True True OK
Voucher 99 True True OK
Voucher 100 True True OK
Voucher 0 False False OK
Voucher -1 False False OK
Shkelje në rastet e provuara 0
Student2 CONFIRMED vende 0 rezervime 1 SMS 1
```

Nuk ka me shkelje dhe Student2 e rezervon vendin me 1 cent.

## Pse kjo ka te beje me LSP

`ReservationService` punon me `PaymentPort` dhe nuk e di a po paguan me karte apo me kupon. Ai thjesht beson se cdo menyre pagese e mban te njejtin premtim.

`Voucher` e kishte ate metode, por nuk e mbante premtimin, sepse kerkonte me shume se sa lejon interface-i. Prandaj nuk mund ta zevendesonte `Card` pa e ndryshuar sjelljen e programit, dhe pikerisht kjo eshte shkelja e LSP-se.

Gje interesante: me 100 cent te dyja klasat kalonin, keshtu qe gabimi nuk shihej. U zbulua vetem me shuma te vogla si 1 dhe 99. Python nuk e kap kete gabim vete, sepse te dyja klasat kthejne `True` ose `False`. E kapin vetem testet.

## Nje rast shtese kufitar

Provova edhe rastin kur bursa e mbulon **te gjithe** cmimin, pra studenti duhet te paguaje **0 cent**:

```
Student3 DECLINED vende 1 rezervime 0 SMS 0
```

Sipas kontrates, 0 refuzohet, keshtu qe rezervimi nuk behet dhe asgje nuk ndryshon. Teknikisht kjo eshte e sakte, por ne praktike nje student me burse te plote me siguri do te duhej ta merrte vendin.

Kjo nuk rregullohet duke e lene `Voucher` te pranoje 0, sepse atehere prape do ta shkelte kontraten. Me mire eshte qe `ReservationService` te vendose vete: nese shuma eshte 0, te mos e thirre fare pagesen dhe ta konfirmoje rezervimin direkt.
