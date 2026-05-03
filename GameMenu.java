import java.util.Scanner;

public class GameMenu {
    private Scanner scanner;
    private RankList rankList;
    private int selectedRange;
    private int selectedAttempts;
    
    public GameMenu() {
        this.scanner = new Scanner(System.in);
        this.rankList = new RankList();
        this.selectedRange = 100;
        this.selectedAttempts = 0;
    }
    
    public void showMainMenu() {
        while (true) {
            System.out.println("\n========================================");
            System.out.println("           猜数字游戏");
            System.out.println("========================================");
            System.out.println("当前设置:");
            System.out.println("  数字范围: 1-" + selectedRange);
            System.out.println("  猜测次数限制: " + (selectedAttempts > 0 ? selectedAttempts + " 次" : "无限制"));
            System.out.println("----------------------------------------");
            System.out.println("1. 开始单人模式");
            System.out.println("2. 开始双人模式");
            System.out.println("3. 游戏设置");
            System.out.println("4. 查看排行榜");
            System.out.println("5. 清空排行榜");
            System.out.println("0. 退出游戏");
            System.out.println("========================================");
            System.out.print("请选择选项: ");
            
            String input = scanner.nextLine();
            switch (input) {
                case "1":
                    startSingleMode();
                    break;
                case "2":
                    startDoubleMode();
                    break;
                case "3":
                    showSettingsMenu();
                    break;
                case "4":
                    rankList.display();
                    break;
                case "5":
                    confirmClearRankList();
                    break;
                case "0":
                    System.out.println("感谢游玩！再见！");
                    return;
                default:
                    System.out.println("无效的选项，请重新输入！");
            }
        }
    }
    
    private void startSingleMode() {
        System.out.println("\n========================================");
        System.out.println("           单人模式");
        System.out.println("========================================");
        System.out.print("请输入玩家名称: ");
        String playerName = scanner.nextLine();
        if (playerName.trim().isEmpty()) {
            playerName = "匿名玩家";
        }
        
        GuessNumberGame game = new GuessNumberGame();
        game.setRange(selectedRange);
        game.setMaxAttempts(selectedAttempts);
        game.startSingleMode(playerName);
        
        askPlayAgain();
    }
    
    private void startDoubleMode() {
        System.out.println("\n========================================");
        System.out.println("           双人模式");
        System.out.println("========================================");
        System.out.print("请输入出题者名称: ");
        String setterName = scanner.nextLine();
        if (setterName.trim().isEmpty()) {
            setterName = "出题者";
        }
        
        System.out.print("请输入猜题者名称: ");
        String guesserName = scanner.nextLine();
        if (guesserName.trim().isEmpty()) {
            guesserName = "猜题者";
        }
        
        GuessNumberGame game = new GuessNumberGame();
        game.setRange(selectedRange);
        game.setMaxAttempts(selectedAttempts);
        game.startDoubleMode(setterName, guesserName);
        
        askPlayAgain();
    }
    
    private void showSettingsMenu() {
        while (true) {
            System.out.println("\n========================================");
            System.out.println("           游戏设置");
            System.out.println("========================================");
            System.out.println("当前设置:");
            System.out.println("  数字范围: 1-" + selectedRange);
            System.out.println("  猜测次数限制: " + (selectedAttempts > 0 ? selectedAttempts + " 次" : "无限制"));
            System.out.println("----------------------------------------");
            System.out.println("1. 设置数字范围");
            System.out.println("2. 设置猜测次数限制");
            System.out.println("0. 返回主菜单");
            System.out.println("========================================");
            System.out.print("请选择选项: ");
            
            String input = scanner.nextLine();
            switch (input) {
                case "1":
                    setNumberRange();
                    break;
                case "2":
                    setAttemptsLimit();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("无效的选项，请重新输入！");
            }
        }
    }
    
    private void setNumberRange() {
        System.out.println("\n========================================");
        System.out.println("           选择数字范围");
        System.out.println("========================================");
        System.out.println("1. 1 - 100");
        System.out.println("2. 1 - 200");
        System.out.println("========================================");
        System.out.print("请选择: ");
        
        String input = scanner.nextLine();
        switch (input) {
            case "1":
                selectedRange = 100;
                System.out.println("数字范围已设置为 1-100");
                break;
            case "2":
                selectedRange = 200;
                System.out.println("数字范围已设置为 1-200");
                break;
            default:
                System.out.println("无效的选项，保持当前设置。");
        }
    }
    
    private void setAttemptsLimit() {
        System.out.println("\n========================================");
        System.out.println("           设置猜测次数限制");
        System.out.println("========================================");
        System.out.println("请输入最大猜测次数（输入0表示无限制）: ");
        System.out.print("> ");
        
        try {
            int limit = Integer.parseInt(scanner.nextLine());
            if (limit >= 0) {
                selectedAttempts = limit;
                if (limit == 0) {
                    System.out.println("已设置为无限制模式。");
                } else {
                    System.out.println("猜测次数限制已设置为 " + limit + " 次。");
                }
            } else {
                System.out.println("请输入非负整数！");
            }
        } catch (NumberFormatException e) {
            System.out.println("请输入有效的整数！");
        }
    }
    
    private void confirmClearRankList() {
        System.out.println("\n========================================");
        System.out.println("           确认清空排行榜");
        System.out.println("========================================");
        System.out.print("确定要清空排行榜吗？此操作不可恢复！(y/n): ");
        
        String input = scanner.nextLine().trim().toLowerCase();
        if (input.equals("y") || input.equals("yes")) {
            rankList.clear();
        } else {
            System.out.println("已取消清空操作。");
        }
    }
    
    private void askPlayAgain() {
        while (true) {
            System.out.println("\n========================================");
            System.out.print("是否再来一局？(y/n): ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) {
                System.out.println("返回主菜单...");
                return;
            } else if (input.equals("n") || input.equals("no")) {
                System.out.println("感谢游玩！再见！");
                System.exit(0);
            } else {
                System.out.println("请输入 y 或 n！");
            }
        }
    }
}
