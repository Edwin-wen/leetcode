// clang-format off
// ============================================================================
// 198. 打家劫舍 - 方法一：记忆化搜索
//
// 【算法思路】
// 由于相邻两间房屋不能同时偷窃，定义 dfs(i) 表示从第 i 间房屋起往后能偷窃到的最高金额，答案即为 dfs(0)。
// 站在第 i 间房屋前只有两种选择：偷第 i 间（则第 i+1 间不能偷，总收益为 nums[i] + dfs(i + 2)），或不偷第 i 间（总收益为 dfs(i + 1)），两者取较大值。
// 使用数组或缓存表 f[i] 记录已计算的结果，使每个下标至多递归计算一次，消除指数级重叠子问题。
//
// 【图示推演】
// 示例：nums = [1, 2, 3, 1]
// dfs(3) = max(1 + 0, 0) = 1
// dfs(2) = max(3 + 0, dfs(3)=1) = 3
// dfs(1) = max(2 + dfs(3)=1, dfs(2)=3) = 3
// dfs(0) = max(1 + dfs(2)=3, dfs(1)=3) = 4 -> 返回 4
//
// 【复杂度分析】
// - 时间复杂度：O(n)，共有 n 个状态，每个状态只计算一次（n 为房屋数量）。
// - 空间复杂度：O(n)，记忆化数组与递归栈均占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    private Integer[] f;
    private int[] nums;

    public int rob(int[] nums) {
        this.nums = nums;
        f = new Integer[nums.length];
        return dfs(0);
    }

    private int dfs(int i) {
        // 递归出口：超出房屋下标范围返回 0
        if (i >= nums.length) {
            return 0;
        }
        // 利用包装类 Integer 判 null 作为未访问标记
        if (f[i] == null) {
            // 状态转移：偷当前间跳两步 vs 不偷当前间走一步
            f[i] = Math.max(nums[i] + dfs(i + 2), dfs(i + 1));
        }
        return f[i];
    }
}
