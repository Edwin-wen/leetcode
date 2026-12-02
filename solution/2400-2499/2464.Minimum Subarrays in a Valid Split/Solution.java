// clang-format off
// ============================================================================
// 2464. 有效分割中的最少子数组数目 - 方法一：记忆化搜索
// 【算法思路】
// 定义 dfs(i) 表示将子数组 nums[i..n-1] 合法分割所需的最少子数组数目。
// 枚举当前子数组的右端点 j (i <= j < n)，若 gcd(nums[i], nums[j]) > 1，则 [i, j] 构成合法段，可用 1 + dfs(j + 1) 更新答案。
// 使用记忆化数组 f[i] 缓存已计算的状态，若 dfs(0) 仍为无穷大则说明无解，返回 -1。
// 【图示推演】
// 示例: nums = [2, 6, 3, 4, 3], n = 5
// dfs(0): nums[0]=2
//   ├─ j=0: gcd(2,2)=2>1 -> 1 + dfs(1)
//   ├─ j=1: gcd(2,6)=2>1 -> 1 + dfs(2)
//   │   └─ dfs(2): nums[2]=3, j=4 时 gcd(3,3)=3>1 -> 1 + dfs(5) = 1
//   └─ j=3: gcd(2,4)=2>1 -> 1 + dfs(4) = 1 + 1 = 2
// 最终 dfs(0) = min(..., 1 + 1) = 2，对应分割 [2,6] | [3,4,3]。
// 【复杂度分析】
// 时间复杂度：O(n^2 * log M)，其中 n 为数组长度，M 为数组元素最大值，共 O(n^2) 次最大公约数计算。
// 空间复杂度：O(n)，记忆化数组及递归栈空间均为 O(n)。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private int[] f;
    private int[] nums;
    private int inf = 0x3f3f3f3f;

    public int validSubarraySplit(int[] nums) {
        n = nums.length;
        f = new int[n];
        this.nums = nums;
        int ans = dfs(0);
        return ans < inf ? ans : -1;
    }

    private int dfs(int i) {
        // 递归边界：下标到达末尾，无需再分割
        if (i >= n) {
            return 0;
        }
        // 状态已缓存时直接返回，避免重复搜索
        if (f[i] > 0) {
            return f[i];
        }
        int ans = inf;
        for (int j = i; j < n; ++j) {
            // 首尾最大公约数大于 1 时允许在此处切分
            if (gcd(nums[i], nums[j]) > 1) {
                // 尝试以 [i, j] 作为一段并更新最少段数
                ans = Math.min(ans, 1 + dfs(j + 1));
            }
        }
        f[i] = ans;
        return ans;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
