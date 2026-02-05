package mallsystem;

public class Mall{
    private String mallName;
    private Customer customer;

    public Mall(String mallName, Customer customer){
        this.mallName = mallName;
        this.customer = customer;
    }

    public void operate(){

        System.out.println("Welcome to " + mallName);
        customer.checkout();
    } 
}