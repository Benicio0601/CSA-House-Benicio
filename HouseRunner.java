public class HouseRunner
{
    public static void main(String[] args)
    {
        
        //create 3 house objects (one with default values)
        House L_N = new House();
        House house1 = new House("1 Worlds Fair Park Dr, Knoxville, TN 37902", true, 60, 14);
        House house2 = new House("999 Worlds Fair Park Dr, Knoxville, TN 37902", true, 3, 999999);
        //compare two houses to each other and print the result
        System.out.println("Houses 1 and 2 are equal to each other? "+house1.equals(house2));
        //print one of the houses' instance variables
        System.out.println(L_N.getAddress());
        //change an instance variable for one of the houses
        house2.setSale(false);
        //print one of the houses' descriptions
        System.out.println(house2);
    }
}

/* Question 1: Methods and Control Structures—
* You’ll be asked to write program code to create objects
* of a class and call methods, and satisfy method specifications
* using expressions, conditional statements, and iterative statements.
*/

/* Question 2: Class Design— 
* You’ll be asked to write program code to define
* a new type by creating a class and satisfy method
* specifications using expressions, conditional statements,
* and iterative statements. 
*/