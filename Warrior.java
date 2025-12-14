class Warrior extends Character implements Actionable {

    public Warrior(String name) {
        super(name, 120);
    }

    @Override
    public int attack() {
        return 12;
    }

    @Override
    public int ability() {
        return 18;
    }

    public int defend() {
        return 6;
    }

    @Override
    public int chooseAction(int action) throws InvalidActionException {
        switch (action) {
            case 1: return attack();
            case 2: return -defend();
            case 3: return ability();
            default: throw new InvalidActionException("Неверное действие!");
        }
    }
}