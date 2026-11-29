public class Robot {
    public enum Direction {
        NORTH, EAST, SOUTH, WEST
    }

    private long x;
    private long y;
    private Direction direction;

    public Robot(int x, int y, Direction direction) {
        this.x = x;
        this.y = y;
        this.direction =
                java.util.Objects.requireNonNull(direction);
    }

    public void execute(String commands) {
        for (char command : commands.toCharArray()) {
            switch (command) {
                case 'L' -> direction = Direction.values()[
                        (direction.ordinal() + 3) % 4];
                case 'R' -> direction = Direction.values()[
                        (direction.ordinal() + 1) % 4];
                case 'A' -> advance();
                default -> throw new IllegalArgumentException(
                        "Invalid command");
            }
        }
    }

    private void advance() {
        switch (direction) {
            case NORTH -> y++;
            case EAST -> x++;
            case SOUTH -> y--;
            case WEST -> x--;
        }
    }

    public long getX() {
        return x;
    }

    public long getY() {
        return y;
    }

    public Direction getDirection() {
        return direction;
    }
}
