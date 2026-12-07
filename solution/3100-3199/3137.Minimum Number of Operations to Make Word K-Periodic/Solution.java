// clang-format off
// ============================================================================
// 3137. K 周期字符串需要的最少操作次数 - 方法一：计数
//
// 【算法思路】
// 每次操作可用任意一个起始下标为 k 的倍数的长度为 k 的子串，去替换另一个同类型的长度为 k 的子串。
// 将 word 按步长 k 划分为 n / k 个子串块，为使所有块相同且替换次数最少，只需保留出现频次最高的子串块，将其余块全部替换为它，最少操作次数为 n / k - mx。
//
// 【图示推演】
// 示例：word = 「leetcodeleet」, k = 4 (n = 12, 共 3 块)
//   按步长 4 切分：[「leet」, 「code」, 「leet」]
//   哈希表计数：cnt[「leet」] = 2, cnt[「code」] = 1
//   最大频次 mx = 2
//   最少操作次数 = 12 / 4 - 2 = 1（将 「code」 替换为 「leet」）
//
// 【复杂度分析】
// 时间复杂度：O(n)，按步长 k 切分并哈希计数，每个字符处理一次。
// 空间复杂度：O(n)，哈希表存储所有不同的长度为 k 的子串。
// ============================================================================
// clang-format on

class Solution {
    public int minimumOperationsToMakeKPeriodic(String word, int k) {
        Map<String, Integer> cnt = new HashMap<>();
        int n = word.length();
        int mx = 0;
        for (int i = 0; i < n; i += k) {
            // 统计每个长度为 k 的子串块频次并维护最大值 mx
            mx = Math.max(mx, cnt.merge(word.substring(i, i + k), 1, Integer::sum));
        }
        // 其余所有块均替换为最高频块，操作数为 n/k - mx
        return n / k - mx;
    }
}