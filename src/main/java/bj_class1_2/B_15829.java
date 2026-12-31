package bj_class1_2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;

public class B_15829 {
    public static void main(String[] args )throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int count = Integer.parseInt(br.readLine());
        long[] array = Arrays.stream(br.readLine().split("")).mapToLong(str -> str.charAt(0)-'a' + 1).toArray();
        long result=0;
        long pow = 1;
        for(int i=0;i<count; i++){
            result += array[i]*pow;
            pow = pow*31%1234567891;

        }
        bw.append(result+"");
        bw.flush();






    }

}
