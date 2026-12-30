package bj_class1_2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.*;

public class B_2480 {

    public static void main (String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        String[] input = br.readLine().split(" ");
        Set<String> basket = new HashSet<>();
        int result = 0;
        for(String ar : input){
            if(!basket.add(ar)){
              result = Integer.parseInt(ar);
            }
        }
        int count = basket.size();
        List<String> arraylist = new ArrayList<>(basket);
        switch (count){
            case 1 :
                 bw.append(""+(10000+result*1000));
                break;
            case 2 :
                bw.append(""+(100*result+1000));
                break;
            case 3 :
                int r = basket.stream().mapToInt(Integer::parseInt).max().getAsInt();
                bw.append(""+(r*100));
                break;
        }
        bw.flush();
        bw.close();
        br.close();

    }
}
