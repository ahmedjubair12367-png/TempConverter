import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class TemperatureConverterTest {

    private static final double DELTA = 0.001;

    // --- Celsius to Fahrenheit Tests ---
    @Test
    void convertsFreezingPointToFahrenheit() {
        assertEquals(32.0, TemperatureConverter.convertCelsiusToFahrenheit(0.0), DELTA);
    }

    @Test
    void convertsBoilingPointToFahrenheit() {
        assertEquals(212.0, TemperatureConverter.convertCelsiusToFahrenheit(100.0), DELTA);
    }

    @Test
    void convertsNegativeCelsiusToFahrenheit() {
        assertEquals(-4.0, TemperatureConverter.convertCelsiusToFahrenheit(-20.0), DELTA);
    }

    // --- Fahrenheit to Celsius Tests ---
    @Test
    void convertsFreezingPointToCelsius() {
        assertEquals(0.0, TemperatureConverter.convertFahrenheitToCelsius(32.0), DELTA);
    }

    @Test
    void convertsBoilingPointToCelsius() {
        assertEquals(100.0, TemperatureConverter.convertFahrenheitToCelsius(212.0), DELTA);
    }

    // --- Celsius to Kelvin Tests ---
    @Test
    void convertsFreezingPointToKelvin() {
        assertEquals(273.15, TemperatureConverter.convertCelsiusToKelvin(0.0), DELTA);
    }

    @Test
    void convertsBoilingPointToKelvin() {
        assertEquals(373.15, TemperatureConverter.convertCelsiusToKelvin(100.0), DELTA);
    }

    // --- Bonus Edge-Case Tests ---
    @Test
    void convertsCrossoverPointWhereCelsiusEqualsFahrenheit() {
        assertEquals(-40.0, TemperatureConverter.convertCelsiusToFahrenheit(-40.0), DELTA);
        assertEquals(-40.0, TemperatureConverter.convertFahrenheitToCelsius(-40.0), DELTA);
    }

    @Test
    void convertsAbsoluteZeroCelsiusToZeroKelvin() {
        assertEquals(0.0, TemperatureConverter.convertCelsiusToKelvin(-273.15), DELTA);
    }
}