from discounts import NoDiscount, PercentDiscount

# ketu regjistrohen planet, per plan te ri shtohet vetem nje rresht
PLANS = {
    "STANDARD": NoDiscount(),
    "STUDENT": PercentDiscount(10),
    "PROFESSOR": PercentDiscount(20),
    "ALUMNI": PercentDiscount(15),
    "STAFF": PercentDiscount(25),
}
