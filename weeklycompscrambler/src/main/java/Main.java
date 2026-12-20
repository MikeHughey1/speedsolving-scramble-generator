import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {
        String scrambleString = "";

        if (args.length != 2) {
            System.out.println("Arguments required: year week");
            System.exit(1);
        } else try {
            String year = args[0];
            int yearNumber = Integer.parseInt(year);
            int week = Integer.parseInt(args[1]);
            if (yearNumber < 2027) {
                System.err.println("This generator now uses current TNoodle scrambles, including official FTO.");
                System.err.println("Scrambles through 2026 were already generated with the previous scramblers.");
                System.err.println("Generate 2027 and later only.");
                System.exit(1);
            }
            BufferedReader input = null;
            try {
                // Try Windows Python commands
                String pythonCmd = "python";
                String scriptPath = "d:/Cubing/curvy_copter/curvy_copter_comp_scrambler.py";
                
                // Try python first, then py if python fails
                Process p = null;
                try {
                    p = Runtime.getRuntime().exec(pythonCmd + " " + scriptPath + " " + String.valueOf(1));
                } catch (IOException e1) {
                    try {
                        pythonCmd = "py";
                        p = Runtime.getRuntime().exec(pythonCmd + " " + scriptPath + " " + String.valueOf(1));
                    } catch (IOException e2) {
                        throw new IOException("Python not found. Tried 'python' and 'py' commands.");
                    }
                }
                input = new BufferedReader(new InputStreamReader(p.getInputStream()));
            } catch (IOException e) {
                System.out.println("Note: Curvy copter scrambler not available, skipping event 38.");
                System.out.println("Error: " + e.getMessage());
            }

            try (BufferedReader reader = new BufferedReader(new FileReader("d:/Cubing/fifteenscrambles/fifteen-" + year + ".txt"))) {
                String fifteenScrambleId = String.valueOf((week - 1) * 5 + 1) + ".";
                for (Event event : Event.values()) {
                    scrambleString += year + "-" + week + "-" + event.getEventNumber() + "\n";
                    scrambleString += event.generateScrambles().replace("\n", "<br>") + "\n";
                }
                String line;
                if (input != null && (line = input.readLine()) != null) {
                    scrambleString += year + "-" + week + "-38\n";
                    scrambleString += line + "\n";
                }
                while ((line = reader.readLine()) != null) {
                    if (!fifteenScrambleId.equals(line.substring(0, fifteenScrambleId.length()))) {
                        continue;
                    }
                    scrambleString += year + "-" + week + "-35\n";
                    scrambleString += "1.&nbsp;&nbsp;&nbsp;" + line.substring(fifteenScrambleId.length() + 1) + "<br />";
                    for (int j = 2; j <= 5; ++j) {
                        if ((line = reader.readLine()) != null) {
                            scrambleString += String.valueOf(j) + ".&nbsp;&nbsp;&nbsp;" + line.substring(fifteenScrambleId.length() + 1) + "<br />";
                        }
                    }
                    break;
                }
            }
            if (input != null) {
                input.close();
            }

            StringSelection stringSelection = new StringSelection(scrambleString);
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            clipboard.setContents(stringSelection, null);
            System.out.println("Clipboard contains scrambles; paste first, then hit Enter to end the program.");
            System.in.read();
        } catch (NumberFormatException e) {
            System.err.println("Week arguments must be integers.");
            System.exit(1);
        } catch (Exception err) {
            err.printStackTrace();
        }
    }
}
