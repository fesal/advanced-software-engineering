def full_price(fee):
    return fee


def percent_off(percent):
    def formula(fee):
        return fee * (100 - percent) // 100
    return formula


PLANS = {
    "STANDARD": full_price,
    "STUDENT": percent_off(10),
    "PROFESSOR": percent_off(20),
    "ALUMNI": percent_off(15),
    "STAFF": percent_off(25),
}