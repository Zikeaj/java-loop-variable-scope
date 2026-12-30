public class Program15{
    public static void main(String[] args){
        for (int j=0; j<=2; j++){
            for (int i=1; i<=4; i++){
                System.out.print(i);
            }
            for (int i=0; i<2; i++){            // You can use the same counter variable in 
                System.out.print("Ha");         // a separate for loop if it is initialized 
            }                                   // within each of them and if the for loops 
        }                                       // are not nested.
    }
}
