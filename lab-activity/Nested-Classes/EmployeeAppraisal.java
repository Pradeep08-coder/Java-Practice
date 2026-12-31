public class EmployeeAppraisal {
    String name;
    int certs,rating;
    EmployeeAppraisal(String n,int c,int r) {
        name=n;
        certs=c;
        rating=r;
    }
    static class Certification {
        int score(int n) {
            return n*10;
        }
    }
    class OfficerRating {
        int score() {
            return rating*5;
        }
    }
    void displayAppraisal() {
        class Calculator {
            int total() {
                return new Certification().score(certs)+new OfficerRating().score();
            }
        }
        int total=new Calculator().total();
        System.out.println("Employee: "+name+"\nCertifications: "+certs+" score="+new Certification().score(certs)+"\nOfficer rating: "+rating+" score="+new OfficerRating().score()+"\nTotal: "+total);
        Runnable status=new Runnable() {
            public void run() {
                System.out.println("Status: "+(total>=50?"Good":"Needs Improvement"));
            }
        };
        status.run();
    }
    public static void main(String[]a) {
        new EmployeeAppraisal("Arun",4,8).displayAppraisal();
    }
}
