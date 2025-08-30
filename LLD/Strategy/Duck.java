package LLD.Head_First_Design_Patterns.Chapter_1;

public abstract class Duck {
    FlyBehaviour flyBehaviour; // HAS-A relationship with FlyBehaviour (Inheritance is not used here, instead, we use composition to achieve flexibility)
    QuackBehaviour quackBehaviour; // HAS-A relationship with QuackBehaviour
    public Duck() {
    }
    public void performQuack() {
        quackBehaviour.quack(); // Rather than handling the quack behavior itself, the Duck object delegates the responsibility to the object referenced by the quackBehaviour.
    
    }
    public void performFly() {
        flyBehaviour.fly(); // Similarly, the Duck object delegates the flying behavior to the object referenced by the flyBehaviour.
    }
    public abstract void display();
    public void swim() {
        System.out.println("All ducks float, even decoys!");
    }
    public void setFlyBehaviour(FlyBehaviour fb){
        flyBehaviour = fb; // This method allows the Duck object to change its flying behavior at runtime by setting a new FlyBehaviour object.
    }
    public void setQuackBehaviour(QuackBehaviour qb){
        quackBehaviour = qb; // This method allows the Duck object to change its quacking behavior at runtime by setting a new QuackBehaviour object.
    }
}
