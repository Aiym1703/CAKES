package factorymethod;
public class StrawberryCakeFactory implements CakeFactory {
    public Cake createCake() {
        return new StrawberryCake();
    }
}
