// clang-format off
// ============================================================================
// 1755. 最接近目标值的子序列和 - 方法二：折半枚举 + 二分查找（简洁实现）
//
// 【题目描述】
// 给你一个整数数组 nums 和一个目标值 goal 。
//
// 你需要从 nums 中选出一个子序列，使子序列元素总和最接近 goal 。也就是说，如果子序列元素和为 sum ，你需要 最小化绝对差 abs(sum - goal) 。
//
// 返回 abs(sum - goal) 可能的 最小值 。
//
// 注意，数组的子序列是通过移除原始数组中的某些元素（可能全部或无）而形成的数组。
//
// 示例 1：
//
// 输入：nums = [5,-7,3,5], goal = 6
// 输出：0
// 解释：选择整个数组作为选出的子序列，元素和为 6 。
// 子序列和与目标值相等，所以绝对差为 0 。
//
// 示例 2：
//
// 输入：nums = [7,-9,15,-2], goal = -5
// 输出：1
// 解释：选出子序列 [7,-9,-2] ，元素和为 -4 。
// 绝对差为 abs(-4 - (-5)) = abs(1) = 1 ，是可能的最小值。
//
// 示例 3：
//
// 输入：nums = [1,2,3], goal = -7
// 输出：7
//
// 提示：
//
// - 1 <= nums.length <= 40
//
// - -10^7 <= nums[i] <= 10^7
//
// - -10^9 <= goal <= 10^9
//
// 【算法思路】
// 与方法一核心思想相同，将数组从中间拆分为左右两半，分别用 DFS 收集所有子序列和（部分语言用哈希集合去重）。
// 将右半部分子序列和排序后，枚举每个左半部分和 x，利用二分查找定位第一个 >= goal - x 的位置。
// 检查该位置及其前一个位置与目标值 goal - x 的绝对差，取所有候选中的最小值。
//
// 【图示推演】
// 以 nums = [7, -9, 15, -2], goal = -5 为例：
//   左半 [7, -9]  -> left = {0, 7, -9, -2}
//   右半 [15, -2] -> right 排序后 = [-2, 0, 13, 15]
//   x = -2 -> target = -5 - (-2) = -3 -> 二分定位 idx=0 (值 -2) -> 差值 |-3 - (-2)| = 1
//   全局最小绝对差为 1
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^(n/2))，折半枚举后排序与二分查找决定主导复杂度。
// 空间复杂度：O(2^(n/2))，用于存储两半的子序列和集合。
//
// 【语言实现说明】
// 使用 HashSet 对左右子序列和去重后再对右半排序。
// ============================================================================
// clang-format on

class Solution {
    public int minAbsDifference(int[] nums, int goal) {
        int n = nums.length;
        Set<Integer> left = new HashSet<>();
        Set<Integer> right = new HashSet<>();
        // 折半 DFS 枚举左右两半的子序列和并用 HashSet 去重
        dfs(nums, 0, n >> 1, 0, left);
        dfs(nums, n >> 1, n, 0, right);
        List<Integer> rs = new ArrayList<>(right);
        Collections.sort(rs);
        int ans = Integer.MAX_VALUE;
        for (int x : left) {
            int y = goal - x;
            int l = 0, r = rs.size();
            // 二分查找有序列表 rs 中首个 >= y 的位置
            while (l < r) {
                int mid = (l + r) >> 1;
                if (rs.get(mid) >= y) {
                    r = mid;
                } else {
                    l = mid + 1;
                }
            }
            // 比较 l 与 l-1 两处候选值与 y 的绝对差
            if (l < rs.size()) {
                ans = Math.min(ans, Math.abs(y - rs.get(l)));
            }
            if (l > 0) {
                ans = Math.min(ans, Math.abs(y - rs.get(l - 1)));
            }
        }
        return ans;
    }

    private void dfs(int[] arr, int i, int n, int s, Set<Integer> res) {
        if (i == n) {
            res.add(s);
            return;
        }
        // DFS 分支：分别递归不选和选择当前元素 arr[i]
        dfs(arr, i + 1, n, s, res);
        dfs(arr, i + 1, n, s + arr[i], res);
    }
}