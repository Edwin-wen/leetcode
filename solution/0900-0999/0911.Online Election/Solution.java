// clang-format off
// ============================================================================
// 911. 在线选举 - 方法一：二分查找
//
// 【算法思路】
// 1. 预处理阶段：由于 times 严格递增，顺序遍历每张选票，用数组或哈希表 cnt 统计各候选人票数，用 cur 记录当前领先者。
// 2. 平局规则为最近获得投票者获胜，因此当 cnt[p] >= cnt[cur] 时更新 cur = p，并将每个投票时刻的领先者存入 wins[i]。
// 3. 查询阶段 q(t)：在有序数组 times 中二分查找最后一个 <= t 的下标 i（即第一个 > t 的位置减 1），返回 wins[i]。
//
// 【图示推演】
// persons = [0, 1, 1, 0, 0, 1, 0], times = [0, 5, 10, 15, 20, 25, 30]：
//   预处理 wins = [0, 1, 1, 0, 0, 1, 0]
//   q(12): times 中 <= 12 的最大时刻为 10 (下标 2) -> wins[2] = 1
//   q(24): times 中 <= 24 的最大时刻为 20 (下标 4) -> wins[4] = 0
//
// 【复杂度分析】
// - 时间复杂度：初始化 O(n)，单次查询 O(log n)。
// - 空间复杂度：O(n)，用于存储每个时刻的领先者 wins 与票数统计 cnt。
// ============================================================================
// clang-format on

class TopVotedCandidate {
    private int[] times;
    private int[] wins;

    public TopVotedCandidate(int[] persons, int[] times) {
        int n = persons.length;
        wins = new int[n];
        this.times = times;
        int[] cnt = new int[n];
        int cur = 0;
        for (int i = 0; i < n; ++i) {
            int p = persons[i];
            ++cnt[p];
            // 平局时最近得票者领先，故用 <= 判断是否更新领先者
            if (cnt[cur] <= cnt[p]) {
                cur = p;
            }
            // 记录第 i 次投票时刻的当前领先候选人
            wins[i] = cur;
        }
    }

    public int q(int t) {
        // 二分查找 t+1 的插入位置并减 1，得到最后一个 <= t 的下标
        int i = Arrays.binarySearch(times, t + 1);
        i = i < 0 ? -i - 2 : i - 1;
        return wins[i];
    }
}

/**
 * Your TopVotedCandidate object will be instantiated and called as such:
 * TopVotedCandidate obj = new TopVotedCandidate(persons, times);
 * int param_1 = obj.q(t);
 */