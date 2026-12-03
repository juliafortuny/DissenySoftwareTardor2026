package estats;

import gumball.GumballMachine;

public class HasQuarterState implements State {

    GumballMachine gumballMachine;

    public HasQuarterState(GumballMachine gumballMachine) {
        this.gumballMachine = gumballMachine;
    }

    @Override
    public String insertQuarter() {
        return "You can't insert another quarter";
    }

    @Override
    public String ejectQuarter() {
        gumballMachine.setState(gumballMachine.getNoQuarterState());
        return "Quarter returned";
    }

    @Override
    public String turnCrank() {
        gumballMachine.setState(gumballMachine.getSoldState());
        return "You turned...";
    }

    @Override
    public String dispense() {
        return "No gumball dispensed";
    }

    public String toString() {
        return "waiting for turn of crank";
    }
}
