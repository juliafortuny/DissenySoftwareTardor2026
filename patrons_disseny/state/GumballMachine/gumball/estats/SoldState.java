package estats;

import gumball.GumballMachine;

public class SoldState implements State {
    GumballMachine gumballMachine;

    public SoldState(GumballMachine gumballMachine) {
        this.gumballMachine = gumballMachine;
    }

    @Override
    public String insertQuarter() {
        return "You can't insert another quarter";
    }

    @Override
    public String ejectQuarter() {
        return "You can't eject a quarter, you've already turned the crank";
    }

    @Override
    public String turnCrank() {
        return "You can't turn the crank, you've already turned it";
    }

    @Override
    public String dispense() {
        gumballMachine.setState(gumballMachine.getNoQuarterState());
        return "A gumball comes rolling out the slot";
    }

    public String toString() {
        return "delivering a gumball";
    }
}
