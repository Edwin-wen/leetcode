// clang-format off
// ============================================================================
// 3711. 不出现负余额的最大交易额 - 方法一：贪心 + 有序集合
//
// 【算法思路】
// 1. 反悔贪心：顺序遍历每笔交易，先尝试全部执行（累加到余额 s 并将交易额加入有序集合，ans 初始为 n）。
// 2. 一旦余额 s < 0，说明前面已选的交易中必须放弃至少一笔负交易；为了在放弃最少笔数的前提下使余额恢复最多，应贪心移除有序集合中最小（负得最多）的交易额 y，将 s -= y 且 ans--，直到 s >= 0。
// 3. 遍历结束后，剩余保留的交易笔数 ans 即为最大交易次数。
//
// 【图示推演】
// 示例: transactions = [2, -5, 3, -1, -2], 初始 ans=5, s=0
//   x=2:  s=2,  st={2}
//   x=-5: s=-3, st={-5,2} -> s<0 弹出最小 -5 -> s=2, ans=4, st={2}
//   x=3:  s=5,  st={2,3}
//   x=-1: s=4,  st={-1,2,3}
//   x=-2: s=2,  st={-2,-1,2,3} -> 返回 ans = 4
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，每笔交易最多入集合和出集合各一次，单次操作 O(log n)。
// 空间复杂度：O(n)，有序集合最多存储 n 个元素。
// ============================================================================
// clang-format on

class Solution {
    public int maxTransactions(int[] transactions) {
        // TreeMap 维护已选交易额及其频次，便于取出最小值
        TreeMap<Integer, Integer> tm = new TreeMap<>();
        int ans = transactions.length;
        long s = 0;
        for (int x : transactions) {
            s += x;
            tm.merge(x, 1, Integer::sum);
            // 余额为负时，反悔并移除已选交易中金额最小的一笔
            while (s < 0) {
                int y = tm.firstKey();
                // 恢复余额并减少保留的交易次数
                s -= y;
                --ans;
                if (tm.merge(y, -1, Integer::sum) == 0) {
                    tm.remove(y);
                }
            }
        }
        return ans;
    }
}
