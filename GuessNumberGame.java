import java.util.Random;
import java.util.Scanner;

public class GuessNumberGame {
    private int targetNumber;
    private int minRange;
    private int maxRange;
    private int maxAttempts;
    private int currentAttempts;
    private boolean gameOver;
    private boolean isSingleMode;
    private Player player;
    private long startTime;
    private RankList rankList;
    
    public GuessNumberGame() {
        this.minRange = 1;
        this.maxRange = 100;
        this.maxAttempts = 0;
        this.currentAttempts = 0;
        this.gameOver = false;
        this.rankList = new RankList();
    }
    
    public void setRange(int maxRange) {
        this.maxRange = maxRange;
    }
    
    public void setMaxAttempts(int maxAttempts) {
        this.maxAttempts = maxAttempts;
    }
    
    public void startSingleMode(String playerName) {
        this.isSingleMode = true;
        this.player = new Player(playerName);
        this.player.setNumberRange(maxRange);
        generateRandomNumber();
        this.currentAttempts = 0;
        this.gameOver = false;
        this.startTime = System.currentTimeMillis();
        playGame();
    }
    
    public void startDoubleMode(String setterName, String guesserName) {
        this.isSingleMode = false;
        this.player = new Player(guesserName);
        this.player.setNumberRange(maxRange);
        inputTargetNumber(setterName);
        this.currentAttempts = 0;
        this.gameOver = false;
        this.startTime = System.currentTimeMillis();
        playGame();
    }
    
    private void generateRandomNumber() {
        Random random = new Random();
        this.targetNumber = random.nextInt(maxRange - minRange + 1) + minRange;
    }
    
    private void inputTargetNumber(String setterName) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n========================================");
        System.out.println("请出题者 " + setterName + " 输入一个 " + minRange + "-" + maxRange + " 之间的数字:");
        System.out.println("========================================");
        
        while (true) {
            try {
                int num = Integer.parseInt(scanner.nextLine());
                if (num >= minRange && num <= maxRange) {
                    this.targetNumber = num;
                    for (int i = 0; i < 50; i++) {
                        System.out.println();
                    }
                    System.out.println("数字已设置完成！现在轮到猜题者开始...");
                    break;
                } else {
                    System.out.println("请输入 " + minRange + " 到 " + maxRange + " 之间的数字！");
                }
            } catch (NumberFormatException e) {
                System.out.println("请输入有效的整数！");
            }
        }
    }
    
    private void playGame() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n========================================");
        System.out.println("游戏开始！");
        System.out.println("数字范围: " + minRange + " - " + maxRange);
        if (maxAttempts > 0) {
            System.out.println("剩余猜测次数: " + maxAttempts);
        }
        System.out.println("========================================");
        
        while (!gameOver) {
            System.out.print("\n请输入你的猜测: ");
            try {
                int guess = Integer.parseInt(scanner.nextLine());
                
                if (guess < minRange || guess > maxRange) {
                    System.out.println("提示: 请输入 " + minRange + " 到 " + maxRange + " 之间的数字！");
                    continue;
                }
                
                currentAttempts++;
                player.incrementGuessCount();
                
                if (guess == targetNumber) {
                    gameOver = true;
                    long endTime = System.currentTimeMillis();
                    long timeSpent = (endTime - startTime) / 1000;
                    player.setTimeSpent(timeSpent);
                    
                    System.out.println("\n🎉 恭喜你猜对了！");
                    System.out.println("========================================");
                    System.out.println("游戏结果:");
                    System.out.println("  目标数字: " + targetNumber);
                    System.out.println("  猜测次数: " + currentAttempts);
                    System.out.println("  用时: " + timeSpent + " 秒");
                    System.out.println("========================================");
                    
                    if (isSingleMode) {
                        rankList.addPlayer(player);
                        System.out.println("成绩已记录到排行榜！");
                    }
                } else if (guess > targetNumber) {
                    System.out.println("提示: 偏大！");
                    if (maxAttempts > 0) {
                        System.out.println("剩余次数: " + (maxAttempts - currentAttempts));
                    }
                } else {
                    System.out.println("提示: 偏小！");
                    if (maxAttempts > 0) {
                        System.out.println("剩余次数: " + (maxAttempts - currentAttempts));
                    }
                }
                
                if (maxAttempts > 0 && currentAttempts >= maxAttempts && !gameOver) {
                    gameOver = true;
                    System.out.println("\n😢 游戏结束！猜测次数已用完。");
                    System.out.println("正确答案是: " + targetNumber);
                }
                
            } catch (NumberFormatException e) {
                System.out.println("请输入有效的整数！");
            }
        }
    }
    
    public int getCurrentAttempts() {
        return currentAttempts;
    }
    
    public boolean isGameOver() {
        return gameOver;
    }
    
    public int getTargetNumber() {
        return targetNumber;
    }
}
