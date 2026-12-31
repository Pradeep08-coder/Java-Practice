import java.io.*;
public class EmployeeSalaryProcessing {
    public static void main(String[]a) {
        String best="";
        double max=-1;
        try(BufferedReader r=new BufferedReader(new FileReader("employees.txt"));BufferedWriter w=new BufferedWriter(new FileWriter("processed_employees.txt"))) {
            String s;
            while((s=r.readLine())!=null) {
                String[]p=s.split(",");
                double b=Double.parseDouble(p[2]),h=b*.2,d=b*.1,g=b+h+d;
                w.write(p[0]+","+p[1]+",HRA="+h+",DA="+d+",Gross="+g);
                w.newLine();
                if(g>max) {
                    max=g;
                    best=p[1];
                }
            }
            System.out.println("Highest gross: "+best+" "+max);
        }
        catch(Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
