import java.io.*;
import java.util.*;
public class nextround {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int y = Integer.parseInt(st.nextToken());
        int z = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        int h=0;
        int[] a = new int[y];
        for(int i=0;i<y;i++){
            a[i] = Integer.parseInt(st.nextToken());
        }
        for(int i=0;i<y;i++){
            if(a[i]>=a[z-1] && a[i]>0){
                h++;
            }
        }
        pw.print(h);
        pw.flush();
    }
}
