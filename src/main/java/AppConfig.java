import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;

@Configuration
public class AppConfig {

    @Bean(name = "helloworld")
    public HelloWorld helloWorldBean() {
        HelloWorld helloWorld = new HelloWorld();
        helloWorld.setMessage("Hello from Spring IoC Container!");
        return helloWorld;
    }

    @Bean(name = "cat")
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public Cat catBean() {
        Cat cat = new Cat();
        cat.setName("Barsik");
        return cat;
    }
}