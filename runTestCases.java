import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class runTestCases {
    @Test(timeout = 1000)
    public void testExpectedOne() {
        // Set the input        
        // Separate each input with a newline (\n). 
        String input = "Seller\nY\nSeller1\n123\n";

        // Pair the input with the expected result
        String expected = "Log in successfully!";

        // Runs the program with the input values
        // Replace MenuClass with the name of the class with the main method
        receiveInput(input);
        try {
            Menu.main(new String[0]);
        } catch (Exception e) {
            System.out.println(e.getStackTrace());
        }

        // Retrieves the output from the program
        String stuOut = getOutput();

        // Trims the output and verifies it is correct. 
        stuOut = stuOut.replace("\r\n", "\n");
        assertEquals("Error message if output is incorrect, customize as needed",
                expected.trim(), stuOut.trim());
    }

    // Placeholder method for receiving input (replace with actual implementation)
    private void receiveInput(String input) {
        // Implement logic to simulate providing input to the program
        // For example, you might use System.setIn() or create a method in your MenuClass to set input values.
    }

    // Placeholder method for retrieving program output (replace with actual implementation)
    private String getOutput() {
        // Implement logic to retrieve program output
        // For example, you might use System.setOut() or capture the output stream.
        return ""; // Placeholder return value
    }
}
