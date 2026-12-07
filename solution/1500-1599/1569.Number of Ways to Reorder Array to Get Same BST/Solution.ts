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

function numOfWays(nums: number[]): number {
    const n = nums.length;
    const mod = 1e9 + 7;
    const c = new Array(n).fill(0).map(() => new Array(n).fill(0));
    c[0][0] = 1;
    for (let i = 1; i < n; ++i) {
        c[i][0] = 1;
        for (let j = 1; j <= i; ++j) {
            // 预处理组合数表 C[i][j]
            c[i][j] = (c[i - 1][j - 1] + c[i - 1][j]) % mod;
        }
    }
    const dfs = (nums: number[]): number => {
        if (nums.length < 2) {
            return 1;
        }
        const left: number[] = [];
        const right: number[] = [];
        for (let i = 1; i < nums.length; ++i) {
            // 按根节点大小分离左、右子树序列
            if (nums[i] < nums[0]) {
                left.push(nums[i]);
            } else {
                right.push(nums[i]);
            }
        }
        const m = left.length;
        const n = right.length;
        const a = dfs(left);
        const b = dfs(right);
        // 使用 BigInt 防止乘法溢出，计算总方案数并取模
        return Number((BigInt(c[m + n][m]) * BigInt(a) * BigInt(b)) % BigInt(mod));
    };
    return (dfs(nums) - 1 + mod) % mod;
}
