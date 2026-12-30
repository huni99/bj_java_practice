package bj_class1_2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;

public class B_30802 {
    public static void main (String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int participant =Integer.parseInt(br.readLine());

        String[] Scount = br.readLine().split(" ");
        String[] TPcount = br.readLine().split(" ");

        int[] ScountI = Arrays.stream(Scount).mapToInt(Integer::parseInt).toArray();
        int[] TPcountI =Arrays.stream(TPcount).mapToInt(Integer::parseInt).toArray();

        int Tcount=0,Pcount=0;
        for (int n : ScountI){
            if(n<=TPcountI[0]){
                if (n!=0){
                 Tcount+=1;
                }
            }
            else{
                Tcount+= n/TPcountI[0];
                if(n%TPcountI[0]>0){
                    Tcount+=1;
                }
            }

        }
        bw.append(Tcount+"\n");
        Pcount = participant/TPcountI[1];
        bw.append(Pcount+" ");
        Pcount = (participant% TPcountI[1]);
        bw.append(Pcount+"");
        bw.flush();
    }
}
