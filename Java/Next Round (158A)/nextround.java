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
        for(int i=0;i<y;i++){
            int x = Integer.parseInt(st.nextToken());
            if(x<=y && x>=z && x>0){
                h++;
            }
        }
        pw.print(h);
        pw.flush();
    }
}
