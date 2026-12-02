// clang-format off
// ============================================================================
// 1733. 需要教语言的最少人数 - 方法一：贪心 + 频次统计
//
// 【算法思路】
// 题目只允许选择一门语言进行教学，且好友关系无传递性，因此只需关注当前无法沟通的好友对。
// 1. 遍历所有好友关系 (u, v)，若两人掌握的语言集合没有交集，则将 u 和 v 加入待解决集合 s。
// 2. 贪心策略：为了让集合 s 中所有人都掌握同一门语言，应选择 s 中已有最多人掌握的那门语言（人数记为 mx），则只需教剩余的 |s| - mx 个人即可。
//
// 【图示推演】
// 例：n = 3, languages = [[2], [1,3], [1,2], [3]], friendships = [[1,4], [1,2], [3,4], [2,3]]
//   检查好友对：
//     (1,4): {2}∩{3}=∅ -> 加入 s
//     (1,2): {2}∩{1,3}=∅ -> 加入 s
//     (3,4): {1,2}∩{3}=∅ -> 加入 s
//     (2,3): {1,3}∩{1,2}={1} -> 可沟通，跳过
//   待解决集合 s = {1, 2, 3, 4}（|s|=4），各语言掌握人数：语言1:2, 语言2:2, 语言3:2
//   选任意掌握人数最多(mx=2)的语言，最少需教 4 - 2 = 2 人
//
// 【复杂度分析】
// - 时间复杂度：O(k * n + m * n)，其中 k 为好友对数，m 为用户数，n 为语言种数（检查每对好友交集最坏 O(n^2)，或 O(n) 若用哈希）。
// - 空间复杂度：O(m + n)，用于存储无法沟通的用户集合 s 与各语言掌握人数数组 cnt。
// ============================================================================
// clang-format on

class Solution {
    public int minimumTeachings(int n, int[][] languages, int[][] friendships) {
        Set<Integer> s = new HashSet<>();
        for (var e : friendships) {
            int u = e[0], v = e[1];
            // 收集所有无法沟通的好友两端到集合 s
            if (!check(u, v, languages)) {
                s.add(u);
                s.add(v);
            }
        }
        if (s.isEmpty()) {
            return 0;
        }
        int[] cnt = new int[n + 1];
        for (int u : s) {
            for (int l : languages[u - 1]) {
                // 统计集合 s 中各语言的掌握人数
                ++cnt[l];
            }
        }
        int mx = 0;
        for (int v : cnt) {
            mx = Math.max(mx, v);
        }
        // 贪心选择最普及的语言，返回最少需教人数 |s| - mx
        return s.size() - mx;
    }

    // 检查两名好友是否掌握共同语言
    private boolean check(int u, int v, int[][] languages) {
        for (int x : languages[u - 1]) {
            for (int y : languages[v - 1]) {
                if (x == y) {
                    return true;
                }
            }
        }
        return false;
    }
}