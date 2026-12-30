package bj_class1_2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.HashSet;
import java.util.Set;

public class B_3052 {
    public static void main (String[]args) throws Exception{

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        Set<Integer> set = new HashSet<>();
        for(int i=0;i<10;i++){

            set.add(Integer.parseInt(br.readLine().trim())%42);
        }

        bw.append(set.size()+"");
        bw.flush();


    }
}
