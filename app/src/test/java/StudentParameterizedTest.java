

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

class StudentParameterizedTest {

    static Stream<Student> studentProvider() {
        return Stream.of(
            new Student(101, "Ahmet Yilmaz", "Software Testing", 51, "passed"),
            new Student(102, "Ayse Demir", "Java Development", 49, "failed"),
            new Student(103, "Mehmet Can", "DevOps", 50, "passed")
        );
    }

    @ParameterizedTest
    @MethodSource("studentProvider")
    void testStudentGradesAndStatus(Student student) {
        if (student.grade >= 50) {
            assertEquals("passed", student.status, 
                student.name + " for this status should be 'passed' but it's not!");
        } 
        else {
            assertEquals("failed", student.status, 
                student.name + " for this status should be 'failed' but it's not!");
        }
        
        assertFalse(student.name.isEmpty());
    }
}