// clang-format off
// ============================================================================
// 3285. 找到稳定山的下标 - 方法一：遍历
// 【算法思路】
// 按题意，下标 0 不是稳定山；对于下标 i >= 1，当且仅当左侧相邻山的高度 height[i - 1] 严格大于 threshold 时，下标 i 为稳定山。
// 从 i = 1 遍历至 n - 1，依次检查条件并收集满足要求的下标即可。
// 【图示推演】
// 示例: height = [1, 2, 3, 4, 5], threshold = 2
// i=1: height[0]=1 <= 2 (不稳定)
// i=2: height[1]=2 <= 2 (不稳定)
// i=3: height[2]=3 >  2 (稳定 -> 加入 3)
// i=4: height[3]=4 >  2 (稳定 -> 加入 4) -> 返回 [3, 4]
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)（不计返回数组），其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> stableMountains(int[] height, int threshold) {
        List<Integer> ans = new ArrayList<>();
        // 从下标 1 开始遍历
        for (int i = 1; i < height.length; ++i) {
            // 左侧相邻山高度严格大于阈值时加入答案
            if (height[i - 1] > threshold) {
                ans.add(i);
            }
        }
        return ans;
    }
}
