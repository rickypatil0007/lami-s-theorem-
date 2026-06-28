     
    import java.util.Scanner; 
    public class EM{
        public static void main(String[]args){
        double alpha,beta,gamma;
        System.out.println("---------------------------------------------------------");
        System.out.println("           LAMIS THEOREM SETUP & FREE BODY DIAGRAM       ");
        System.out.println("---------------------------------------------------------");
        Scanner a=new Scanner(System.in);
        System.out.println("Enter weight of P(in gm):");
        double p=a.nextDouble();
        System.out.println("Enter weight of Q(in gm): ");
        double q=a.nextDouble();
        System.out.println("Enter weight of R(in gm):");
        double r=a.nextDouble();   
        double pf=(p/1000)*9.81;
        double qf=(q/1000)*9.81;
        double rf=(r/1000)*9.81;
        System.out.println("Force P(in N)="+pf);
        System.out.println("Force Q(in N)="+qf);
        System.out.println("Force R(in N)="+rf);
        System.out.println("Enter angle Alpha (between Q and R):");
         alpha=a.nextDouble();
        System.out.println("Enter angle Beta  (between P and R):");
         beta=a.nextDouble();
        System.out.println("Enter angle Gamma (between P and Q):");
         gamma=a.nextDouble(); 
        if(0<alpha && alpha<180 && 0<beta && beta<180 && 0<gamma && gamma<180 && alpha+beta+gamma==360){   
        double sa=Math.sin(Math.toRadians(alpha));
        double sb=Math.sin(Math.toRadians(beta));
        double sg=Math.sin(Math.toRadians(gamma));
        System.out.println("Sin(Alpha)="+sa);
        System.out.println("Sin( Beta)= "+sb);
        System.out.println("Sin(gamma)= "+sg);
        System.out.println("Observed Resultant="+rf);
        double calculatedR=Math.sqrt(pf*pf+qf*qf+2*pf*qf*Math.cos(Math.toRadians(gamma)));
        System.out.println("Calculated Resultant="+calculatedR);
        double diff = calculatedR - rf;
        System.out.println("Difference between calculated and observed Resultant="+diff);
        double error=(diff/calculatedR)*100;
        System.out.println("% Error="+error+ "%");
        a.close();
        System.out.println();
        System.out.println("Observation Table:");
        System.out.println("|-----------------------------------------------------|-------------------------------|");
        System.out.println("|                       PRO 1                         |            PRO 2              |");
        System.out.println("|--------------|-----------------|--------------------|-------------------------------|");
        System.out.println("|  Force(N)    |Angle (degrees)  | Sine of Angle      | Calculated Ratio              |");
        System.out.println("|--------------|-----------------|--------------------|-------------------------------|");
    System.out.printf("|P=%-12.3f|Alpha=%-11.1f|sin(Alpha)=%-9.4f|P/sin(Alpha)=%-18.3f|\n", pf, alpha, sa, pf/sa);
        System.out.println("|--------------|-----------------|--------------------|-------------------------------|");
    System.out.printf("|Q=%-12.3f|Beta=%-12.1f|sin(Beta)=%-10.4f|Q/sin(Beta)=%-19.3f|\n", qf, beta, sb, qf/sb);
        System.out.println("|--------------|-----------------|--------------------|-------------------------------|");
    System.out.printf("|R=%-12.3f|Gamma=%-11.1f|sin(Gamma)=%-9.4f|R/sin(Gamma)=%-18.3f|\n", rf, gamma, sg, rf/sg);
        System.out.println("|--------------|-----------------|--------------------|-------------------------------|");

      System.out.println();

        System.out.println("|--------------------------------------------------------------------------|");
        System.out.println("|                                 PRO 3                                    |");
        System.out.println("|--------------|----------------|----------------|-------------------------|");
        System.out.println("|Observed R(N) | Calculated R(N)|   Difference   |         % Error         |");
        System.out.println("|--------------|----------------|----------------|-------------------------|");
    System.out.printf("| %-13.3f| %-15.3f| %-15.4f| %-24.3f|\n", rf, calculatedR, diff, error);
        System.out.println("|--------------|----------------|----------------|-------------------------|");
        }
        else{
           System.out.println("Invalid Input Of Angles.");
        }
    }
}