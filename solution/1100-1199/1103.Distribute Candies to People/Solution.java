// clang-format off
// ============================================================================
// 1103. 分糖果 II - 方法一：循环模拟
// 【算法思路】
// 按题意循环模拟发糖过程：第 i 次（从 0 开始计数）发给下标为 i % num_people 的小朋友。
// 每次应发 i + 1 颗糖果，若剩余糖果 candies 不足则将剩余全部发出，即发放 min(candies, i + 1) 颗，直到 candies 归零。
// 【图示推演】
// 以 candies = 7, num_people = 4 为例：
//   i=0: ans[0] += min(7, 1) = 1, 剩 6 -> [1, 0, 0, 0]
//   i=1: ans[1] += min(6, 2) = 2, 剩 4 -> [1, 2, 0, 0]
//   i=2: ans[2] += min(4, 3) = 3, 剩 1 -> [1, 2, 3, 0]
//   i=3: ans[3] += min(1, 4) = 1, 剩 0 -> [1, 2, 3, 1]
// 【复杂度分析】
// 时间复杂度：O(max(sqrt(candies), num_people))，发糖次数约为 sqrt(2 * candies)；空间复杂度：O(1)（不计返回数组）。
// ============================================================================
// clang-format on

class Solution {
    public int[] distributeCandies(int candies, int num_people) {
        int[] ans = new int[num_people];
        for (int i = 0; candies > 0; ++i) {
            // 向第 i % num_people 位小朋友发放 min(candies, i + 1) 颗糖
            ans[i % num_people] += Math.min(candies, i + 1);
            // 从剩余糖果中扣除本轮发放量
            candies -= Math.min(candies, i + 1);
        }
        return ans;
    }
}