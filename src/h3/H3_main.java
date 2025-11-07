package h3;

public class H3_main {
    public static void main(String[] args) {
        int max = 5;
        int fix = 4;
        int wartend = 222;
        boolean istVoll = false;

        if(fix < max){
            if(max - fix >= wartend){
                fix = fix + wartend;
                wartend = 0;
                if(fix == max){
                    istVoll = true;
                }
            } else{
                wartend = wartend - (max - fix);
                fix = max;
                istVoll = true;
            }
        } else{
        istVoll = true;
        }

        // System.out.println("fix: " + fix + " wartend: " + wartend + " istVoll: " + istVoll);
    }
}
