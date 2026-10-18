import java.io.*;

public class bit {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int n = Integer.parseInt(br.readLine());
        int temp=0;
        String line;
        while(n-->0){
            int x=0;
            line = br.readLine();
            if(line.equals("++X")){
                ++x;
            }
            else if (line.equals("X++")){
                x++;
            }
            else if (line.equals("--X")){
                --x;
            }
            else if(line.equals("X--")){
                x--;
            }
            temp=temp+x;
        }
        pw.print(temp);
        pw.flush();
    }
}