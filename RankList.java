import java.util.Collections;
import java.util.List;

public class RankList {
    private List<Player> players;
    
    public RankList() {
        this.players = IOUtil.loadRankList();
    }
    
    public void addPlayer(Player player) {
        players.add(player);
        Collections.sort(players);
        if (players.size() > 10) {
            players = players.subList(0, 10);
        }
        IOUtil.saveRankList(players);
    }
    
    public void display() {
        if (players.isEmpty()) {
            System.out.println("========================================");
            System.out.println("           排行榜为空");
            System.out.println("========================================");
            return;
        }
        
        System.out.println("========================================");
        System.out.println("           猜数字游戏排行榜");
        System.out.println("========================================");
        System.out.printf("%-4s %-12s %-8s %-8s %-8s%n", 
                "排名", "玩家名", "次数", "用时(秒)", "范围");
        System.out.println("----------------------------------------");
        
        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);
            System.out.printf("%-4d %-12s %-8d %-8d %-8s%n",
                    i + 1, p.getName(), p.getGuessCount(), 
                    p.getTimeSpent(), "1-" + p.getNumberRange());
        }
        System.out.println("========================================");
    }
    
    public void clear() {
        players.clear();
        IOUtil.clearRankList();
        System.out.println("排行榜已清空！");
    }
    
    public List<Player> getPlayers() {
        return players;
    }
}
