package bj_Bronze;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class B_2920 {
    public static void main (String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        String[] input=br.readLine().split(" ");
        boolean ox = true;

        if(input[0].equals("1")){
            int x=1;
            for(int i=0;i<8; i++){
                if (!input[i].equals(x+++"")){
                    ox=false;
                }

            }
            bw.append(ox ? "ascending" : "mixed");

        }else if (input[0].equals("8")){
             int x=8;
            for(int i=0;i<8; i++){
                if (!input[i].equals(x--+"")){
                    ox=false;
                }

            }
            bw.append(ox ? "descending" : "mixed");
        }else{
            bw.append("mixed");
        }

        bw.flush();
    }
}
