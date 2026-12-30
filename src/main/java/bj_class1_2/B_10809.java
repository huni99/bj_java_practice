package bj_class1_2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class B_10809 {
    public static void main(String[] grgs)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        String word = br.readLine();

        //알파벳 채울 배열
        List<Character> arr = new ArrayList<>();
        //출력할 배열
        int[] result= new int[26];
        //초기 -1로 초기화
        Arrays.fill(result,-1);


        for(int i=0; i<26; i++){
            arr.add((char)('a'+i));
        }

        for(int i=0; i<word.length();i++){
            int index= arr.indexOf(word.charAt(i));
            if(result[index] ==-1) {
                result[index] = i;
            }

        }

        for(int a :result ){
            bw.append(a+" ");
        }
        bw.flush();






    }
}
