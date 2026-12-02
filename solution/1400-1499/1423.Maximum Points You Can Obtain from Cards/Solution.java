// clang-format off
// ============================================================================
// 1423. 可获得的最大点数 - 方法一：滑动窗口
// 【算法思路】
// 每次只能从数组开头或末尾取牌，共取 k 张，等价于从左端取 i 张、从右端取 k - i 张（0 <= i <= k）。
// 初始时先取右端最后 k 张卡牌，计算其点数和 s 并作为初始答案 ans（对应 i = 0）。
// 随后 i 从 0 到 k - 1 依次枚举：每次加入左端新牌 cardPoints[i]，同时移出右端窗口最左的牌 cardPoints[n - k + i]，O(1) 更新窗口和 s 并维护最大值 ans。
// 【图示推演】
// cardPoints = [1, 2, 3, 4, 5, 6, 1], k = 3, n = 7
// 初始 (左0右3): [5, 6, 1] -> s = 12, ans = 12
// i=0 (左1右2): +1 -5 -> [1 | 6, 1] -> s = 8
// i=1 (左2右1): +2 -6 -> [1, 2 | 1] -> s = 4
// i=2 (左3右0): +3 -1 -> [1, 2, 3] -> s = 6 -> 返回 ans = 12
// 【复杂度分析】
// 时间复杂度：O(k)，初始化右端 k 张牌与滑动替换 k 次均为 O(k)。
// 空间复杂度：O(1)，仅需常数额外空间（部分语言切片求和为 O(k)）。
// ============================================================================
// clang-format on

class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int s = 0, n = cardPoints.length;
        // 先累加右端最后 k 张卡牌的点数
        for (int i = n - k; i < n; ++i) {
            s += cardPoints[i];
        }
        int ans = s;
        for (int i = 0; i < k; ++i) {
            // 滑动窗口：加入左端 cardPoints[i]，减去右端 cardPoints[n-k+i]
            s += cardPoints[i] - cardPoints[n - k + i];
            ans = Math.max(ans, s);
        }
        return ans;
    }
}