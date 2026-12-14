package star.fourthjose.supernova.misc;

public class RomanNumeralConverter {
    int[] values = {1000,900,500,400,100,90,50,40,10,9,5,4,1};
    String[] equivalent = {"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};

    StringBuilder roman = new StringBuilder();
    public final String ToRoman(int number) {
        int copy = number;
        for (int i = 0; i < values.length; i++) {
            while(copy >= values[i])
            {
                copy -= values[i];
                roman.append(equivalent[i]);
            }
        }

        return roman.toString();
    }
}