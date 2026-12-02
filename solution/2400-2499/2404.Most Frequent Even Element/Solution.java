// clang-format off
// ============================================================================
// 2404. 出现最频繁的偶数元素 - 方法一：哈希表计数
// 【算法思路】
// 遍历数组 nums，使用哈希表 cnt 统计所有偶数元素的出现频次，奇数元素直接忽略。
// 随后遍历哈希表中的键值对 (x, v)，维护最大频次 mx 与对应最小偶数 ans（初值为 -1）：当 v > mx 或 (v == mx 且 x < ans) 时更新 ans 和 mx。
// 【图示推演】
// 以 nums = [0, 1, 2, 2, 4, 4, 1] 为例：
//   偶数频次表：cnt = {0: 1, 2: 2, 4: 2}
//   遍历更新：(0,1) -> ans=0,mx=1; (2,2) -> ans=2,mx=2; (4,2) -> 频次相同但 4>2 不更新
//   最终返回 2
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组长度，统计频次与寻找最优键均为线性。
// 空间复杂度：O(n)，哈希表最多存储 O(n) 个不同偶数。
// ============================================================================
// clang-format on

class Solution {
    public int mostFrequentEven(int[] nums) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : nums) {
            if (x % 2 == 0) {
                // 统计所有偶数元素的出现频次
                cnt.merge(x, 1, Integer::sum);
            }
        }
        int ans = -1, mx = 0;
        for (var e : cnt.entrySet()) {
            int x = e.getKey(), v = e.getValue();
            // 出现次数更多或次数相同但值更小时更新 ans
            if (mx < v || (mx == v && ans > x)) {
                ans = x;
                mx = v;
            }
        }
        // 返回最频繁的最小偶数，不存在时为 -1
        return ans;
    }
}