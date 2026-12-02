// clang-format off
// ============================================================================
// 532. 数组中的 k-diff 数对 - 方法一：哈希集合单次扫描
//
// 【算法思路】
// 由于差值 k 固定且要求统计「不同的」数对（按数值去重而非下标），一个 k-diff 数对 (a, b) (a <= b) 完全可以由其中的较小值 a 唯一标识。
// 遍历数组元素 x，用哈希集合 vis 记录已经出现过的数字，用哈希集合 ans 记录合法数对中的较小值：
// 若 x - k 在 vis 中，则 (x - k, x) 合法，将较小值 x - k 加入 ans；若 x + k 在 vis 中，则 (x, x + k) 合法，将较小值 x 加入 ans；随后再将 x 放入 vis（先查后插自然兼容 k == 0 的同值配对）。
//
// 【图示推演】
// 示例：nums = [3, 1, 4, 1, 5], k = 2，初始 vis={}, ans={}
// x=3: vis 无 1、5 -> vis={3};  x=1: vis 含 1+2=3 -> ans={1}, vis={3,1}
// x=4: vis 无 2、6 -> vis={3,1,4}; x=1: ans={1} 不变
// x=5: vis 含 5-2=3 -> ans={1,3} -> 最终返回 len(ans) = 2（对应 (1,3),(3,5)）
//
// 【复杂度分析】
// - 时间复杂度：O(n)，单次遍历数组，哈希集合插入和查询期望 O(1)。
// - 空间复杂度：O(n)，集合 vis 与 ans 最多各存储 n 个元素。
// ============================================================================
// clang-format on

class Solution {
    public int findPairs(int[] nums, int k) {
        // ans 存储合法 k-diff 数对的较小值实现去重
        Set<Integer> ans = new HashSet<>();
        Set<Integer> vis = new HashSet<>();
        for (int x : nums) {
            // 先查 x - k 与 x + k 再插入 x，使 k == 0 时仅重复元素能配对成功
            if (vis.contains(x - k)) {
                ans.add(x - k);
            }
            // 若 x + k 已出现，将较小值 x 加入结果集
            if (vis.contains(x + k)) {
                ans.add(x);
            }
            vis.add(x);
        }
        return ans.size();
    }
}
