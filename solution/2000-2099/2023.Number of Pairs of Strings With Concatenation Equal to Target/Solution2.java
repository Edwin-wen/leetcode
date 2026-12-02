// clang-format off
// ============================================================================
// 2023. 连接后等于目标字符串的字符串对 - 方法二：哈希表计数 + 枚举切分点
//
// 【算法思路】
// 先用哈希表 cnt 统计 nums 中每个字符串的出现次数。
// 枚举 target 的所有非空切分点 i（1 <= i < target.length），将其拆分为前缀 a = target[0..i) 与后缀 b = target[i..)。
// 若 a != b，可组成的有序对数为 cnt[a] * cnt[b]；若 a == b，为避免同一下标与自身配对（i == j），有序对数为 cnt[a] * (cnt[a] - 1)。
//
// 【图示推演】
// 以 nums = [「777」, 「7」, 「77」, 「77」], target = 「7777」 为例，cnt={「7」:1, 「77」:2, 「777」:1}：
//   i=1: 「7」|「777」 -> a!=b -> 1*1 = 1
//   i=2: 「77」|「77」 -> a==b -> 2*(2-1) = 2
//   i=3: 「777」|「7」 -> a!=b -> 1*1 = 1  ==> 总计 4
//
// 【复杂度分析】
// 时间复杂度：O(n * L + m^2)，其中 n 为数组长度，L 为平均串长，m 为 target 长度。
// 空间复杂度：O(n * L)。
// ============================================================================
// clang-format on

class Solution {
    public int numOfPairs(String[] nums, String target) {
        Map<String, Integer> cnt = new HashMap<>();
        for (String x : nums) {
            // 用哈希表统计 nums 中每个字符串的出现次数
            cnt.merge(x, 1, Integer::sum);
        }
        int ans = 0;
        for (int i = 1; i < target.length(); ++i) {
            // 枚举切分位置，取出前缀 a 与后缀 b
            String a = target.substring(0, i);
            String b = target.substring(i);
            int x = cnt.getOrDefault(a, 0);
            int y = cnt.getOrDefault(b, 0);
            if (!a.equals(b)) {
                ans += x * y;
            } else {
                // 前后缀相等时避免同一下标配对，累加 x * (y - 1)
                ans += x * (y - 1);
            }
        }
        return ans;
    }
}