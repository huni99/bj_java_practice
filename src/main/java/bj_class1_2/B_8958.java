package bj_class1_2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class B_8958 {

    public static void main (String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int count = Integer.parseInt(br.readLine());

        for(int i=0; i<count ; i++){
            String[] word = br.readLine().trim().split("");
            boolean flag =false;
            int sum =0;
            int cont =0;
            for(int j=0;j<word.length;j++){
             if(word[j].equals("O")){
                 if(!flag){
                     cont=1;
                     sum+=cont;
                     flag=true;
                }else{
                     cont+=1;
                     sum+=cont;
                 }

             }
             else{
                 cont=0;
                 flag=false;
             }


            }
            bw.append(sum+"\n");
        }
        bw.flush();
    }
}
