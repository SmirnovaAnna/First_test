package ru.bulgakov.junit;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class JunitTest {
    @ParameterizedTest
    @CsvFileSource(resources = "/file.csv", numLinesToSkip = 1)
    @MethodSource ("wordLetterCountProvider")
    void paramTest(String name, int count){
        System.out.println("Имя: " + name + ", кол-во букв: " + count);

    }
    static Stream<Arguments> wordLetterCountProvider(){
        return Stream.of(
                Arguments.of("Vlad",4),
                Arguments.of("Masha",5),
                Arguments.of("Donald Tramp",11));
    }


}
