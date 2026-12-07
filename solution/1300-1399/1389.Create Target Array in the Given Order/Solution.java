// clang-format off
// ============================================================================
// 1389. 按既定顺序创建目标数组 - 方法一：模拟
// 【题目描述】
// 给你两个整数数组 nums 和 index。你需要按照以下规则创建目标数组：
//
// - 目标数组 target 最初为空。
//
// - 按从左到右的顺序依次读取 nums[i] 和 index[i]，在 target 数组中的下标 index[i] 处插入值 nums[i] 。
//
// - 重复上一步，直到在 nums 和 index 中都没有要读取的元素。
//
// 请你返回目标数组。
//
// 题目保证数字插入位置总是存在。
//
// 示例 1：
//
// 输入：nums = [0,1,2,3,4], index = [0,1,2,2,1]
// 输出：[0,4,1,3,2]
// 解释：
// nums index target
// 0 0 [0]
// 1 1 [0,1]
// 2 2 [0,1,2]
// 3 2 [0,1,3,2]
// 4 1 [0,4,1,3,2]
//
// 示例 2：
//
// 输入：nums = [1,2,3,4,0], index = [0,1,2,3,0]
// 输出：[0,1,2,3,4]
// 解释：
// nums index target
// 1 0 [1]
// 2 1 [1,2]
// 3 2 [1,2,3]
// 4 3 [1,2,3,4]
// 0 0 [0,1,2,3,4]
//
// 示例 3：
//
// 输入：nums = [1], index = [0]
// 输出：[1]
//
// 提示：
//
// - 1 <= nums.length, index.length <= 100
//
// - nums.length == index.length
//
// - 0 <= nums[i] <= 100
//
// - 0 <= index[i] <= i
//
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