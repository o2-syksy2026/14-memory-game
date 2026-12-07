package memory;

/**
 * A wait during one turn.
 *
 * <p>
 * The real game uses {@link Main#sleep}, which calls {@link Thread#sleep(long)}.
 * Tests pass an implementation that does not wait, so a unit test does not
 * sleep for one second on every turn.
 */
@FunctionalInterface
public interface Pause {

    /**
     * Wait for the given time.
     *
     * @param milliseconds how long to wait, in milliseconds
     * @throws InterruptedException if the wait is interrupted
     */
    void pause(long milliseconds) throws InterruptedException;
}
