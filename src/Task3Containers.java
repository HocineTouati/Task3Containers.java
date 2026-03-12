public class Task3Containers {

    static int amountOfBricksTouati = 75;
    static int containerCapacityTouati = 8;

    static int fullContainersTouati;
    static int totalContainersTouati;
    static int remainingBricksTouati;

    public static void main(String[] args) {

        System.out.println("Total bricks: " + amountOfBricksTouati);
        System.out.println("Container capacity: " + containerCapacityTouati);

        fullContainersTouati = amountOfBricksTouati / containerCapacityTouati;
        System.out.println("Number of full containers: " + fullContainersTouati);

        remainingBricksTouati = amountOfBricksTouati % containerCapacityTouati;
        System.out.println("Bricks in not-full container: " + remainingBricksTouati);

        if (remainingBricksTouati > 0) {
            totalContainersTouati = fullContainersTouati + 1;
        } else {
            totalContainersTouati = fullContainersTouati;
        }

        System.out.println("Total containers needed (full + not full): " + totalContainersTouati);
    }
}