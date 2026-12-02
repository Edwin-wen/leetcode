// clang-format off
// ============================================================================
// 1244. 力扣排行榜 - 方法一：哈希表 + 有序集合
//
// 【算法思路】
// 使用哈希表 d 记录每位参赛者 playerId 对应的当前总分，实现 O(1) 查询与更新；同时使用有序多重集合（如 multiset、TreeMap 或 SortedList）维护所有参赛者的分数顺序。
// addScore(playerId, score)：若选手已在榜上，先从有序集合中删除其旧分数，更新哈希表后再插入新分数。
// top(K)：直接从有序集合最高分一端累加前 K 个分数；reset(playerId)：从哈希表和有序集合中同步移除该选手的当前分数。
//
// 【图示推演】
// addScore(1,73), (2,56), (3,39), (4,51), (5,4)
// d = {1:73, 2:56, 3:39, 4:51, 5:4}, rank(降序) = [73, 56, 51, 39, 4]
// top(1) -> 73; reset(1), reset(2) -> rank = [51, 39, 4]
// addScore(2,51) -> rank = [51, 51, 39, 4]; top(3) -> 51+51+39 = 141
//
// 【复杂度分析】
// 时间复杂度：addScore 和 reset 为 O(log n)，top(K) 为 O(K)（或 O(K log n)）。
// 空间复杂度：O(n)，其中 n 为当前在榜参赛者人数。
// ============================================================================
// clang-format on

class Leaderboard {
    private Map<Integer, Integer> d = new HashMap<>();
    private TreeMap<Integer, Integer> rank = new TreeMap<>((a, b) -> b - a);

    public Leaderboard() {
    }

    public void addScore(int playerId, int score) {
        d.merge(playerId, score, Integer::sum);
        int newScore = d.get(playerId);
        // 选手已有旧分时，先将旧分在降序 TreeMap 中的频次减 1
        if (newScore != score) {
            rank.merge(newScore - score, -1, Integer::sum);
        }
        rank.merge(newScore, 1, Integer::sum);
    }

    public int top(int K) {
        int ans = 0;
        for (var e : rank.entrySet()) {
            int score = e.getKey(), cnt = e.getValue();
            // 按分数从高到低批量累加，每次最多取剩余所需的 K 个
            cnt = Math.min(cnt, K);
            ans += score * cnt;
            K -= cnt;
            if (K == 0) {
                break;
            }
        }
        return ans;
    }

    public void reset(int playerId) {
        int score = d.remove(playerId);
        // 将选手旧分频次减 1，若归零则从 TreeMap 中移除该键
        if (rank.merge(score, -1, Integer::sum) == 0) {
            rank.remove(score);
        }
    }
}

/**
 * Your Leaderboard object will be instantiated and called as such:
 * Leaderboard obj = new Leaderboard();
 * obj.addScore(playerId,score);
 * int param_2 = obj.top(K);
 * obj.reset(playerId);
 */