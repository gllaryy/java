package com.shop.automaton;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestAutomatonTest {

    private final TestAutomaton automaton = new TestAutomaton();


    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            "'',         S",
            "abc,        S",
            "T,          S1",
            "TE,         S2",
            "TES,        S3",
            "abcTES,     S3",
            "TEST,       F",
            "abcTESTabc, F",
            "TESTabc,    F",
            "abcTEST,    F",
            "TESTTEST,   F",
            "TEX,        S",
            "TXST,       S1",
            "XEST,       S1",
            "test,       S",
            "TES T,      S1",
            "TXSX,       S",
            "XESX,       S",
            "TES X,      S"
    })
    void basicCases(String input, State expected) {
        assertEquals(expected, automaton.run(input));
    }


    @ParameterizedTest(name = "\"{0}\" має містити TEST -> F")
    @ValueSource(strings = {
            "TTEST",
            "TTTEST",
            "TETEST",
            "TESTEST",
            "TETTEST",
            "abcTTESTabc",
            "TETESTabc"
    })
    void wordInsideStringMustBeFound(String input) {
        assertEquals(State.F, automaton.run(input));
    }

    @ParameterizedTest(name = "\"{0}\" не містить TEST -> не F")
    @ValueSource(strings = {"TTES", "TETES", "TESS", "TETE"})
    void noWordMustNotBeFound(String input) {
        assertEquals(false, automaton.run(input) == State.F);
    }
}