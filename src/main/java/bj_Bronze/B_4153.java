package bj_Bronze;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class B_4153 {
    public static void main(String[]args)throws Exception{

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int[] input = new int[3];
        while (true){
            input = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
            Set<Integer> set = Arrays.stream(input).boxed().collect(Collectors.toSet());

            if(set.size()==1 && set.iterator().next()==0){
                break;
            }
            int max=0;
            for(int i =0; i<3; i++){
            if(max<input[i]){
                max=input[i];
            }
            input[i]=input[i]*input[i];

            }
            if(Arrays.stream(input).sum() - max*max*2==0){
                bw.append("right");
            }else{
                bw.append("wrong");
            }
            bw.append("\n");


        }
        bw.flush();
    }
}
