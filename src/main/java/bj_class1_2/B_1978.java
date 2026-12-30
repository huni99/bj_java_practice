package bj_class1_2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;

public class B_1978 {
    public static void main (String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int count =Integer.parseInt(br.readLine());

        int nums[] = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
        int result = 0;
        for(int i=0; i<count; i++){
            if (nums[i]==1){
                continue;
            }
            int div = 0;
            for(int j=1; j<nums[i]+1; j++){
                if(nums[i]%j==0){
                    div++;
                }
            }
            if(div==2){
                result++;
            }
        }

        bw.append(result+"");
        bw.flush();

    }
}
