/*
package estats;

import gumball.GumballMachine;

public class WinnerState implements State {
    GumballMachine gumballMachine;

    public WinnerState(GumballMachine gumballMachine) {
        this.gumballMachine = gumballMachine;
    }

    @Override
    public String insertQuarter() {
        return "Please wait, we're already giving you a gumball";
    }

    @Override
    public String ejectQuarter() {
        return "Sorry, you already turned the crank";
    }

    @Override
    public String turnCrank() {
        return "Turning twice doesn't get you another gumball!";
    }

    @Override
    public String dispense() {
        String result = "YOU'RE A WINNER! You get two gumballs for your quarter";
        gumballMachine.releaseBall();
        if (gumballMachine.getCount() == 0) {
            gumballMachine.setState(gumballMachine.getSoldOutState());
        } else {
            gumballMachine.releaseBall();
            if (gumballMachine.getCount() > 0) {
                gumballMachine.setState(gumballMachine.getNoQuarterState());
            } else {
                result += "\nOops, out of gumballs!";
                gumballMachine.setState(gumballMachine.getSoldOutState());
            }
        }
        return result;
    }

    public String toString() {
        return "dispensing two gumballs for your quarter, because YOU'RE A WINNER!";
    }

}
*/