package pattern;
//Q- NUMBER PYRAMID-------------------
// public class pattern1 {
//     public static void Number_pyramid(int n){
//         for(int i = 1; i<=n; i++){ //outer loop
//             //space
//             for(int j=1; j<=n-i;j++){
//                 System.out.print(" ");
//             }
//             //number
//             for(int j=1; j<=i; j++){
//                 System.out.print(i +" ");
//             }
//             System.out.println();
//         }
//     }
//     public static void main(String[] args) {
//         Number_pyramid(5);
//     }
// }




//Q-PALINDROMIC PATTERN WITH NUMBERS---------------------------
//       1
//      212
//     32123
//    4321234
//   543212345

public class pattern1 {

    public static void Palin_Num(int n){
        for(int i =1; i<= n; i++){
            for(int j= 1; j<=n-i; j++){
                System.out.print(" ");
            }
            for(int j= i; j>=1; j--){
                System.out.print(j);
            }
            for(int j=  2; j<=i; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Palin_Num(5);
    }
}