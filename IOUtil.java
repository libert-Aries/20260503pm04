import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class IOUtil {
    private static final String RANK_FILE = "ranklist.dat";
    
    public static void saveRankList(List<Player> players) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(RANK_FILE))) {
            oos.writeObject(players);
        } catch (IOException e) {
            System.out.println("保存排行榜失败: " + e.getMessage());
        }
    }
    
    @SuppressWarnings("unchecked")
    public static List<Player> loadRankList() {
        List<Player> players = new ArrayList<>();
        File file = new File(RANK_FILE);
        if (!file.exists()) {
            return players;
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(RANK_FILE))) {
            Object obj = ois.readObject();
            if (obj instanceof List) {
                players = (List<Player>) obj;
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("加载排行榜失败: " + e.getMessage());
        }
        return players;
    }
    
    public static void clearRankList() {
        File file = new File(RANK_FILE);
        if (file.exists()) {
            file.delete();
        }
    }
}
