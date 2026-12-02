// ============================================================================
// 748. 最短补全词 - 方法一：字母频次统计
//
// 【算法思路】
// 先用长度为 26 的数组（或哈希计数）cnt 统计 licensePlate 中所有英文字母（统一转为小写，忽略数字与空格）的出现次数。
// 再顺序遍历 words 中的每个单词 w：若当前已找到候选答案 ans 且 w.length >= ans.length，由于题目要求最短且靠前，直接跳过该单词无需统计。
// 否则统计 w 的各字母频次 t，检查是否对全部 26 个字母都满足 t[i] >= cnt[i]；若完全覆盖则更新 ans = w。
//
// 【图示推演】
// licensePlate = 「1s3 PSt」 -> cnt: {'s': 2, 'p': 1, 't': 1}
// words = [「step」, 「steps」, 「stripe」, 「stepple」]
// 「step」: {'s':1, 't':1, 'e':1, 'p':1} -> 缺 1 个 's', 不满足
// 「steps」: {'s':2, 't':1, 'e':1, 'p':1} -> 全覆盖, ans = 「steps」(长度 5)
// 「stripe」(6 >= 5) 跳过, 「stepple」(7 >= 5) 跳过 -> 返回 「steps」
//
// 【复杂度分析】
// 时间复杂度 O(L_p + sum(L_w) + n * |Sigma|)，空间复杂度 O(|Sigma|)，其中 |Sigma| = 26。
// ============================================================================

impl Solution {
    pub fn shortest_completing_word(license_plate: String, words: Vec<String>) -> String {
        let mut cnt = vec![0; 26];
        // 统计 license_plate 中的 ASCII 字母（转小写）频次
        for c in license_plate.chars() {
            if c.is_ascii_alphabetic() {
                cnt[((c.to_ascii_lowercase() as u8) - b'a') as usize] += 1;
            }
        }
        let mut ans = String::new();
        for w in words {
            // 若新词不能缩短答案长度则直接剪枝
            if !ans.is_empty() && w.len() >= ans.len() {
                continue;
            }
            let mut t = vec![0; 26];
            for c in w.chars() {
                t[((c as u8) - b'a') as usize] += 1;
            }
            let mut ok = true;
            // 确认每个字母出现次数均不低于车牌需求
            for i in 0..26 {
                if t[i] < cnt[i] {
                    ok = false;
                    break;
                }
            }
            if ok {
                ans = w;
            }
        }
        ans
    }
}
