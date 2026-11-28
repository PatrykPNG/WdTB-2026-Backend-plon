package pl.wsb.plon.gardener.repository;

/**
 * LAB 04 · P3: projekcja, czyli jeden wiersz zestawienia „ogród → liczba działkowców, suma m²”.
 * Spring Data wypełnia gettery wartościami aliasów z zapytania (as gardenName → getGardenName()).
 */
public interface GardenStats {

    // a.name as gardenName
    String getGardenName();

    // count(g) as gardeners → count zwraca long
    long getGardeners();

    // sum(g.plotAreaM2) as totalAreaM2 → sum po polu Integer zwraca Long
    Long getTotalAreaM2();
}
