// clang-format off
// ============================================================================
// 3861. 容量最小的箱子 - 方法一：一次遍历
//
// 【算法思路】
// 我们需要在所有容量满足 capacity[i] >= itemSize 的箱子中，找到容量最小且下标最小的那个。
// 初始化答案下标 ans = -1，从左到右遍历数组：每当遇到 capacity[i] >= itemSize 时，若当前尚未找到合法箱子（ans == -1）或当前箱子容量严格小于 capacity[ans]，就更新 ans = i。由于使用严格小于判断，容量相同时会自动保留更小的下标。
//
// 【图示推演】
// 示例: capacity = [3, 5, 4, 3], itemSize = 2
//   i=0, x=3 >= 2: ans==-1 -> 更新 ans=0 (最小容量=3)
//   i=1, x=5 >= 2: 5 < 3 为假 -> 保持 ans=0
//   i=2, x=4 >= 2: 4 < 3 为假 -> 保持 ans=0
//   i=3, x=3 >= 2: 3 < 3 为假 -> 保持 ans=0 (保留更小下标)
// 最终返回 ans = 0
//
// 【复杂度分析】
// 时间复杂度：O(n)，仅需遍历数组一次。
// 空间复杂度：O(1)，只使用了常数个额外变量。
// ============================================================================
// clang-format on

class Solution {
    public int minimumIndex(int[] capacity, int itemSize) {
        // 初始化最优箱子下标为 -1
        int ans = -1;
        for (int i = 0; i < capacity.length; ++i) {
            int x = capacity[i];
            // 容量满足要求且严格小于当前最小容量时更新 ans
            if (x >= itemSize && (ans == -1 || x < capacity[ans])) {
                ans = i;
            }
        }
        return ans;
    }
}
