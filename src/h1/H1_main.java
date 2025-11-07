package h1;

public class H1_main {
    public static void main(String[] args) {
        double guthaben, monEingang;
        int rating;
        boolean warnhinweis, negativ;

        guthaben = -1;
        monEingang = 0;
        rating = -2;
        warnhinweis = false;
        negativ = false;

        if(guthaben < 0){
            negativ = true;
        } else{
            negativ = false;
        }

        if(guthaben > 0){
            rating = rating + 3;
        }

        if(guthaben == 0){
            rating = rating + 2;
        }

        if(guthaben < 0 && Math.abs(monEingang) >= Math.abs(guthaben)){
            rating = rating + 1;
        }

        if(guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben)){
            rating = rating - 1;
        }

        if(guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben) && rating < 0){
            warnhinweis = true;
        } else{
            warnhinweis = false;
        }

        // System.out.println("Negativ: " + negativ + " Warnhinweis: " + warnhinweis + " rating: " + rating);
    }
}
