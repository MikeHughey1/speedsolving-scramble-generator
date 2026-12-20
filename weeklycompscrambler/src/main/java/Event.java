import org.worldcubeassociation.tnoodle.puzzle.*;
import org.worldcubeassociation.tnoodle.scrambles.Puzzle;

public enum Event {
    TWO(1, new TwoByTwoCubePuzzle(), 5),
    THREE(2, new ThreeByThreeCubePuzzle(), 5),
    FOUR(3, new FourByFourCubePuzzle(), 5),
    FIVE(4, new CubePuzzle(5), 5),
    SIX(5, new CubePuzzle(6), 5),
    SEVEN(6, new CubePuzzle(7), 5),
    TWO_BLD(7, new TwoByTwoCubePuzzle(), 3),
    THREE_BLD(8, new NoInspectionThreeByThreeCubePuzzle(), 5),
    FOUR_BLD(9, new NoInspectionFourByFourCubePuzzle(), 3),
    FIVE_BLD(10, new NoInspectionFiveByFiveCubePuzzle(), 3),
    SIX_BLD(11, new NoInspectionCubePuzzle(6), 1),
    SEVEN_BLD(12, new NoInspectionCubePuzzle(7), 1),
    MULTIBLD(13, new NoInspectionThreeByThreeCubePuzzle(), 70),
    THREE_OH(14, new ThreeByThreeCubePuzzle(), 5),
    THREE_FEET(15, new ThreeByThreeCubePuzzle(), 5),
    MATCH(16, new ThreeByThreeCubePuzzle(), 5),
    THREE_FM(17, new ThreeByThreeCubeFewestMovesPuzzle(), 3),
    TWO_TO_FOUR(18, null, 3),
    TWO_TO_FIVE(19, null, 4),
    TWO_TO_SIX(20, null, 5),
    TWO_TO_SEVEN(21, null, 6),
    CLOCK(22, new ClockPuzzle(), 5),
    MEGAMINX(23, new MegaminxPuzzle(), 5),
    PYRAMINX(24, new PyraminxPuzzle(), 5),
    SQUARE_1(25, new SquareOnePuzzle(), 5),
    SKEWB(26, new SkewbPuzzle(), 5),
    //KILOMINX(27, new KilominxPuzzle(), 5),
    MINI_GUILDFORD(28, null,10),
    // REDI(33, new RediPuzzle(), 5),
    // MASTER_PYRAMINX(34, new MasterPyraminxPuzzle(), 5),
    // FIFTEEN_PUZZLE(35, new FifteenPuzzle(), 5),
    SPEED_FM(36, new ThreeByThreeCubeFewestMovesPuzzle(), 5),
    MIRROR(37, new ThreeByThreeCubePuzzle(), 5),
    // CURVY_COPTER(38, new CurvyCopterPuzzle(), 5),
    FTO(39, new FaceTurningOctahedronPuzzle(), 5);

    private final int eventNumber;
    private Puzzle puzzle;
    private final int scrambleCount;

    Event(int eventNumber, Puzzle puzzle, int scrambleCount) {
        this.eventNumber = eventNumber;
        this.puzzle = puzzle;
        this.scrambleCount = scrambleCount;
    }

    int getEventNumber() {
        return eventNumber;
    }

    int getScrambleCount() {
        return scrambleCount;
    }

    String generateScramble() {
        return puzzle.generateWcaScramble(Puzzle.getSecureRandom());
    }

    String generateScrambles() {
        String output = "";
        if (puzzle != null) {
            for (int j = 0; j < getScrambleCount(); ++j) {
                output += (j + 1) + ".&nbsp;&nbsp;&nbsp;" + generateScramble() + "<br />";
            }
        } else if (eventNumber < 22) {
            // Simple relay of cubes
            for (int puzzleNumber = 0; puzzleNumber < scrambleCount; ++puzzleNumber) {
                switch (puzzleNumber) {
                    case 0:
                        puzzle = new TwoByTwoCubePuzzle();
                        output += "2.&nbsp;&nbsp;&nbsp;" + generateScramble() + "<br>";
                        break;
                    case 1:
                        puzzle = new ThreeByThreeCubePuzzle();
                        output += "3.&nbsp;&nbsp;&nbsp;" + generateScramble() + "<br>";
                        break;
                    case 2:
                        puzzle = new FourByFourCubePuzzle();
                        output += "4.&nbsp;&nbsp;&nbsp;" + generateScramble() + "<br>";
                        break;
                    case 3:
                        puzzle = new CubePuzzle(5);
                        output += "5.&nbsp;&nbsp;&nbsp;" + generateScramble() + "<br>";
                        break;
                    case 4:
                        puzzle = new CubePuzzle(6);
                        output += "6.&nbsp;&nbsp;&nbsp;" + generateScramble() + "<br>";
                        break;
                    case 5:
                        puzzle = new CubePuzzle(7);
                        output += "7.&nbsp;&nbsp;&nbsp;" + generateScramble() + "<br>";
                        break;
                }
            }
        } else if (this == MINI_GUILDFORD) {
            // mini-Guildford - need 10 different puzzles!
            puzzle = new TwoByTwoCubePuzzle();
            output += "2.&nbsp;&nbsp;&nbsp;" + generateScramble() + "<br>";
            puzzle = new ThreeByThreeCubePuzzle();
            output += "3.&nbsp;&nbsp;&nbsp;" + generateScramble() + "<br>";
            puzzle = new FourByFourCubePuzzle();
            output += "4.&nbsp;&nbsp;&nbsp;" + generateScramble() + "<br>";
            puzzle = new CubePuzzle(5);
            output += "5.&nbsp;&nbsp;&nbsp;" + generateScramble() + "<br>";
            puzzle = new ThreeByThreeCubePuzzle();
            output += "OH.&nbsp;&nbsp;&nbsp;" + generateScramble() + "<br>";
            puzzle = new ClockPuzzle();
            output += "Cl.&nbsp;&nbsp;&nbsp;" + generateScramble() + "<br>";
            puzzle = new MegaminxPuzzle();
            output += "Me.&nbsp;&nbsp;&nbsp;" + generateScramble() + "<br>";
            puzzle = new PyraminxPuzzle();
            output += "Py.&nbsp;&nbsp;&nbsp;" + generateScramble() + "<br>";
            puzzle = new SquareOnePuzzle();
            output += "Sq.&nbsp;&nbsp;&nbsp;" + generateScramble() + "<br>";
            puzzle = new SkewbPuzzle();
            output += "Sk.&nbsp;&nbsp;&nbsp;" + generateScramble() + "<br>";
        }
        return output;
    }
}
