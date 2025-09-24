package factorymethod;
public class ChocolateCakeFactory implements CakeFactory {
    public Cake createCake() {
        return new ChocolateCake();
    }
}
