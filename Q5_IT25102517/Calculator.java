public class Calculator{

    public static void main(String []args){

        int equation1 = square(add(multiply(3,4) , multiply(5,7)));
        int equation2 = add(square(add(4,7)), square(add(8,3)));

        System.out.println("Answer for the Expresion 01 : " + equation1); //(3×4 + 5×7)²
        System.out.println("Answer for the Expresion 02 : " + equation2); //(4+7)² + (8+3)²
    }

    public static int add(int a, int b){ //Creating a method to add two numbers
        return a+b;
    }

    public static int multiply(int a, int b){ //Creating a method to multiply two numbers
        return a*b; 
    }

    public static int square(int a){ //Creating a method to find a number of a square 
        return a*a;
    }
}