import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        HelloWorld hw1 = context.getBean("helloworld", HelloWorld.class);
        HelloWorld hw2 = context.getBean("helloworld", HelloWorld.class);
        Cat cat1 = context.getBean("cat", Cat.class);
        Cat cat2 = context.getBean("cat", Cat.class);
        System.out.println("HelloWorld beans are the same? " + (hw1 == hw2)); // true
        System.out.println("Cat beans are the same? " + (cat1 == cat2));       // false
    }
}