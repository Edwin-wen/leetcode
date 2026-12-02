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

use std::collections::HashSet;
impl Solution {
    pub fn num_jewels_in_stones(jewels: String, stones: String) -> i32 {
        // 将 jewels 的字节集合存入 HashSet 实现 O(1) 查找
        let mut s = jewels.as_bytes().iter().collect::<HashSet<&u8>>();
        let mut ans = 0;
        // 遍历 stones 字节流，统计出现在宝石集合中的个数
        for c in stones.as_bytes() {
            if s.contains(c) {
                ans += 1;
            }
        }
        ans
    }
}
