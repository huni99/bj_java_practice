package bj_class1_2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;


public class B_25304 {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int amount = Integer.parseInt(br.readLine());
        int count = Integer.parseInt(br.readLine());
        String[] element =null;
        List<Integer> elementArray = new ArrayList<>();

        for(int i=0; i< count ; i ++){
            element=br.readLine().split(" ");
            elementArray.add(Integer.parseInt(element[0])*Integer.parseInt(element[1]));
        }
        for (int ele : elementArray){
            amount-=ele;
        }
        if(amount==0){
            bw.append("Yes");
        }else{
            bw.append("No");
        }
        bw.flush();
        bw.close();
        br.close();


    }
}
