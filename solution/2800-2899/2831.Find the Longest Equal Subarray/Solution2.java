// clang-format off
// ============================================================================
// 2831. 找出最长等值子数组 - 方法二：哈希表 + 双指针（按值分组）
//
// 【算法思路】
// 先按元素值分组，记录每个值在原数组中出现的所有下标列表 ids。
// 对每个值的下标列表使用双指针 [l, r]：区间内共有 ids[r] - ids[l] + 1 个原数组元素，其中 r - l + 1 个为当前值，
// 故需要删除的非等值元素个数为 (ids[r] - ids[l]) - (r - l)。超过 k 时右移 l，并用 r - l + 1 更新答案。
//
// 【图示推演】
// 以 nums = [1, 3, 2, 3, 1, 3], k = 3 为例：
//   分组：1 -> [0, 4]，2 -> [2]，3 -> [1, 3, 5]
//   考察值 3 的下标 [1, 3, 5]：
//     l=0, r=2: 需删除 (5-1) - (2-0) = 2 <= 3，长度 = 2 - 0 + 1 = 3
//   所有组中最大长度为 3
//
// 【复杂度分析】
// 时间复杂度：O(n)，所有下标列表总长度为 n，双指针线性扫描。
// 空间复杂度：O(n)，存储所有元素的下标分组。
// ============================================================================
// clang-format on

class Solution {
    public int longestEqualSubarray(List<Integer> nums, int k) {
        int n = nums.size();
        List<Integer>[] g = new List[n + 1];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (int i = 0; i < n; ++i) {
            // 按元素值收集其在原数组中的下标
            g[nums.get(i)].add(i);
        }
        int ans = 0;
        for (List<Integer> ids : g) {
            int l = 0;
            for (int r = 0; r < ids.size(); ++r) {
                // 夹杂的其它元素个数超过 k 时收缩左指针
                while (ids.get(r) - ids.get(l) - (r - l) > k) {
                    ++l;
                }
                // 用当前合法窗口内的等值元素个数更新答案
                ans = Math.max(ans, r - l + 1);
            }
        }
        return ans;
    }
}