// clang-format off
// ============================================================================
// 4049. 统计等间距出现整数数目 II - 方法一：哈希表
// 【算法思路】
// 使用哈希表按元素值分组收集每个整数出现的所有下标，所有下标列表的总长度恰好为 n。
// 遍历每个值的下标列表 pos：若出现次数不足 3 次则跳过；否则以第一段间距 d = pos[1] - pos[0] 为公差，线性检验所有相邻下标之差是否均等于 d，若全相等则该整数为特别整数。
// 【图示推演】
// 示例: nums = [1, 8, 1, 5, 1, 5, 8, 5]
// 分组下标: 1 -> [0, 2, 4] | 5 -> [3, 5, 7] | 8 -> [1, 6]
// 检验 1: 长度=3>=3, d=2-0=2, 4-2=2 (等差, ans=1)
// 检验 5: 长度=3>=3, d=5-3=2, 7-5=2 (等差, ans=2)
// 检验 8: 长度=2<3 (跳过) -> 最终返回 2
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为数组 nums 的长度。
// ============================================================================
// clang-format on

class Solution {
    public int countSpecialIntegers(int[] nums) {
        // 哈希表按元素值分组保存其所有出现下标
        Map<Integer, List<Integer>> g = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            g.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }

        int ans = 0;
        // 遍历每个整数对应的有序下标列表
        for (List<Integer> pos : g.values()) {
            if (pos.size() < 3) {
                continue;
            }

            // 取第一段间距作为公差 d 检验整段是否等差
            int d = pos.get(1) - pos.get(0);
            boolean ok = true;
            for (int i = 1; i < pos.size(); i++) {
                // 发现相邻下标差偏离公差 d 即标记失败
                if (pos.get(i) - pos.get(i - 1) != d) {
                    ok = false;
                    break;
                }
            }

            if (ok) {
                ans++;
            }
        }
        return ans;
    }
}