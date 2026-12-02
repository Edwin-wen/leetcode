// clang-format off
// ============================================================================
// 2122. 还原原数组 - 方法一：排序 + 枚举 k + 双指针
// 【算法思路】
// 将 nums 升序排序后，最小元素 nums[0] 必然属于 lower 数组，其对应的 higher 元素为 nums[i] = nums[0] + 2k，因此只需枚举 i 并检查差值 d = nums[i] - nums[0] 是否为正偶数。
// 确定候选 d = 2k 后，使用双指针 l、r 配合访问标记数组 vis 在有序数组中贪心配对：每次为最小的未配对元素 nums[l] 寻找恰好等于 nums[l] + d 的 nums[r]，若成功配出 n / 2 对则返回各对中点。
// 【图示推演】
// 以 nums = [2, 10, 6, 4, 8, 12] 为例，排序后得 [2, 4, 6, 8, 10, 12]：
//   枚举 i = 1: d = 4 - 2 = 2 (k = 1), 首对 (2, 4) -> 均值 3, 标记 vis[1]
//   双指针配对: l = 2 (6) 匹配 r = 3 (8) -> 均值 7, 标记 vis[3]
//               l = 4 (10) 匹配 r = 5 (12) -> 均值 11, 标记 vis[5]
//   凑齐 3 对，返回原数组 [3, 7, 11]
// 【复杂度分析】
// 时间复杂度：O(n^2)，空间复杂度：O(n)，其中 n 为数组 nums 的长度。
// ============================================================================
// clang-format on

class Solution {
    public int[] recoverArray(int[] nums) {
        // 升序排序，保证 nums[0] 必属于 lower 数组
        Arrays.sort(nums);
        for (int i = 1, n = nums.length; i < n; ++i) {
            int d = nums[i] - nums[0];
            // d = 2k 必须为正偶数，否则跳过
            if (d == 0 || d % 2 == 1) {
                continue;
            }
            boolean[] vis = new boolean[n];
            vis[i] = true;
            List<Integer> t = new ArrayList<>();
            t.add((nums[0] + nums[i]) >> 1);
            for (int l = 1, r = i + 1; r < n; ++l, ++r) {
                while (l < n && vis[l]) {
                    ++l;
                }
                while (r < n && nums[r] - nums[l] < d) {
                    ++r;
                }
                if (r == n || nums[r] - nums[l] > d) {
                    break;
                }
                // 标记已配对的 higher 元素并记录还原出的原数组元素
                vis[r] = true;
                t.add((nums[l] + nums[r]) >> 1);
            }
            if (t.size() == (n >> 1)) {
                int[] ans = new int[t.size()];
                int idx = 0;
                for (int e : t) {
                    ans[idx++] = e;
                }
                return ans;
            }
        }
        return null;
    }
}