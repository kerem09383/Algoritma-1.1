def dogrusal_arama(liste, aranan):
    for indeks, eleman in enumerate(liste):
        if eleman == aranan:
            return indeks
    return -1


sayilar = [14, 27, 3, 9, 42, 18]
hedef = 9

sonuc = dogrusal_arama(sayilar, hedef)
print("Bulunan indeks:" if sonuc != -1 else "Bulunamadı", sonuc if sonuc != -1 else "")
