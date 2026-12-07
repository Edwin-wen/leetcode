// clang-format off
// ============================================================================
// 3224. 使差值相等的最少数组改动次数 - 方法一：差分数组
// 【算法思路】
// 将对称位置数对 (nums[i], nums[n - 1 - i]) 记为 (x, y) 且 x <= y。目标差值 X 范围为 [0, k]。
// 对每一对 (x, y)：当 X = y - x 时需改动 0 次；当 X <= max(y, k - x) 且 X != y - x 时只需改一个数（1 次）；当 X > max(y, k - x) 时两个数都必须改（2 次）。
// 用差分数组 d 记录每对数在各差值区间上的改动次数增量，最后求差分数组前缀和的最小值即为答案。
// 【图示推演】
// 以一对 (x=1, y=3), k=4 为例，y-x=2, max(y, k-x)=3：
// X=0,1: 需改 1 次 -> d[0]+=1, d[2]-=1
// X=2:   需改 0 次
// X=3:   需改 1 次 -> d[3]+=1, d[4]-=1
// X=4:   需改 2 次 -> d[4]+=2
// 汇总所有数对后求前缀和 min(prefix(d)) 即最优 X 对应的最少改动次数。
// 【复杂度分析】
// 时间复杂度 O(n + k)，空间复杂度 O(k)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    public int minChanges(int[] nums, int k) {
        int[] d = new int[k + 2];
        int n = nums.length;
        for (int i = 0; i < n / 2; ++i) {
            int x = Math.min(nums[i], nums[n - i - 1]);
            int y = Math.max(nums[i], nums[n - i - 1]);
            // 差分更新 [0, y-x-1] 区间代价为 1
            d[0] += 1;
            d[y - x] -= 1;
            // 差分更新 [y-x+1, max(y, k-x)] 区间代价为 1
            d[y - x + 1] += 1;
            d[Math.max(y, k - x) + 1] -= 1;
            // 差分更新 [max(y, k-x)+1, k] 区间代价为 2
            d[Math.max(y, k - x) + 1] += 2;
        }
        int ans = n, s = 0;
        for (int x : d) {
            s += x;
            ans = Math.min(ans, s);
        }
        return ans;
    }
}