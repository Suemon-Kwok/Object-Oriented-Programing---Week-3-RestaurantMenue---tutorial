/*
Object oriented programming Lab 3 question 3

Complete the RestaurantMenue class by
1.	Declaring the String itemName instance variable
2.	Declaring souble price instance variable
3.	Declaring String category instance variable 
4.	Writing the constructor method with input parameters for itemName, price and category
5.	Writing the method priceForTwo to display the price for two persons
Complete the main method by
1.	Using new to create two instance of RestaurantMenue with the constructor: RestaurantMenue("Grilled Salmon", 16.99, "Main") and RestaurantMenue("Chocolate Cake" , 6.49, "Dessert") 
2.	Printing the instance variables for each RestaurantMenue instance
3.	Printing the return value for the priceForTwo() method on each RestarurantMenue instance
4.	For example:
Test	Result
RestaurantMenue rm = new RestaurantMenue("Grilled Salmon", 16.99, "Main");
rm.category= "X";
System.out.println(rm.category);	X
RestaurantMenue.main(new String[]{})	Item Name = Grilled Salmon
Price = 16.99$
Category = Main
Price for Two Persons = 33.98$
Item Name = Chocolate Cake
Price = 6.49$
Category = Dessert
Price for Two Persons = 12.98$

RestaurantMenue rm= new RestaurantMenue("Chocolate Cake" , 6.49, "Dessert");
rm.price= 6.49;
System.out.println(rm.price);	6.49


public class RestaurantMenue
{
    //declare instance variables here
    
    public static void main(String[] args)
    {
        // Creating instances of RestaurantMenue
        
        // Printing instance variables and price for two persons for food1
        
        // Printing instance variables and price for two persons for food2
        
        //print in standard output formatting
        // Item Name = 
        // Price = 
        // Category = 
        // Price for Two Persons = 
        
    }

}
*/

public class RestaurantMenue {
    // Declare instance variables
    String itemName;
    double price;
    String category;

    // Constructor method with input parameters for itemName, price, and category
    public RestaurantMenue(String itemName, double price, String category) {
        this.itemName = itemName;
        this.price = price;
        this.category = category;
    }

    // Method to calculate price for two persons
    public double priceForTwo() {
        return 2 * price;
