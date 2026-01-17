//Q- print the give pattern.
// *
// **
// ***
// ****


 package pattern;

// public class pattern {
//     public static void main(String[] args) {
//         for(int line = 1; line<=4; line++){
//             for(int star= 1; star<=line; star++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }





//Q- print inverted start.
// package pattern;

// public class pattern {

//     public static void main(String[] args) {
//         int n = 10;
//         for(int i = 1; i<=n; i++){
//             for(int star=1; star<=n-i+1; star++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
        
//     }
// }




//Q- Print the half piramid pattern.
// 1
// 12
// 123
// 1234
//ans---

// public class pattern {

//     public static void main(String[] args) {
//         int n = 4;
//         for(int line = 1; line<=n; line++){
//            for(int number= 1; number<=line; number++){
//             System.out.print(number);
//            }System.out.println();
//         }
//     }
// }




//Q- print the character pattern.
//A
//BC
//DEF
//GHIJ
//ans----
// public class pattern {

//     public static void main(String[] args) {
//         int n = 4;
//         char ch= 'A';

//         for(int line= 1; line<=n; line++){
//             for(int chars= 1; chars<=line; chars++){
//                 System.out.print(ch);
//                 ch++;
//             }
//             System.out.println();
//         }
//     }
// }




//Q- print hallow rectangle patter ----------------

// public class pattern {

//     public static void hallow_rectangle(int totRows , int totColl){
//         for(int i = 1; i <= totRows; i++){     //outer loop for rows

//             for(int j=1; j <= totColl ; j++){      //inner - clumns
//                 if(i==1||i==totRows || j==1 || j== totColl){
//                     //boundary cells
//                     System.out.print("*");

//                 }else{
//                     System.out.print(" ");
//                 }
//             }
//             System.out.println();
//         }
//     }
//     public static void main(String[] args) {
//         hallow_rectangle(5, 5);
        
//     }
// }





//Q INVERTED AND HALF PURAMID---------------
//       *
//      **
//     ***
//    ****
// public class pattern {
 
//     public static void inverte_Halfpy(int n){
//         for(int i = 1; i<=n; i++){ //outer loops
//               //for space
//               for(int j = 1; j<= n-i; j++){
//                 System.out.print(" ");
//               }
//               //for stars
//               for( int j= 1 ; j<= i; j++){
//                 System.out.print("*");
//               }

//               System.out.println();
//         }
//     }
//     public static void main(String[] args) {
//         inverte_Halfpy(9);
//     }
// }




//Q INVERTED HALF-PYRAMID WITH NUMBER--------
// 12345
// 1234
// 12
// 1

// public class pattern {
    
//     public static void inver_HalfpyNo(int n){
//         for(int i = 1; i<= n; i++){ // outer loop
//             for(int j = 1 ; j<= n-i+1; j++){  //inner loop
//                 System.out.print(j+" ");      //value to be printed
//             }
//             System.out.println();     // next line
//         }
//     }
//     public static void main(String[] args) {
//         inver_HalfpyNo(5);
//     }
// }




//Q- FLOYDS TRINGLE--------------
//1
//2 3
//4 5 6
//7 8 9 10
//11 12 13 14 15


// public class pattern {
   
//      public static void floyd_Triangle(int n){
//         //counter
//         int counter = 1;
//         for(int i= 1; i<= n; i++){
//             for(int j=1; j<= i; j++){
//                 System.out.print(counter+" ");
//                 counter++;
//             }
//             System.out.println();
//         }
//      }
//     public static void main(String[] args) {
//         floyd_Triangle(5);
//     }
// }



//Q 0-1 triangle-----------------
//0
//01
//101
//0101
//10101

// public class pattern {
 
//     public static void zero_one_triangle(int n){
//         for(int i = 1 ; i<= n; i++){
//             for(int j= 1; j<=i; j++){
//                 if((i+j) % 2 == 0){
//                     System.out.print(1);
//                 }else{
//                     System.out.print(0);
//                 }
//             }
//             System.out.println();
//         }

//     }
//     public static void main(String[] args) {
//         zero_one_triangle(5);
//     }
// }


//Q BUTTERFLY PATTERN----------------

//  public class pattern {
 
//     public static void butterfly(int n){
//         //first half
//         for(int i = 1; i<= n; i++){  //outer loops
//             //stars - i
//          for(int j =1 ; j<=i ; j++){
//             System.out.print("*");
//          }
//             //space - 2*n-i
//             for(int j= 1; j<=2*(n-i); j++){
//                 System.out.print(" ");
//             }

//             //stars - i
//              for(int j= 1; j<=i; j++){
//                 System.out.print("*");
//              }
//              System.out.println();
//         }
//         //2nd half
//         for(int i = n; i>=1; i--){
//                //stars - i
//          for(int j =1 ; j<=i ; j++){
//             System.out.print("*");
//          }
//             //space - 2*n-i
//             for(int j= 1; j<=2*(n-i); j++){
//                 System.out.print(" ");
//             }

//             //stars - i
//              for(int j= 1; j<=i; j++){
//                 System.out.print("*");
//              }
//              System.out.println();
//         }
//     }
//     public static void main(String[] args) {
//         butterfly(4);
//     }
//  }




//Q - solid rhombus --------------------
//       *****
//      *****
//     *****
//    *****
//   *****

// public class pattern {

//     public static void solid_Rhombus(int n){
//         for(int i = 1; i<= n; i++){
//             //spaces
//             for(int j =1; j<=n-i; j++) {
//                 System.out.print(" ");
//             }
//             for(int j= 1; j<= n; j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
//     public static void main(String[] args) {
//         solid_Rhombus(5);
//     }
// }





//Q HOLLOW RHOMBUS -----------------

//    public class pattern {
   
//        public static void hollw_Rhombus(int n){
//         for(int i = 1; i<= n; i++){
//             //space
//             for(int j= 1; j<=n-i; j++){
//                 System.out.print(" ");
//             }

//             //hollow rhombus
//             for(int j=1; j<=n; j++){
//                 if(i==1||j==1||i==n||j==n){
//                     System.out.print("*"+" ");
//                 }else{
//                     System.out.print(" "+" ");
//                 }
//             }
//             System.out.println();
//         }
//        }
//     public static void main(String[] args) {
//         hollw_Rhombus(5);
//     }
//    }



//Q DIAMOND PATTER

public class pattern {

    public static void diamond(int n){
        for(int i=1; i<=n; i++){ //outer loop
            //space
            for(int j= 1; j<=n-i; j++){
                System.out.print(" ");
            }
            //star
            for(int j =1; j<=(2*i)-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        //second half
        for( int i = n; i>=1; i--){
             //space
            for(int j= 1; j<=n-i; j++){
                System.out.print(" ");
            }
            //star
            for(int j =1; j<=(2*i)-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        diamond(5);
    }
}