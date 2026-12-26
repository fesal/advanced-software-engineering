\# RAPORT · LSP · Rezervimi i kursit Java Advanced



Gjuha: Python



\## Dalja para korrigjimit



```

Student1 CONFIRMED Student2 FULL \[9000]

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



Dy hyrjet me SHKELJE janë Voucher me 1 cent dhe Voucher me 99 centë.



\## Korrigjimi



Ndryshova vetëm `voucher.py`. Testet në `main.py` mbetën të pandryshuara.



```python

\# para

return cents >= 100



\# pas

return cents > 0

```



\## Dalja pas korrigjimit



```

Student1 CONFIRMED Student2 FULL \[9000]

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



\## Arsyetimi për LSP



ReservationService e njeh vetëm PaymentPort. Kontrata thotë që çdo shumë pozitive pranohet, ndërsa zero dhe vlerat negative refuzohen.



Card e respekton këtë kontratë. Voucher shtonte një kusht të fshehur: refuzonte çdo shumë nën 100 centë. Prandaj Voucher nuk mund ta zinte vendin e Card pa ndryshuar sjelljen. Student2, me bursë, duhej të paguante vetëm 1 cent dhe merrte DECLINED.



Gabimi ishte te Voucher, jo te ReservationService. Një kontroll si "nëse është Voucher" brenda reserve() do të ishte i brishtë, sepse shërbimi do të duhej ta njihte çdo ofrues. Pas korrigjimit, të dy ofruesit sillen njësoj për të njëjtat hyrje.



Nëse një kupon real do të kishte minimum 1 €, kjo duhet të shprehet hapur në kontratë, për shembull me një rezultat refuzimi që e shpjegon arsyen, jo duke kthyer false për një shumë që kontrata premton se pranohet.



\## Rast shtesë kufitar: bursë 100% (0 centë)



Regjistrova një plan që kthen 0 centë dhe e provova me të dy ofruesit:



```

Card DECLINED vende 1 rezervime 0 SMS 0

Voucher DECLINED vende 1 rezervime 0 SMS 0

```



Sipas kontratës, 0 centë refuzohet, prandaj të dy ofruesit kthejnë false njësoj. Vendi mbetet i lirë dhe nuk ruhet rezervim. Kjo tregon kufirin e kontratës: një bursë e plotë nuk mund të kalojë përmes pagesës, por do të duhej trajtuar si rast i veçantë para thirrjes së charge.

