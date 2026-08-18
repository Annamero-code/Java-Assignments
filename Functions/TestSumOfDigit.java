import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class TestSumOfDigit{

    @Test
    public void testThatIfIInputADigitIShouldGetTheSumOfTheDigitFromOneToTheDigit(){
        //Given
        int digit =5;
        
        //When
        int expectedSum = SumOfDigit.sumFromOneTo(digit);
        
        int actualSum = 15;
        
        
        //check
        
        assertEquals(expectedSum,  actualSum);
    }   
    
    
    
    
    
    
    
    
    
    
    }
