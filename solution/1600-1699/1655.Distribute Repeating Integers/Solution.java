// clang-format off
// ============================================================================
// 1655. 分配重复整数 - 方法一：状态压缩动态规划 + 子集枚举
//
// 【题目描述】
// 给你一个长度为 n 的整数数组 nums ，这个数组中至多有 50 个不同的值。同时你有 m 个顾客的订单 quantity ，其中，整数 quantity[i] 是第 i 位顾客订单的数目。请你判断是否能将 nums 中的整数分配给这些顾客，且满足：
//
// - 第 i 位顾客 恰好 有 quantity[i] 个整数。
//
// - 第 i 位顾客拿到的整数都是 相同的 。
//
// - 每位顾客都满足上述两个要求。
//
// 如果你可以分配 nums 中的整数满足上面的要求，那么请返回 true ，否则返回 false 。
//
// 示例 1：
//
// 输入：nums = [1,2,3,4], quantity = [2]
// 输出：false
// 解释：第 0 位顾客没办法得到两个相同的整数。
//
// 示例 2：
//
// 输入：nums = [1,2,3,3], quantity = [2]
// 输出：true
// 解释：第 0 位顾客得到 [3,3] 。整数 [1,2] 都没有被使用。
//
// 示例 3：
//
// 输入：nums = [1,1,2,2], quantity = [2,2]
// 输出：true
// 解释：第 0 位顾客得到 [1,1] ，第 1 位顾客得到 [2,2] 。
//
// 提示：
//
// - n == nums.length
//
// - 1 <= n <= 10^5
//
// - 1 <= nums[i] <= 1000
//
// - m == quantity.length
//
// - 1 <= m <= 10
//
// - 1 <= quantity[i] <= 10^5
//
// - nums 中至多有 50 个不同的数字。
//
// 【算法思路】
// 统计 nums 中每种不同数字的出现频次存入 arr（长度 n <= 50），顾客数 m <= 10，可用 m 位二进制掩码表示顾客子集。
// 先预处理每个顾客子集掩码 i 所需的总整数个数 s[i]。
// 定义 f[i][j] 表示前 i + 1 种数字能否满足顾客集合 j：若 f[i - 1][j] 已为真则直接继承；
// 否则枚举 j 的非空子集 k 分给第 i 种数字，当 s[k] <= arr[i] 且剩余集合 j ^ k 可由前 i 种数字满足时，f[i][j] = true。
//
// 【图示推演】
// 示例：nums = [1,1,2,2], quantity = [2,2] -> arr = [2, 2], m = 2
//   子集和 s: s[00]=0, s[01]=2, s[10]=2, s[11]=4
//   i=0 (arr[0]=2): f[0][01]=true, f[0][10]=true, f[0][11]=false
//   i=1 (arr[1]=2): 枚举 j=11 的子集 k=01 -> s[01]<=2 且 f[0][10]=true -> f[1][11]=true
//   最终返回 f[1][11] = true
//
// 【复杂度分析】
// 时间复杂度：O(n * 3^m)，其中 n 为不同数字个数（<= 50），m 为顾客数（<= 10），枚举所有子集的子集总数为 3^m。
// 空间复杂度：O(n * 2^m)，DP 状态表空间。
// ============================================================================
// clang-format on

class Solution {
    public boolean canDistribute(int[] nums, int[] quantity) {
        int m = quantity.length;
        int[] s = new int[1 << m];
        for (int i = 1; i < 1 << m; ++i) {
            for (int j = 0; j < m; ++j) {
                if ((i >> j & 1) != 0) {
                    // 递推预处理每个顾客子集 i 的订单总需求 s[i]
                    s[i] = s[i ^ (1 << j)] + quantity[j];
                    break;
                }
            }
        }
        Map<Integer, Integer> cnt = new HashMap<>(50);
        for (int x : nums) {
            cnt.merge(x, 1, Integer::sum);
        }
        int n = cnt.size();
        int[] arr = new int[n];
        int i = 0;
        for (int x : cnt.values()) {
            arr[i++] = x;
        }
        boolean[][] f = new boolean[n][1 << m];
        for (i = 0; i < n; ++i) {
            f[i][0] = true;
        }
        for (i = 0; i < n; ++i) {
            for (int j = 1; j < 1 << m; ++j) {
                // 若前 i-1 种数字已能满足集合 j，直接继承状态
                if (i > 0 && f[i - 1][j]) {
                    f[i][j] = true;
                    continue;
                }
                // 枚举 j 的非空子集 k 分配给当前第 i 种数字
                for (int k = j; k > 0; k = (k - 1) & j) {
                    boolean ok1 = i == 0 ? j == k : f[i - 1][j ^ k];
                    // 检查当前数字存量 arr[i] 能否满足子集 k
                    boolean ok2 = s[k] <= arr[i];
                    if (ok1 && ok2) {
                        f[i][j] = true;
                        break;
                    }
                }
            }
        }
        return f[n - 1][(1 << m) - 1];
    }
}