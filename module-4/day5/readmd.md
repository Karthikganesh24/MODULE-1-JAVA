# Ex.No:4(D) DESIGN PATTERN  ---- BEHAVIOUR PATTERN

## QUESTION:
Design a program where a Product model stores item info, and the view displays it. Implement a controller to update product price and refresh the view automatically.

## AIM:
To implement the Model View Controller (MVC) Design Pattern in Java to separate data, presentation, and control logic, and to update product details through a controller.

## ALGORITHM :
1. Create a Product model class to store product name, price, and code.
2. Define getter methods to retrieve product details.
3. Create a method to update the product price.
4. Create a ProductView class to display product details.
5. Create a ProductController class to manage communication between the model and view.
6. Implement a method in the controller to update the product price.
7. Refresh the view after updating the price.
8. Read product details and the updated price from the user.
9. Display the product details before and after the price update.	





## PROGRAM:
 ```
import java.util.*;

class Product{
    private String name;
    private double price;
    private String code;
    
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    
    public void setPrice(double price){
        this.price=price;
    }
    public double getPrice(){
        return price;
    }
    
    public void setCode(String code){
        this.code=code;
    }
    public String getCode(){
        return code;
    }
}

class View{
    public void displayProduct(Product pro) {
        System.out.println("--- Product Details ---");
        System.out.println("Name : " + pro.getName());
        System.out.println("Price: " + pro.getPrice());
        System.out.println("Code : " + pro.getCode());
    }
}

class Controller{
    public void realInput(Product pro,Scanner sc){
        String name=sc.next();
        double price=sc.nextDouble();
        String code=sc.next();
        
        pro.setName(name);
        pro.setPrice(price);
        pro.setCode(code);
        
    }
    public void updateInput(Product pro,Scanner sc){
        double price=sc.nextDouble();
        pro.setPrice(price);
    }
    public void display(Product pro){
        View vie=new View();
        vie.displayProduct(pro);
    }
}

class prog{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        
        Controller pcont=new Controller();
        Product pro=new Product();
        pcont.realInput(pro,sc);
        pcont.display(pro);
        
        pcont.updateInput(pro,sc);
        
        pcont.display(pro);
        
    }
}
```


## OUTPUT:

![alt text](image.png)

## RESULT:
Thus, the Model View Controller (MVC) Design Pattern was successfully implemented in Java to store product information, display product details, and update the product price through the controller.