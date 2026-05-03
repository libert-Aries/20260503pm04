public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("         欢迎来到猜数字游戏！");
        System.out.println("========================================");
        System.out.println("游戏说明:");
        System.out.println("  - 单人模式: 系统随机生成数字，你来猜");
        System.out.println("  - 双人模式: 一人出题，一人猜");
        System.out.println("  - 猜对后记录成绩到排行榜（单人模式）");
        System.out.println("========================================");
        
        GameMenu menu = new GameMenu();
        menu.showMainMenu();
    }
}
