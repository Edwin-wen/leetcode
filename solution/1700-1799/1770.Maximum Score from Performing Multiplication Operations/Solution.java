// clang-format off
// ============================================================================
// 1770. 执行乘法运算的最大分数 - 方法一：记忆化搜索
//
// 【算法思路】
// 每步只能从 nums 头部或尾部取一个元素与 multipliers[k] 相乘。设已从头部取了 i 个、从尾部取了 j 个，则当前步数 k = i + j。
// 定义 dfs(i, j) 表示在已取前 i 个和后 j 个的局面下，剩余操作能获得的最大分数。
// 转移为取头部 nums[i] 或取尾部 nums[n - 1 - j] 两种选择的最大值，配合二维数组 f 记忆化避免重复计算。
//
// 【图示推演】
// 以 nums = [1, 2, 3], multipliers = [3, 2, 1] 为例 (n=3, m=3)：
//   dfs(0,0), k=0: max(1*3 + dfs(1,0), 3*3 + dfs(0,1))
//   dfs(0,1), k=1: max(1*2 + dfs(1,1), 2*2 + dfs(0,2)) = 4 + 1 = 5
//   dfs(0,2), k=2: max(1*1 + 0, 1*1 + 0) = 1
//   故 dfs(0,0) = 9 + 5 = 14
//
// 【复杂度分析】
// 时间复杂度：O(m^2)，状态 (i, j) 满足 i + j < m，共 O(m^2) 个状态，每状态转移 O(1)。
// 空间复杂度：O(m^2)，用于记忆化表与递归调用栈。
// ============================================================================
// clang-format on

class Solution {
    private Integer[][] f;
    private int[] multipliers;
    private int[] nums;
    private int n;
    private int m;

    public int maximumScore(int[] nums, int[] multipliers) {
        n = nums.length;
        m = multipliers.length;
        f = new Integer[m][m];
        this.nums = nums;
        this.multipliers = multipliers;
        return dfs(0, 0);
    }

    private int dfs(int i, int j) {
        // 边界条件：完成全部 m 步操作返回 0
        if (i >= m || j >= m || (i + j) >= m) {
            return 0;
        }
        // 已缓存过状态 (i, j) 则直接返回
        if (f[i][j] != null) {
            return f[i][j];
        }
        int k = i + j;
        // 分别递归取左端与右端元素并取较大值存入 f[i][j]
        int a = dfs(i + 1, j) + nums[i] * multipliers[k];
        int b = dfs(i, j + 1) + nums[n - 1 - j] * multipliers[k];
        f[i][j] = Math.max(a, b);
        return f[i][j];
    }
}