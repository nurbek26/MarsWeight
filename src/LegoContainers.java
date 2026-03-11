public class LegoContainers {
    public static void main(String[] args) {
        // Declare variables
        int amountOfBricks = 99;       // Any NotEven number between 50 and 100
        int containerCapacity = 8;     // Any even number between 5 and 10

        int fullContainers = amountOfBricks / containerCapacity;
        int remainingBricks = amountOfBricks % containerCapacity;
        int totalContainers = fullContainers + (remainingBricks > 0 ? 1 : 0);

        System.out.println("Total bricks: " + amountOfBricks);
        System.out.println("Capacity per container: " + containerCapacity);
        System.out.println("Full containers: " + fullContainers);
        System.out.println("Total containers (full + not full): " + totalContainers);
        System.out.println("Bricks in the not full container: " + remainingBricks);
    }


}
