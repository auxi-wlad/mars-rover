package marsrover;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public final class RoverTest {
    private Rover rover;

    @Test
    void startsAtOriginFacingNorth() {
        this.rover = new Rover();
        assertEquals("0:0:N", rover.execute(""));
    }

    @Test
    void followsMoveAndTurnCommands() {
        this.rover = new Rover();
        assertEquals("2:3:N", rover.execute("MMRMMLM"));
    }
}
