// clang-format off
// ============================================================================
// 3040. 相同分数的最大操作数目 II - 方法一：记忆化搜索
//
// 【算法思路】
// 第一次操作只有三种选择：删前两个、删后两个、或删首尾两个，因此所有后续操作的目标分数 s
// 也只可能是这三种和之一。
// 固定目标分数 s 后，定义 dfs(i, j) 表示在子数组 nums[i..j] 上能进行的最大操作次数：
// 若 j - i < 1 则无法操作返回 0；否则分别尝试三种删除方式（若两元素之和等于 s 则递归转移），
// 取最大值并记忆化存储到 f[i][j]。最终答案为 1 加上三种首次操作后的最大后续操作数。
//
// 【图示推演】
// 以 nums = [3, 2, 1, 2, 3, 4] 为例：
//   首次删前两个 (3+2=5): 剩余 [1, 2, 3, 4] -> 删首尾 (1+4=5) -> 删首尾 (2+3=5) -> 后续 2 次
//   首次删后两个 (3+4=7): 剩余 [3, 2, 1, 2] -> 均无法凑出 7 -> 后续 0 次
//   首次删首尾   (3+4=7): 剩余 [2, 1, 2, 3] -> 均无法凑出 7 -> 后续 0 次
// 最终返回 1 + max(2, 0, 0) = 3。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为数组长度，最多 3 组目标分数，每组状态数 O(n^2)，单次转移 O(1)。
// 空间复杂度：O(n^2)，记忆化数组 f 与递归栈所需空间。
// ============================================================================
// clang-format on

class Solution {
    private Integer[][] f;
    private int[] nums;
    private int s;
    private int n;

    public int maxOperations(int[] nums) {
        this.nums = nums;
        n = nums.length;
        // 分别枚举三种首次操作确定的目标分数并取最大值
        int a = g(2, n - 1, nums[0] + nums[1]);
        int b = g(0, n - 3, nums[n - 2] + nums[n - 1]);
        int c = g(1, n - 2, nums[0] + nums[n - 1]);
        return 1 + Math.max(a, Math.max(b, c));
    }

    private int g(int i, int j, int s) {
        f = new Integer[n][n];
        this.s = s;
        return dfs(i, j);
    }

    private int dfs(int i, int j) {
        if (j - i < 1) {
            return 0;
        }
        // 记忆化命中，直接返回区间 [i, j] 的最大操作次数
        if (f[i][j] != null) {
            return f[i][j];
        }
        int ans = 0;
        // 尝试删除当前区间最前面两个元素
        if (nums[i] + nums[i + 1] == s) {
            ans = Math.max(ans, 1 + dfs(i + 2, j));
        }
        // 尝试删除当前区间首尾两个元素
        if (nums[i] + nums[j] == s) {
            ans = Math.max(ans, 1 + dfs(i + 1, j - 1));
        }
        // 尝试删除当前区间最后面两个元素
        if (nums[j - 1] + nums[j] == s) {
            ans = Math.max(ans, 1 + dfs(i, j - 2));
        }
        return f[i][j] = ans;
    }
}