// clang-format off
// ============================================================================
// 90. 子集 II - 方法二：排序 + 二进制枚举
//
// 【算法思路】
// 先对 nums 排序。用长度为 n 的二进制掩码 mask（0 <= mask < 2^n）表示子集选择方案，第 i 位为 1 表示选择 nums[i]。
// 为去重，约定对于任意一组相等元素，必须从最靠左的下标开始连续选取：若当前第 i 位为 1，而第 i - 1 位为 0 且 nums[i] == nums[i - 1]，说明跳过了前面的相同元素而选择了后面的相同元素，属于重复方案，直接剪枝丢弃。
//
// 【图示推演】
// 示例：nums = [1, 2, 2]（下标 0, 1, 2）
// mask=010 (二进制位1=1, 位0=0): [2] -> nums[1]!=nums[0]，合法
// mask=100 (二进制位2=1, 位1=0): nums[2]==nums[1]=2 且未选位1 -> 非法重复，丢弃！
// mask=110 (二进制位2=1, 位1=1): [2, 2] -> 前一个相同元素已选，合法
// 最终保留 6 个合法掩码对应的不重复子集
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)，枚举 2^n 个掩码，每个需 O(n) 扫描位；空间复杂度：O(n)（不计返回值空间）。
// ============================================================================
// clang-format on

class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        // 排序使重复值聚集在一起
        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        for (int mask = 0; mask < 1 << n; ++mask) {
            List<Integer> t = new ArrayList<>();
            boolean ok = true;
            for (int i = 0; i < n; ++i) {
                if ((mask >> i & 1) == 1) {
                    // 若 nums[i] == nums[i-1] 且第 i-1 位未被选中，则当前方案必然与更早掩码重复
                    if (i > 0 && (mask >> (i - 1) & 1) == 0 && nums[i] == nums[i - 1]) {
                        ok = false;
                        break;
                    }
                    t.add(nums[i]);
                }
            }
            // 合法子集添加到答案列表
            if (ok) {
                ans.add(t);
            }
        }
        return ans;
    }
}