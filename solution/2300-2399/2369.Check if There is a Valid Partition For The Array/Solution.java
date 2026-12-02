// clang-format off
// ============================================================================
// 2369. 检查数组是否存在有效划分 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i) 表示后缀 nums[i..] 是否存在有效划分，边界条件为 i >= n 时返回 true。
// 在位置 i 处尝试三种合法子数组：两相等（跳至 i+2）、三相等（跳至 i+3）、三连续递增（跳至 i+3），任一分支成功即可；使用记忆化数组 f[i] 缓存结果避免重复计算。
//
// 【图示推演】
// 示例：nums = [4, 4, 4, 5, 6]
//   dfs(0): 尝试 [4,4] -> dfs(2)
//   dfs(2): [4,5,6] 满足三连续递增 -> dfs(5) = true
//   回溯得 dfs(2)=true -> dfs(0)=true
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个状态 i 至多计算一次。
// 空间复杂度：O(n)，用于记忆化数组及递归栈。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private int[] nums;
    private Boolean[] f;

    public boolean validPartition(int[] nums) {
        n = nums.length;
        this.nums = nums;
        f = new Boolean[n];
        return dfs(0);
    }

    private boolean dfs(int i) {
        if (i >= n) {
            return true;
        }
        // 命中记忆化结果直接返回
        if (f[i] != null) {
            return f[i];
        }
        // 判断从 i 起能否构成两相等、三相等或三连续递增块
        boolean a = i + 1 < n && nums[i] == nums[i + 1];
        boolean b = i + 2 < n && nums[i] == nums[i + 1] && nums[i + 1] == nums[i + 2];
        boolean c = i + 2 < n && nums[i + 1] - nums[i] == 1 && nums[i + 2] - nums[i + 1] == 1;
        // 递归验证剩余后缀并缓存当前状态
        return f[i] = ((a && dfs(i + 2)) || ((b || c) && dfs(i + 3)));
    }
}
