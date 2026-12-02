// clang-format off
// ============================================================================
// 2260. 必须拿起的最小连续卡牌数 - 方法一：哈希表记录最近下标
// 【算法思路】
// 包含一对相同卡牌的最短连续子数组，其左右端点必然是同一牌值的相邻两次出现。
// 遍历数组 cards，用哈希表 last 记录每种牌值最近一次出现的下标：若当前牌值 x 已在 last 中，则用 i - last[x] + 1 更新最小长度 ans，随后更新 last[x] = i。
// 遍历结束后若未找到任何重复卡牌则返回 -1，否则返回 ans。
// 【图示推演】
// 以 cards = [3, 4, 2, 3, 4, 7] 为例：
//   i=0 (3): last={3:0}
//   i=1 (4): last={3:0, 4:1}
//   i=2 (2): last={3:0, 4:1, 2:2}
//   i=3 (3): 命中 last[3]=0 -> 长度 3-0+1 = 4, ans=4, last[3]=3
//   i=4 (4): 命中 last[4]=1 -> 长度 4-1+1 = 4, ans=4, last[4]=4
// 最终返回 4。
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为卡牌数量，单次线性遍历。
// 空间复杂度：O(n)，哈希表最多存储 n 种不同卡牌。
// ============================================================================
// clang-format on

class Solution {
    public int minimumCardPickup(int[] cards) {
        Map<Integer, Integer> last = new HashMap<>();
        int n = cards.length;
        int ans = n + 1;
        for (int i = 0; i < n; ++i) {
            if (last.containsKey(cards[i])) {
                // 若该牌值之前出现过，用相邻两次出现距离更新最小长度
                ans = Math.min(ans, i - last.get(cards[i]) + 1);
            }
            // 更新当前卡牌最近一次出现的下标
            last.put(cards[i], i);
        }
        return ans > n ? -1 : ans;
    }
}