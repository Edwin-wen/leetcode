// clang-format off
// ============================================================================
// 771. 宝石与石头 - 方法一：哈希表或数组
//
// 【算法思路】
// 需要统计字符串 stones 中有多少个字符属于宝石集合 jewels（区分大小写）。
// 先遍历 jewels，将所有宝石字符存入集合（哈希表或长度为 128 的 ASCII 布尔标记数组）中，以便 O(1) 判断。
// 再遍历 stones 中的每块石头字符，若其存在于宝石集合中则将答案加 1。
//
// 【图示推演】
// 示例：jewels = 「aA」, stones = 「aAAbbbb」
// 1. 建表：标记集合 s = {'a', 'A'}
// 2. 逐字符检查 stones：
//    'a' in s (+1), 'A' in s (+1), 'A' in s (+1), 'b','b','b','b' 不在 s -> 最终输出 3
//
// 【复杂度分析】
// - 时间复杂度：O(m + n)，其中 m 和 n 分别为 jewels 与 stones 的长度。
// - 空间复杂度：O(|Sigma|)，|Sigma| 为字符集大小（最多 52 个大小写英文字母或 128 个 ASCII 字符）。
// ============================================================================
// clang-format on

class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        // 用长度为 128 的数组映射 ASCII 字符，标记宝石种类
        int[] s = new int[128];
        for (char c : jewels.toCharArray()) {
            s[c] = 1;
        }
        int ans = 0;
        // 遍历 stones 累加宝石数量
        for (char c : stones.toCharArray()) {
            ans += s[c];
        }
        return ans;
    }
}