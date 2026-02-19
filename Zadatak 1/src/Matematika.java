public class Matematika {
    public static double RezultatStepenovanja(double broj, int stepen)
    {
        double rezultat = 1;
        if (stepen < 0)
        {
            for (int i = 0; i < Math.abs(stepen); i++)
            {
                rezultat = rezultat / broj;
            }
        }
        else if (stepen > 0)
        {
            for (int i = 0; i < stepen; i++)
            {
                rezultat = rezultat * broj;
            }
        }
        return rezultat;
    }
}
