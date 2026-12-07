package com.shop.automaton;

public class TestAutomaton {

    public State run(String input) {
        State state = State.S;
        for (char c : input.toCharArray()) {
            state = next(state, c);
        }
        return state;
    }

    private State next(State state, char c) {
        return switch (state) {
            case S  -> c == 'T' ? State.S1 : State.S;
            case S1 -> switch (c) {
                case 'E' -> State.S2;
                case 'T' -> State.S1;
                default  -> State.S;
            };
            case S2 -> switch (c) {
                case 'S' -> State.S3;
                case 'T' -> State.S1;
                default  -> State.S;
            };
            case S3 -> switch (c) {
                case 'T' -> State.F;
                default  -> State.S;
            };
            case F  -> State.F;
        };
    }
}