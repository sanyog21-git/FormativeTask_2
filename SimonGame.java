import swiftbot.*;
import java.util.Random;
import java.util.ArrayList;
import java.util.Scanner;

public class SimonGame {

    private static final SwiftBotAPI swiftBot = SwiftBotAPI.INSTANCE;

    // FR01: Assign a unique colour to each selected LED
    private static final Underlight[] leds = {
        Underlight.FRONT_LEFT,
        Underlight.BACK_LEFT,
        Underlight.FRONT_RIGHT,
        Underlight.BACK_RIGHT
    };

    private static final String[] colours = {
        "RED", "BLUE", "GREEN", "YELLOW"
    };

    private static final int[][] rgbColours = {
        {255, 0, 0},       // Red
        {0, 0, 255},       // Blue
        {0, 255, 0},       // Green
        {255, 255, 0}      // Yellow
    };

    // FR03: Each LED has a unique button
    private static final Button[] buttons = {
        Button.A,
        Button.B,
        Button.X,
        Button.Y
    };

    // FR02 and FR04: The mappings remain unchanged throughout the program
    private static boolean buttonPressed = false;
    private static Button lastButtonPressed = null;

    private static final Random random = new Random();

    public static void main(String[] args) {

        // FR01-FR04: Display the fixed LED, colour and button mappings
        displayMappings();

        // Register the four SwiftBot buttons
        registerButtons();

        // FR06: Generate one random colour at the beginning
        int generatedColour = random.nextInt(4);

        System.out.println("\nFirst colour generated: "
                + colours[generatedColour]);

        // FR07: Display the generated colour using the corresponding LED
        blinkColour(generatedColour);

        // FR05: Wait for the corresponding button to be pressed
        waitForButton();

        // Check whether the pressed button matches the displayed colour
        Button correctButton = buttons[generatedColour];

        if (lastButtonPressed == correctButton) {
            System.out.println("Correct button pressed!");
        } else {
            System.out.println("Incorrect button pressed.");
        }

        // This is the end of FR01-FR07.
        // No further game functionality is implemented.

        // ==================== FR08 - FR15 START ====================

        // FR13 & FR14: If Round 1 (from FR01-FR07) was incorrect, print 'Game over' and terminate
        if (lastButtonPressed != correctButton) {
            System.out.println("Game over");
            return;
        }

        // Round 1 succeeded: store Round 1's colour in the sequence and award 1 point (FR10)
        ArrayList<Integer> sequence = new ArrayList<>();
        sequence.add(generatedColour);
        int score = 1;
        int round = 2;

        Scanner scanner = new Scanner(System.in);
        boolean gameRunning = true;

        while (gameRunning) {

            // FR08: Add one randomly generated colour to the existing sequence for the next round
            int nextColour = random.nextInt(4);
            sequence.add(nextColour);

            // FR11 & FR12: Display the user's round number and current score at the beginning of each round
            System.out.println("\n====================================");
            System.out.println("Round: " + round);
            System.out.println("Current Score: " + score);
            System.out.println("====================================");

            sleep(600);

            // FR07 & FR09: Display the complete sequence (previous colours + newly added colour)
            playSequence(sequence);

            // Wait for user to repeat the full sequence
            boolean roundPassed = checkUserSequence(sequence);

            // FR13 & FR14: Print 'Game over' and terminate when user inputs an incorrect sequence
            if (!roundPassed) {
                System.out.println("Game over");
                gameRunning = false;
                break;
            }

            // FR10: Increase the user's score by one point upon successful completion of each round
            score++;
            System.out.println("Round " + round + " complete! Score: " + score);

            // FR15: Provide option to quit or continue after successfully completing every 5th round
            if (round % 5 == 0) {
                if (askQuitOrContinue(scanner)) {
                    gameRunning = false;
                    System.out.println("See you again champ!");
                    System.out.println("Final score: " + score);
                    System.out.println("Final round: " + round);
                    break;
                }
            }

            round++;
        }

        scanner.close();

        // ==================== FR08 - FR15 END ====================
        
        if (score >= 5 && score <9)
    {
        
        for (int i = 0;i <= 10; i++)
        {
        int colour = random.nextInt(4);	
        blink(colour);
        }
        swiftBot.move(score*10 , score*10, 10000/score);
    	swiftBot.move(50, -50, 500);
    	swiftBot.move(score*10 , score*10, 10000/score);
    	for (int i = 0;i <= 10; i++)
    	{
    		int colour = random.nextInt(4);
    		blink(colour);
    	}
        }
             	
       if (score >= 10)
    {
    	for (int i = 0;i <= 10; i++)
    	{
    		int colour = random.nextInt(4);
    		blink(colour);
    	}
    	swiftBot.move(100, 100, 1000);
    	swiftBot.move(50, -50, 500);
    	swiftBot.move(100, 100, 1000);
    	for (int i = 0;i <= 10; i++)
    	{
    		int colour = random.nextInt(4);
    		blink(colour);
    	}
    }
    }

    // FR01-FR04
    private static void displayMappings() {

        System.out.println("===== SWIFTBOT COLOUR MAPPING =====");

        for (int i = 0; i < 4; i++) {

            System.out.println(
                colours[i] + " -> LED: " + leds[i]
                + " -> Button: " + buttons[i]
            );
        }
    }

    // FR03 and FR05: Set up button input
    private static void registerButtons() {

        swiftBot.enableButton(Button.A, () -> {
            lastButtonPressed = Button.A;
            buttonPressed = true;
        });

        swiftBot.enableButton(Button.B, () -> {
            lastButtonPressed = Button.B;
            buttonPressed = true;
        });

        swiftBot.enableButton(Button.X, () -> {
            lastButtonPressed = Button.X;
            buttonPressed = true;
        });

        swiftBot.enableButton(Button.Y, () -> {
            lastButtonPressed = Button.Y;
            buttonPressed = true;
        });
    }

    // FR07: Blink the LED assigned to the generated colour
    private static void blinkColour(int colourIndex) {

        Underlight selectedLED = leds[colourIndex];
        int[] selectedColour = rgbColours[colourIndex];

            swiftBot.setUnderlight(selectedLED, selectedColour);
            sleep(500);

            // Turn the selected LED off
            swiftBot.setUnderlight(selectedLED, new int[]{0, 0, 0});
            sleep(500);
        
    }

    // FR05: Wait for the user to press a button
    private static void waitForButton() {

        buttonPressed = false;
        lastButtonPressed = null;

        System.out.println("\nPress the button matching the displayed colour.");

        while (!buttonPressed) {
            sleep(100);
        }

        System.out.println("Button pressed: " + lastButtonPressed);
    }

    // Pause the program for a specified number of milliseconds
    private static void sleep(long milliseconds) {

        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // FR07 & FR09: Blink the complete sequence of colours in order
    private static void playSequence(ArrayList<Integer> sequence) {
        for (int i = 0; i < sequence.size(); i++) {
            int colourIndex = sequence.get(i);
            blinkColour(colourIndex);
            sleep(400);
        }
    }

    // Check whether the user repeats every step of the sequence accurately
    private static boolean checkUserSequence(ArrayList<Integer> sequence) {
        for (int i = 0; i < sequence.size(); i++) {
            waitForButton();
            Button expectedButton = buttons[sequence.get(i)];

            if (lastButtonPressed != expectedButton) {
                System.out.println("Wrong button! Expected: " + expectedButton);
                return false;
            }
        }
        return true;
    }

    // FR15: Prompt the user to quit or continue after every 5th round
    private static boolean askQuitOrContinue(Scanner scanner) {
        while (true) {
            System.out.print("\n5-round milestone reached! Enter 'C' to continue or 'Q' to quit: ");
            String choice = scanner.nextLine().trim().toUpperCase();

            if (choice.equals("Q")) {
                return true;
            } else if (choice.equals("C")) {
                return false;
            } else {
                System.out.println("Invalid input. Please type 'C' or 'Q'.");
            }
        }
    }
    private static void blink(int colourIndex) {

        Underlight selectedLED = leds[colourIndex];
        int[] selectedColour = rgbColours[colourIndex];

            swiftBot.setUnderlight(selectedLED, selectedColour);
            sleep(100);

            swiftBot.setUnderlight(selectedLED, new int[]{0, 0, 0});
            sleep(100);
        
    }
}
    