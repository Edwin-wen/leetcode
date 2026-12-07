// clang-format off
// ============================================================================
// 1569. 将子数组重新排列得到同一个二叉搜索树的方案数 - 方法一：组合计数 + 递归
// 【题目描述】
// 给你一个数组 nums 表示 1 到 n 的一个排列。我们按照元素在 nums 中的顺序依次插入一个初始为空的二叉搜索树（BST）。请你统计将 nums 重新排列后，统计满足如下条件的方案数：重排后得到的二叉搜索树与 nums 原本数字顺序得到的二叉搜索树相同。
//
// - 比方说，给你 nums = [2,1,3]，我们得到一棵 2 为根，1 为左孩子，3 为右孩子的树。数组 [2,3,1] 也能得到相同的 BST，但 [3,2,1] 会得到一棵不同的 BST 。
//
// 请你返回重排 nums 后，与原数组 nums 得到相同二叉搜索树的方案数。
//
// 由于答案可能会很大，请将结果对 10^9 + 7 取余数。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：nums = [2,1,3]
// 输出：1
// 解释：我们将 nums 重排， [2,3,1] 能得到相同的 BST 。没有其他得到相同 BST 的方案了。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：nums = [3,4,5,1,2]
// 输出：5
// 解释：下面 5 个数组会得到相同的 BST：
// [3,1,2,4,5]
// [3,1,4,2,5]
// [3,1,4,5,2]
// [3,4,1,2,5]
// [3,4,1,5,2]
//
// 示例 3：
//
// [图示见题面]
//
// 输入：nums = [1,2,3]
// 输出：0
// 解释：没有别的排列顺序能得到相同的 BST 。
//
// 提示：
//
// - 1 <= nums.length <= 1000
//
// - 1 <= nums[i] <= nums.length
//
// - nums 中所有数 互不相同 。
//
// 【算法思路】
// 1. 同一棵 BST 的根节点必须是序列首元素 nums[0]，其余元素按小于、大于 nums[0] 分为左子树序列 left（长 m）和右子树序列 right（长 n）。
// 2. 只要左右子树各自内部保持能建出相同子树的顺序，两者的相对位置可以任意交错，共有 C(m+n, m) 种交错方式。
// 3. 因此递推式为 dfs(nums) = C(m+n, m) * dfs(left) * dfs(right) (mod 10^9+7)，预处理杨辉三角组合数表，最终结果减 1 去掉原序列本身。
// 【图示推演】
// 以 nums = [3, 4, 5, 1, 2] 为例：
//   根 = 3 -> left = [1, 2] (m=2), right = [4, 5] (n=2)
//   dfs([1, 2]) = 1, dfs([4, 5]) = 1
//   dfs(nums) = C(4, 2) * 1 * 1 = 6，减去原序列本身得 6 - 1 = 5
// 【复杂度分析】
// 时间复杂度：O(n^2)，空间复杂度：O(n^2)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    private int[][] c;
    private final int mod = (int) 1e9 + 7;

    public int numOfWays(int[] nums) {
        int n = nums.length;
        c = new int[n][n];
        c[0][0] = 1;
        for (int i = 1; i < n; ++i) {
            c[i][0] = 1;
            for (int j = 1; j <= i; ++j) {
                // 杨辉三角预处理组合数并取模
                c[i][j] = (c[i - 1][j] + c[i - 1][j - 1]) % mod;
            }
        }
        List<Integer> list = new ArrayList<>();
        for (int x : nums) {
            list.add(x);
        }
        return (dfs(list) - 1 + mod) % mod;
    }

    private int dfs(List<Integer> nums) {
        if (nums.size() < 2) {
            return 1;
        }
        List<Integer> left = new ArrayList<>();
        List<Integer> right = new ArrayList<>();
        for (int x : nums) {
            // 按根节点值拆分左右子树元素列表
            if (x < nums.get(0)) {
                left.add(x);
            } else if (x > nums.get(0)) {
                right.add(x);
            }
        }
        int m = left.size(), n = right.size();
        int a = dfs(left), b = dfs(right);
        // 结合交错组合数 C[m+n][n] 计算总方案数
        return (int) ((long) a * b % mod * c[m + n][n] % mod);
    }
}