import java.util.*;
class Tracker{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your buying price per share:");
        double buy=sc.nextDouble();
        int day=1;
        double close;
        double[] weekly=new double[7];
        for(int i=0;i<weekly.length;i++){
            System.out.println();
            System.out.println("Enter the closing price for the day"+day);
            close=sc.nextDouble();
            double profit=close-buy;
            weekly[i]=profit;
            
            if(profit>0){
                System.out.printf("After day"+day+"you gained profit of %.2f",profit);

            }
            else if(profit<0){
                System.out.printf("After day"+day+"you incurred a loss of %.2f",profit);

            }
            else{
                System.out.printf("After day"+day+"you have no profits or loss");

            }
            day++;
        }
        double weeklyearnings=0.0;
        for(int j=0;j<weekly.length;j++){
            System.out.println();
            System.out.printf("your earning on day "+j+"is %.2f",weekly[j]);
            weeklyearnings+=weekly[j];
        }
        System.out.printf("Total Weekly earnings= %.2f",weeklyearnings);

    }
}