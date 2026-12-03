import java.util.*;
import java.io.*;
class shoppingbudget{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int budget = 5000;
int total = 0;
while(total < budget){
System.out.println("Enter product name");
String productname = sc.next();
System.out.println("Enter product price");
int price = sc.nextInt();
total = total + price;

}
  System.out.println("Shopping budget reached!");
  System.out.println("Final amount: " + total);


}
}
