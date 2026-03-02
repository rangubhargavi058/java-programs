public class Car4 extends Vehicle4 {
void display() {
System.out.println(this.model+" "+this.brand+" "+this.type+" "+this.color);
}
public static void main(String[] args) {
Car4 c1 = new Car4();
c1.display();
c1.honk();
}
}
