package sit707_week6;

import org.junit.Assert;
import org.junit.Test;

public class WeatherAndMathUtilsTest {
	
	@Test
	public void testStudentIdentity() {
		String studentId = "225167346";
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Palak Deep Kaur";
		Assert.assertNotNull("Student name is null", studentName);
	}
	
	@Test
	public void testFalseNumberIsEven() {
		Assert.assertTrue(WeatherAndMathUtils.isEven(10));
	}
	
	@Test
	public void testFalseNumberIsNotEven() {
		Assert.assertFalse(WeatherAndMathUtils.isEven(7));
	}
	
    @Test
    public void testCancelWeatherAdviceForDangerousWindSpeed() {
    	Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(70.1, 0.0));
    }
    
    @Test
    public void testCancelWeatherAdviceForDangerousRainfall() {
    	Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(20.0, 6.1));
    }
    
    @Test
	public void testCancelWeatherAdviceForHighWindAndRainCombination() {
		Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(45.1, 4.1));
	}
	
	@Test
	public void testWarnWeatherAdviceForConcerningWindSpeedOnly() {
		Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(45.1, 2.0));
	}
	
	@Test
	public void testWarnWeatherAdviceForConcerningRainfallOnly() {
		Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(20.0, 4.1));
	}
	
	@Test
	public void testAllClearWeatherAdvice() {
		Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(20.0, 2.0));
	}
	
	@Test(expected = IllegalArgumentException.class)
	public void testWeatherAdviceWithNegativeWindSpeed() {
		WeatherAndMathUtils.weatherAdvice(-1.0, 2.0);
	}
	
	@Test(expected = IllegalArgumentException.class)
	public void testWeatherAdviceWithNegativeRainfall() {
		WeatherAndMathUtils.weatherAdvice(20.0, -1.0);
	}
	
	@Test
	public void testPrimeNumber() {
		Assert.assertTrue(WeatherAndMathUtils.isPrime(5));
	}
	
	@Test
	public void testNumberOneIsPrimeAccordingToSourceCode() {
		Assert.assertTrue(WeatherAndMathUtils.isPrime(1));
	}
	
	@Test
	public void testEvenNumberIsNotPrime() {
		Assert.assertFalse(WeatherAndMathUtils.isPrime(4));
	}
}
