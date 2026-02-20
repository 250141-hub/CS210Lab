//import java.util.Scanner;
//Scanner scanner=new Scanner(System.in);

//Problem1
//void main(){
//    double cappuccino = scanner.nextDouble();
//    double muffin = scanner.nextDouble();
//    double subtotal = (cappuccino*4.50+muffin*3.00);
//    double total = subtotal+(subtotal/100)*8+5.00;
//    System.out.println(total);
//}

//Problem2
//void main(){
//    double distance = scanner.nextDouble();
//    double flconsume = 8.5;
//    double flprice = 12500;
//
//    double flneeded = distance/100*8.5;
//    double cost = flneeded*flprice;
//    System.out.println(flneeded+" l fuel needed");
//    System.out.println(cost+" sum");
//}

//Problem3
//void main(){
//    int totalseconds = scanner.nextInt();
//    int hours = totalseconds/3600;
//    totalseconds = totalseconds%3600;
//    int minutes = totalseconds/60;
//    int seconds = totalseconds%60;
//    System.out.println(hours+" hours, "+minutes+" minutes, "+seconds+" seconds.");
//}

//Problem4
//void main(){
//    int age = scanner.nextInt();
//    if (age>0 && age<=12){
//        System.out.println("$"+7);
//    } else if (age >=13 && age<=17) {
//        System.out.println("$"+10);
//    } else if (age>=18 && age<=64) {
//        System.out.println("$"+15);
//    } else if (age>=65) {
//        System.out.println("$"+10);
//    } else {
//        System.out.println("Wrong age");
//    }
//}

//Problem5
//void main(){
//    int year = scanner.nextInt();
//    if (year%400 == 0 || year%4 == 0 && year%100 != 0){
//        System.out.println("Leap Year");
//    }
//    else {
//        System.out.println("Not a Leap Year");
//    }
//}

//Problem6
//void main(){
//    double weight = scanner.nextDouble();
//    if (weight<=2 && weight>0){
//        System.out.println("$"+5.00);
//    } else if (weight >2 && weight<=10) {
//        System.out.println("$"+10.00);
//    } else if (weight>10) {
//        double rmnweight = weight-10;
//        System.out.println("$"+(10+rmnweight*2));
//    } else {
//        System.out.println("Wrong input");
//    }
//}

//Problem7
//void main(){
//    for (int i=0; i<4; i++){
//        if (i<3) {
//            int password = scanner.nextInt();
//            if (password == 1234) {
//                System.out.println("Access Granted");
//                break;
//            } else if (i<2){
//                System.out.println("Try again");
//            }
//        } else {
//            System.out.println("Account Locked");
//        }
//    }
//}

//Problem8
//void main(){
//    double population = scanner.nextInt();
//    double doublepopulation = population*2;
//    int year = 0;
//    while (population<doublepopulation){
//        population = population*1.05;
//        year += 1;
//        System.out.println("Year "+year+": "+(int)population);
//    }
//    System.out.println("It will take "+year+" years to double.");
//}

//Problem9
//void main(){
//    for (int number=1; number<51; number++){
//        if (number%3==0 && number%5==0){
//            System.out.println("FizzBuzz");
//        } else if (number%3==0) {
//            System.out.println("Fizz");
//        } else if (number%5==0) {
//            System.out.println("Buzz");
//        } else {
//            System.out.println(number);
//        }
//    }
//}