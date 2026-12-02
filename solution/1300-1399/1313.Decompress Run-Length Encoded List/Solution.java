// clang-format off
// ============================================================================
// 1313. 解压缩编码列表 - 方法一：模拟
// 【算法思路】
// 按行程长度编码（RLE）规则，以步长 2 遍历数组 nums，每次取出成对的 (freq, val) = (nums[2i], nums[2i+1])。
// 将 val 重复追加 freq 次到结果数组中，遍历结束即得到完整的解压列表。
// 【图示推演】
// 示例：nums = [1, 2, 3, 4]
// 第 0 对: (freq=1, val=2) -> 生成 [2]
// 第 1 对: (freq=3, val=4) -> 生成 [4, 4, 4]
// 依次拼接结果: [2, 4, 4, 4]
// 【复杂度分析】
// 时间复杂度：O(n + L)，其中 n 为 nums 长度，L 为所有 freq 之和（即输出数组长度）。
// 空间复杂度：O(1)，不计返回结果数组所占空间。
// ============================================================================
// clang-format on

class Solution {
    public int[] decompressRLElist(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        // 以步长 2 遍历每对 (freq, val)
        for (int i = 0; i < nums.length; i += 2) {
            for (int j = 0; j < nums[i]; ++j) {
                // 将 val 重复添加 freq 次
                ans.add(nums[i + 1]);
            }
        }
        return ans.stream().mapToInt(i -> i).toArray();
    }
}
