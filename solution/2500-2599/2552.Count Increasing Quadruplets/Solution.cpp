// clang-format off
// ============================================================================
// 2552. 统计上升四元组 - 方法一：枚举 + 预处理
//
// 【题目描述】
// 给你一个长度为 n 下标从 0 开始的整数数组 nums ，它包含 1 到 n 的所有数字，请你返回上升四元组的数目。
//
// 如果一个四元组 (i, j, k, l) 满足以下条件，我们称它是上升的：
//
// - 0 <= i < j < k < l < n 且
//
// - nums[i] < nums[k] < nums[j] < nums[l] 。
//
// 示例 1：
//
// 输入：nums = [1,3,2,4,5]
// 输出：2
// 解释：
// - 当 i = 0 ，j = 1 ，k = 2 且 l = 3 时，有 nums[i] < nums[k] < nums[j] < nums[l] 。
// - 当 i = 0 ，j = 1 ，k = 2 且 l = 4 时，有 nums[i] < nums[k] < nums[j] < nums[l] 。
// 没有其他的四元组，所以我们返回 2 。
//
// 示例 2：
//
// 输入：nums = [1,2,3,4]
// 输出：0
// 解释：只存在一个四元组 i = 0 ，j = 1 ，k = 2 ，l = 3 ，但是 nums[j] < nums[k] ，所以我们返回 0 。
//
// 提示：
//
// - 4 <= nums.length <= 4000
//
// - 1 <= nums[i] <= nums.length
//
// - nums 中所有数字 互不相同 ，nums 是一个排列。
//
// 【算法思路】
// 要求统计满足 i < j < k < l 且 nums[i] < nums[k] < nums[j] < nums[l] 的四元组个数。
// 枚举中间下标对 (j, k)（要求 nums[j] > nums[k]），则合法的 i 与 l 相互独立：
//   - f[j][k] 表示在 k 右侧（l > k）且满足 nums[l] > nums[j] 的下标 l 个数；
//   - g[j][k] 表示在 j 左侧（i < j）且满足 nums[i] < nums[k] 的下标 i 个数。
// 固定 j 从左到右扫 k 时，维护右侧大于 nums[j] 的计数 cnt，遇 nums[k] > nums[j] 则 cnt 减 1，否则记录 f[j][k]；
// 对称地固定 k 从右到左扫 j，维护左侧小于 nums[k] 的计数 cnt 得到 g[j][k]，累加 f[j][k] * g[j][k]。
//
// 【图示推演】
// 以 nums = [1, 3, 2, 4, 5] 为例，唯一满足 nums[j] > nums[k] 的中间对为 (j=1, k=2)（值 3 > 2）：
//   k=2 右侧大于 nums[1]=3 的元素有 4, 5 -> f[1][2] = 2
//   j=1 左侧小于 nums[2]=2 的元素有 1    -> g[1][2] = 1
//   该对贡献 f[1][2] * g[1][2] = 2 * 1 = 2，最终返回 2。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为数组长度，两次二重循环分别预处理 f 和 g。
// 空间复杂度：O(n^2)，二维数组 f 和 g 占用 O(n^2) 空间。
// ============================================================================
// clang-format on

const int N = 4001;
int f[N][N];
int g[N][N];

class Solution {
public:
    long long countQuadruplets(vector<int>& nums) {
        int n = nums.size();
        memset(f, 0, sizeof f);
        memset(g, 0, sizeof g);
        for (int j = 1; j < n - 2; ++j) {
            int cnt = 0;
            for (int l = j + 1; l < n; ++l) {
                if (nums[l] > nums[j]) {
                    // 统计 j 右侧所有大于 nums[j] 的元素总数
                    ++cnt;
                }
            }
            for (int k = j + 1; k < n - 1; ++k) {
                if (nums[j] > nums[k]) {
                    // 当 nums[j] > nums[k] 时，当前 cnt 即为 k 右侧大于 nums[j] 的元素个数
                    f[j][k] = cnt;
                } else {
                    --cnt;
                }
            }
        }
        long long ans = 0;
        for (int k = 2; k < n - 1; ++k) {
            int cnt = 0;
            for (int i = 0; i < k; ++i) {
                if (nums[i] < nums[k]) {
                    ++cnt;
                }
            }
            for (int j = k - 1; j > 0; --j) {
                if (nums[j] > nums[k]) {
                    g[j][k] = cnt;
                    // 累加合法中间对 (j, k) 对应的四元组数量 f[j][k] * g[j][k]
                    ans += 1ll * f[j][k] * g[j][k];
                } else {
                    --cnt;
                }
            }
        }
        return ans;
    }
};