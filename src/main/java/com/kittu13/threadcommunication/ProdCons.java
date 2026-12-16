package com.kittu13.threadcommunication;

public class ProdCons {
    public static void main(String[] args) {
        SharedResource buffer = new SharedResource(3);
        Thread producer = new Thread(() -> {
            for(int i=0;i<6;i++){
                buffer.produce(i);
            }
        });

        Thread consumer = new Thread(() -> {
            for(int i=0;i<6;i++){
                buffer.consume();
            }
        });

        producer.start();
        consumer.start();
//        canConstruct("aa", "aab");
    }

    public static boolean canConstruct(String r, String m) {
        int[] aps = new int[26];
        for(int i=0;i<m.length();i++){
            char c = m.charAt(i);
            aps[c-'a']++;
        }
        for(int j=0;j<r.length();j++){
            char c = r.charAt(j);
            if(aps[c-'a'] == 0){
                return false;
            }
            aps[c-'a']--;
        }

        return false;
    }

    public static int titleToNumber(String columnTitle) {
        double  ans = 0;
        for(int i=columnTitle.length()-1;i>=0;i--){
            ans = ans + Math.pow(26,i)*(columnTitle.charAt(i)-'A'+1);
        }
        return (int)ans;
    }


}
