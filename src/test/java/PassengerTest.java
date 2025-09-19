import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PassengerTest {

    /**
     * Tests the toString method in the Passenger class.
     * The toString method provides a formatted description
     * of the Passenger object including their name, age, gender,
     * ticket class, and survival status.
     */

    @Test
    void testToString_SurvivedMalePassenger() {
        Passenger passenger = new Passenger("John Doe", 2, true, 30, true);
        String expected = "John Doe (30 years, male), travelling in class 2: survived";
        assertEquals(expected, passenger.toString());
    }

    @Test
    void testToString_DiedFemalePassenger() {
        Passenger passenger = new Passenger("Jane Doe", 3, false, 25, false);
        String expected = "Jane Doe (25 years, female), travelling in class 3: died";
        assertEquals(expected, passenger.toString());
    }

    @Test
    void testToString_AgeUnknownMalePassenger() {
        Passenger passenger = new Passenger("Unknown Male", 1, true, -1, false);
        String expected = "Unknown Male (-1 years, male), travelling in class 1: died";
        assertEquals(expected, passenger.toString());
    }

    @Test
    void testToString_PassengerDataFromDataset() {
        Passenger passenger = new Passenger("1;1;1;\"Jack Dawson\";male;23");
        String expected = "Jack Dawson (23 years, male), travelling in class 1: survived";
        assertEquals(expected, passenger.toString());
    }

    @Test
    void testToString_PassengerDataFromDatasetWithUnknownAge() {
        Passenger passenger = new Passenger("0;0;3;\"Mystery Woman\";female;");
        String expected = "Mystery Woman (-1 years, female), travelling in class 3: died";
        assertEquals(expected, passenger.toString());
    }

    /**
     * Tests for getter methods in the Passenger class.
     * The getters retrieve individual values for object parameters.
     */

    @Test
    void testGetName() {
        Passenger passenger = new Passenger("Alice", 1, false, 22, true);
        assertEquals("Alice", passenger.getName());
    }

    @Test
    void testGetTicketclass() {
        Passenger passenger = new Passenger("Alice", 1, false, 22, true);
        assertEquals(1, passenger.getTicketclass());
    }

    @Test
    void testIsMale() {
        Passenger passenger = new Passenger("John", 2, true, 30, false);
        assertTrue(passenger.isMale());

        Passenger femalePassenger = new Passenger("Jane", 3, false, 25, true);
        assertFalse(femalePassenger.isMale());
    }

    @Test
    void testGetAge() {
        Passenger passenger = new Passenger("Alice", 1, false, 22, true);
        assertEquals(22, passenger.getAge());
    }

    @Test
    void testHasSurvived() {
        Passenger survivorPassenger = new Passenger("Alice", 1, false, 22, true);
        assertTrue(survivorPassenger.hasSurvived());

        Passenger nonSurvivorPassenger = new Passenger("John", 2, true, 30, false);
        assertFalse(nonSurvivorPassenger.hasSurvived());
    }

    /**
     * Tests for constructors in the Passenger class.
     * These ensure proper initialization of a Passenger object.
     */

    @Test
    void testConstructorWithParameters() {
        Passenger passenger = new Passenger("Alice", 1, false, 22, true);
        assertEquals("Alice", passenger.getName());
        assertEquals(1, passenger.getTicketclass());
        assertFalse(passenger.isMale());
        assertEquals(22, passenger.getAge());
        assertTrue(passenger.hasSurvived());
    }

    @Test
    void testConstructorWithDatasetString() {
        String datasetLine = "99;1;2;\"Doling, Mrs. John T (Ada Julia Bone)\";female;34;0;1;231919;23;;S";
        Passenger passenger = new Passenger(datasetLine);

        assertEquals("Doling, Mrs. John T (Ada Julia Bone)", passenger.getName());
        assertEquals(2, passenger.getTicketclass());
        assertFalse(passenger.isMale());
        assertEquals(34, passenger.getAge());
        assertTrue(passenger.hasSurvived());
    }
}