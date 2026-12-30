package bj_class1_2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class B_2675 {
    public static void main (String[]args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int count = Integer.parseInt(br.readLine());

        for(int i=0; i<count; i++){
            String[] read = br.readLine().split(" ");
            int repeat = Integer.parseInt(read[0]);
            String str = read[1];
            for(int j=0; j<str.length(); j++){
                for(int k=0;k<repeat;k++){
                    bw.append(str.charAt(j));

                }

            }
            bw.append("\n");

        }
        bw.flush();
        bw.close();
        br.close();



    }
}
