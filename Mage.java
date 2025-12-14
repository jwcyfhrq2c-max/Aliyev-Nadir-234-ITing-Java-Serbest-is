class Mage extends Character {

    public Mage(String name) {
        super(name, 90);
    }

    @Override
    public int attack() {
        return 10;
    }

    @Override
    public int ability() {
        return 20;
    }
}
