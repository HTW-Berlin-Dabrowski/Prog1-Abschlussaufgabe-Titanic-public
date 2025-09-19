import org.junit.jupiter.api.Test;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PassengerListTest {

    /**
     * Test class for all methods in the PassengerList class.
     * It includes at least one trivial test case for each method to ensure correctness,
     * and a specific test for the constructor using a temporary data file.
     */

    @Test
    public void testAdd() {
        PassengerList passengerList = new PassengerList();
        Passenger passenger = new Passenger("24;1;1;\"Sloper, Mr. William Thompson\";male;28;0;0;113788;35.5;A6;S");
        passengerList.add(passenger);
        assertEquals(1, passengerList.getCount());
    }

    @Test
    public void testFilterByAge() {
        PassengerList passengerList = new PassengerList();
        Passenger passenger1 = new Passenger("24;1;1;\"Sloper, Mr. William Thompson\";male;28;0;0;113788;35.5;A6;S");
        Passenger passenger2 = new Passenger("99;1;2;\"Doling, Mrs. John T (Ada Julia Bone)\";female;34;0;1;231919;23;;S");
        passengerList.add(passenger1);
        passengerList.add(passenger2);
        PassengerList filtered = passengerList.filterByAge(20, 30);
        assertEquals(1, filtered.getCount());
    }

    @Test
    public void testFilterByTicketClass() {
        PassengerList passengerList = new PassengerList();
        Passenger passenger1 = new Passenger("24;1;1;\"Sloper, Mr. William Thompson\";male;28;0;0;113788;35.5;A6;S");
        Passenger passenger2 = new Passenger("99;1;2;\"Doling, Mrs. John T (Ada Julia Bone)\";female;34;0;1;231919;23;;S");
        passengerList.add(passenger1);
        passengerList.add(passenger2);
        PassengerList filtered = passengerList.filterByTicketClass(1);
        assertEquals(1, filtered.getCount());
    }

    @Test
    public void testFilterBySex() {
        PassengerList passengerList = new PassengerList();
        Passenger passenger1 = new Passenger("24;1;1;\"Sloper, Mr. William Thompson\";male;28;0;0;113788;35.5;A6;S");
        Passenger passenger2 = new Passenger("99;1;2;\"Doling, Mrs. John T (Ada Julia Bone)\";female;34;0;1;231919;23;;S");
        passengerList.add(passenger1);
        passengerList.add(passenger2);
        PassengerList filtered = passengerList.filterBySex(true);
        assertEquals(1, filtered.getCount());
    }

    @Test
    public void testGetCount() {
        PassengerList passengerList = new PassengerList();
        Passenger passenger1 = new Passenger("24;1;1;\"Sloper, Mr. William Thompson\";male;28;0;0;113788;35.5;A6;S");
        Passenger passenger2 = new Passenger("99;1;2;\"Doling, Mrs. John T (Ada Julia Bone)\";female;34;0;1;231919;23;;S");
        passengerList.add(passenger1);
        passengerList.add(passenger2);
        assertEquals(2, passengerList.getCount());
    }

    @Test
    public void testGetSurvivedCount() {
        PassengerList passengerList = new PassengerList();
        Passenger passenger1 = new Passenger("24;1;1;\"Sloper, Mr. William Thompson\";male;28;0;0;113788;35.5;A6;S");
        Passenger passenger2 = new Passenger("99;0;2;\"Doling, Mrs. John T (Ada Julia Bone)\";female;34;0;1;231919;23;;S");
        passengerList.add(passenger1);
        passengerList.add(passenger2);
        assertEquals(1, passengerList.getSurvivedCount());
    }

    @Test
    public void testGetSurvivedRate() {
        PassengerList passengerList = new PassengerList();
        Passenger passenger1 = new Passenger("24;1;1;\"Sloper, Mr. William Thompson\";male;28;0;0;113788;35.5;A6;S");
        Passenger passenger2 = new Passenger("99;0;2;\"Doling, Mrs. John T (Ada Julia Bone)\";female;34;0;1;231919;23;;S");
        passengerList.add(passenger1);
        passengerList.add(passenger2);
        assertEquals(0.5, passengerList.getSurvivedRate(), 0.0001);
    }

    @Test
    public void testToString() {
        PassengerList passengerList = new PassengerList();
        Passenger passenger1 = new Passenger("24;1;1;\"Sloper, Mr. William Thompson\";male;28;0;0;113788;35.5;A6;S");
        passengerList.add(passenger1);
        String result = passengerList.toString();
        assertEquals( "Sloper, Mr. William Thompson (28 years, male), travelling in class 1: survived".strip(), result.strip());
    }

    @Test
    public void testConstructorWithFile() throws IOException {
        File tempFile = File.createTempFile("TitanicSample", ".csv");
        tempFile.deleteOnExit();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            writer.write("12;1;1;\"Bonnell, Miss. Elizabeth\";female;58;0;0;113783;26.55;C103;S\n");
            writer.write("13;0;3;\"Saundercock, Mr. William Henry\";male;20;0;0;A/5. 2151;8.05;;S\n");
            writer.write("14;0;3;\"Andersson, Mr. Anders Johan\";male;39;1;5;347082;31.275;;S\n");
            writer.write("15;0;3;\"Vestrom, Miss. Hulda Amanda Adolfina\";female;14;0;0;350406;7.8542;;S\n");
            writer.write("16;1;2;\"Hewlett, Mrs. (Mary D Kingcome)\";female;55;0;0;248706;16;;S\n");
            writer.write("17;0;3;\"Rice, Master. Eugene\";male;2;4;1;382652;29.125;;Q\n");
            writer.write("18;1;2;\"Williams, Mr. Charles Eugene\";male;;0;0;244373;13;;S\n");
            writer.write("19;0;3;\"Vander Planke, Mrs. Julius (Emelia Maria Vandemoortele)\";female;31;1;0;345763;18;;S\n");
            writer.write("20;1;3;\"Masselmani, Mrs. Fatima\";female;;0;0;2649;7.225;;C\n");
            writer.write("21;0;2;\"Fynney, Mr. Joseph J\";male;35;0;0;239865;26;;S\n");
        }

        PassengerList passengerList = new PassengerList(tempFile.getAbsolutePath());

        assertEquals(9, passengerList.getCount());
    }
}