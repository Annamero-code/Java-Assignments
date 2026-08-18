
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IdenticalArrayTest {
    @Test
    public void testThatIfICompareTwoDifferentArrayItShouldReturnTrueIfTheyEqual(){
    //Given
    int [] array1 = {5,2,5,6,1,6};
    int [] array2 = {5,2,5,6,1,6};
    
    //when
    
    boolean expectedResult = IdenticalArray.equal(array1,array2);
    boolean actualResult = true;
    
    assertEquals(actualResult,expectedResult);
    
    
    
    
    }

}
