// clang-format off
// ============================================================================
// 1389. 按既定顺序创建目标数组 - 方法一：模拟
// 【算法思路】
// 题目保证每次插入的下标 index[i] 均合法（0 <= index[i] <= i），且数组长度不超过 100。
// 初始化空的目标数组 target，按顺序遍历 nums[i] 和 index[i]，直接将 nums[i] 插入到 target 的第 index[i] 个位置（原该位置及之后的元素自动后移）。
// 【图示推演】
// nums = [0, 1, 2, 3, 4], index = [0, 1, 2, 2, 1]
// i=0: 插入 0 到下标 0 -> [0]
// i=1: 插入 1 到下标 1 -> [0, 1]
// i=2: 插入 2 到下标 2 -> [0, 1, 2]
// i=3: 插入 3 到下标 2 -> [0, 1, 3, 2]
// i=4: 插入 4 到下标 1 -> [0, 4, 1, 3, 2]
// 【复杂度分析】
// 时间复杂度：O(n^2)，每次在数组中间插入元素最坏需移动 O(n) 个元素。
// 空间复杂度：O(n)（若不计返回值空间则为 O(1)）。
// ============================================================================
// clang-format on

class Solution {
    public int[] createTargetArray(int[] nums, int[] index) {
        int n = nums.length;
        List<Integer> target = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            // 利用 ArrayList.add(idx, val) 在指定下标插入元素
            target.add(index[i], nums[i]);
        }
        // return target.stream().mapToInt(i -> i).toArray();
        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            // 将结果列表转换为定长整型数组返回
            ans[i] = target.get(i);
        }
        return ans;
    }
}