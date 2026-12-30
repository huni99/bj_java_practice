package bj_class1_2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class B_2292 {
    public static void main (String[]args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw= new BufferedWriter(new OutputStreamWriter(System.out));

        int num =Integer.parseInt(br.readLine());

        int bee = 1;
        int depth=1;
        while(true){
            if(num<=bee){
                break;
            }
            bee+=6*depth;
            depth++;
        }

        bw.append(depth+"");
        bw.flush();
    }
}
