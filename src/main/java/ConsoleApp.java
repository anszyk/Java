import java.util.Random;
import java.util.Scanner;

public class ConsoleApp {

    public static Random random = new Random();
    public static Scanner scanner = new Scanner(System.in);

    //---Description Player
    public static char player = 'P';
    public static String namePlayer = "King Artur";
    public static int healthPlayer = 100;
    public static int strPlayer = 10;
    public static int xPosPlayer;
    public static int yPosPlayer;
    public static int levelPlayer;

    public static final int moveUpPlayer = 8;
    public static final int moveLeftPlayer = 4;
    public static final int moveRightPlayer = 6;
    public static final int moveDownPlayer = 2;
    public static final int fightPlayer = 0;

    //---Description Location
    public static char[][] currentLocation;
    public static char[][] location;
    public static char[][] invisibleLocation;
    public static int locWidth;
    public static int locHeight;
    public static int locMin = 4;
    public static int locMax = 6;
    public static char emptyRoom = '_';
    public static char readyRoom = '+';
    public static boolean isRandomStartPointPlayer = false;

    //---Description Enemy
    public static char enemy = 'E';
    public static int healthEnemy;
    public static int strEnemy;
    public static int enemyValueMin = 10;
    public static int enemyValueMax = 18;
    public static int countEnemies;

    //---Description Items
    public static char healing = 'H';
    public static char sword = 'S';
    public static int healBuff;
    public static int swordDamage;
    public static int healingValueMin = 10;
    public static int healingValueMax = 40;
    public static int countItems;

    public static void main(String[] args) {
        levelPlayer++;
        while (levelPlayer <= 2) {
            createLocation();
            createPlayer(isRandomStartPointPlayer);
            createEnemy();
            createItems();
            printLocation();

            while (true) {
                directionPlayer();
                printLocation();

                if (!isALivePlayer()) {
                    System.out.println(namePlayer + " is dead!");
                    break;
                }

                if (isReadyLocation()) {
                    System.out.println(namePlayer + " win!");
                    levelPlayer++;
                    break;
                }
            }

            if (!isALivePlayer()) {
                break;
            }
        }

        System.out.println("GoodBye! Game over!");

    }

    public static void createLocation() {
        if (levelPlayer == 1) {
        locWidth = myRandomValueInt(locMin, locMax);
        locHeight = myRandomValueInt(locMin, locMax);
        location = new char[locHeight][locWidth];

        for (int y = 0; y < locHeight; y++) {
            for (int x = 0; x < locWidth; x++) {
                location[y][x] = emptyRoom;
            }
        }
        System.out.println("New location created. Size " + locWidth + "x" + locHeight);
        System.out.println("Level = " + levelPlayer);
        }

        else {
            locWidth = myRandomValueInt(locMin, locMax);
            locHeight = myRandomValueInt(locMin, locMax);
            invisibleLocation = new char[locHeight][locWidth];

            for (int y = 0; y < locHeight; y++) {
                for (int x = 0; x < locWidth; x++) {
                    invisibleLocation[y][x] = emptyRoom;
                }
            }
            System.out.println("New invisibleLocation created. Size " + locWidth + "x" + locHeight);
            System.out.println("Level = " + levelPlayer);
        }
    }

    public static void createPlayer(boolean isRandom) {
        if (isRandom) {
            xPosPlayer = myRandomValueInt(0, locWidth - 1);
            yPosPlayer = myRandomValueInt(0, locHeight - 1);
        } else {
            xPosPlayer = 0;
            yPosPlayer = 0;
        }
        if (levelPlayer == 1) {
            location[yPosPlayer][xPosPlayer] = player;
        } else {
            invisibleLocation[yPosPlayer][xPosPlayer] = player;
        }
        System.out.println(namePlayer + " has spawn in room [" + xPosPlayer + ":" + yPosPlayer + "]");

    }

    public static void createEnemy() {
        countEnemies = (locWidth + locHeight) / 2;

        int xPosEnemy;
        int yPosEnemy;

        for (int i = 0; i < countEnemies; i++) {

            do {
                xPosEnemy = random.nextInt(locWidth); //[0; locWidth)
                yPosEnemy = random.nextInt(locHeight); //[0; locHeight)
            } while (!isEmptyRoom(xPosEnemy, yPosEnemy));

            if (levelPlayer == 1) {
                location[yPosEnemy][xPosEnemy] = enemy;
            } else {
                invisibleLocation[yPosEnemy][xPosEnemy] = enemy;
            }
        }
        System.out.println("Enemies has spawn. Count is " + countEnemies);
    }

    public static void createItems() {
        countItems = (locWidth + locHeight) / 6;
        int xPosItems;
        int yPosItems;

        for (int i = 0; i < countItems; i++) {
                do {
                    xPosItems = random.nextInt(locWidth); //[0; locWidth)
                    yPosItems = random.nextInt(locHeight); //[0; locHeight)
                } while (!isEmptyRoom(xPosItems, yPosItems));

                char items;
                if (myRandomValueInt(0,1) == 0) {
                    items = sword;
                } else items = healing;

                if (levelPlayer == 1) {
                        location[yPosItems][xPosItems] = items;
                } else {
                        invisibleLocation[yPosItems][xPosItems] = items;
                }
        }
        System.out.println("Items has spawn. Count items is " + countItems);
    }

    public static void directionPlayer() {

        int currentX = xPosPlayer;
        int currentY = yPosPlayer;

        int playerMoveValue;

        do {
            System.out.print("Enter destination: (UP=" + moveUpPlayer + " | DOWN=" + moveDownPlayer +
                    " | LEFT=" + moveLeftPlayer + " | RIGHT=" + moveRightPlayer + ") >>> ");
            playerMoveValue = scanner.nextInt();

            switch (playerMoveValue) {
                case moveUpPlayer:
                    yPosPlayer -= 1;
                    break;
                case moveDownPlayer:
                    yPosPlayer += 1;
                    break;
                case moveLeftPlayer:
                    xPosPlayer -= 1;
                    break;
                case moveRightPlayer:
                    xPosPlayer += 1;
                    break;
            }

        } while (!isValidMovePlayer(currentX, currentY, xPosPlayer, yPosPlayer));

        playerNextMoveAction(currentX, currentY, xPosPlayer, yPosPlayer);
    }

    public static void playerNextMoveAction(int lastX, int lastY, int nextX, int nextY) {
        int action;
        if (levelPlayer == 1) {
            currentLocation = location;
        } else {
            currentLocation = invisibleLocation;
        }

            if (currentLocation[nextY][nextX] == enemy) {
                healthEnemy = myRandomValueInt(enemyValueMin, enemyValueMax);
                strEnemy = myRandomValueInt(enemyValueMin, enemyValueMax);
                System.out.println("ENEMY HP=" + healthEnemy + ", STR=" + strEnemy);
                while (healthPlayer > 0 && healthEnemy > 0) {
                    System.out.println("=====> START FIGHT <=====");
                    System.out.print("Enter fight action: " + fightPlayer + " >>> ");
                    action = scanner.nextInt();

                    switch (action) {
                        case fightPlayer:
                            healthPlayer -= strEnemy;
                            healthEnemy -= strPlayer;
                            System.out.println("Warning! Enemy give damage to " + namePlayer + " is " + strEnemy + ". " + namePlayer + " health is " + healthPlayer);
                            System.out.println(namePlayer + " give damage to enemy. Health enemy = " + healthEnemy);
                            break;
                    }
                }
                countEnemies--;
                System.out.println("Count enemies is " + countEnemies);
            } else if (currentLocation[nextY][nextX] == healing) {
                healBuff = myRandomValueInt(healingValueMin, healingValueMax);
                healthPlayer += healBuff;
                if (healthPlayer > 100) {
                    healthPlayer = 100;
                }
                System.out.println("Health player up to " + healBuff + ". Health player = " + healthPlayer);
            } else if (currentLocation[nextY][nextX] == sword) {
                swordDamage = strPlayer += 5;
                strPlayer += swordDamage;
                System.out.println("Strength player up to " + swordDamage + ". Strength player = " + strPlayer);
            }
            currentLocation[lastY][lastX] = readyRoom;
            currentLocation[nextY][nextX] = player;
    }

    public static boolean isValidMovePlayer(int currentX, int  currentY, int nextX, int nextY) {
        if (nextX >= 0 && nextX < locWidth && nextY >= 0 && nextY < locHeight) {
            System.out.println(namePlayer + " move to [" + nextX + ":" + nextY + "]");
            return true;
        } else {
            System.out.println("Invalid move! Try again!");
            xPosPlayer = currentX;
            yPosPlayer = currentY;
            return false;
        }
    }

    public static boolean isEmptyRoom(int x, int y) {
        if (levelPlayer == 1) {
            return location[y][x] == emptyRoom;
        } else {
            return invisibleLocation[y][x] == emptyRoom;
        }
    }

    public static void printLocation() {
        if (levelPlayer == 1) {
            System.out.println("=====> LOCATION <=====");
        for (int y = 0; y < locHeight; y++) {
            for (int x = 0; x < locWidth; x++) {
                System.out.print(location[y][x] + "|");
            }
            System.out.println();
        }
        System.out.println("======================");
        } else {
            System.out.println("=====> INVISIBLE LOCATION <=====");
            for (int y = 0; y < locHeight; y++) {
                for (int x = 0; x < locWidth; x++) {
                    System.out.print(invisibleLocation[y][x] + "|");
                }
                System.out.println();
            }
            System.out.println("================================");
        }
    }

    public static int myRandomValueInt(int min, int max) {
        return min + random.nextInt(max - min + 1);
    }

    public static boolean isALivePlayer() {
        return healthPlayer > 0;
    }

    public static boolean isReadyLocation() {
        for (int y = 0; y < locHeight; y++) {
            for (int x = 0; x < locWidth; x++) {
                if (levelPlayer == 1){
                if (location[y][x] == emptyRoom || location[y][x] == enemy || location[y][x] == healing || location[y][x] == sword) {
                    return false;
                    }
                } else {
                    if (invisibleLocation[y][x] == emptyRoom || invisibleLocation[y][x] == enemy || invisibleLocation[y][x] == healing || invisibleLocation[y][x] == sword) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

}