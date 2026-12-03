package estats;

import gumball.*;

public class NoQuarterState implements State {

    GumballMachine gumballMachine;

    public NoQuarterState(GumballMachine gumballMachine) {
        this.gumballMachine = gumballMachine;
    }

    @Override
    public String insertQuarter() {
        gumballMachine.setState(gumballMachine.getHasQuarterState());
        return "You inserted a quarter";
    }

    @Override
    public String ejectQuarter() {
        return "You haven't inserted a quarter";
    }

    @Override
    public String turnCrank() {
        return "You turned but there's no quarter";
    }

    @Override
    public String dispense() {
        return "You need to pay first";
    }

    public String toString() {
        return "waiting for quarter";
    }
}
