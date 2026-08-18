import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestUtility {
    @Test
    public void testThatIfIPassArrayOfStringICanGetTheLengthOfTheElementInTheArray(){
    //Given
    char [] array = {'R','A','S','H','E','E','D'};
    
    //When
    int expectedResult = Utility.elementInArray(array);
    
    int actualResult = 7;
    
    //Check
    assertEquals(expectedResult, actualResult);
    }
}
