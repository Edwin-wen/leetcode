// ============================================================================
// 14. 最长公共前缀 - 枚举前缀长度与全量校验
//
// 【题目描述】
// 编写一个函数来查找字符串数组中的最长公共前缀。
//
// 如果不存在公共前缀，返回空字符串 ""。
//
// 示例 1：
//
// 输入：strs = ["flower","flow","flight"]
// 输出："fl"
//
// 示例 2：
//
// 输入：strs = ["dog","racecar","car"]
// 输出：""
// 解释：输入不存在公共前缀。
//
// 提示：
//
// - 1 <= strs.length <= 200
//
// - 0 <= strs[i].length <= 200
//
// - strs[i] 如果非空，则仅由小写英文字母组成
//
// 【算法思路】
// 最长公共前缀的长度不可能超过所有字符串的最短长度 len，因此先求出数组中的最小串长 len。
// 从长到短枚举候选前缀长度 i（从 len 递减到 1），取出 strs[0][0..i] 作为目标前缀 target。
// 使用 all 校验数组中每个字符串的前 i 个字符切片是否都等于 target，首个满足条件的 i 对应的 target 即为最长公共前缀。
//
// 【图示推演】
// 示例：strs = [「flower」, 「flow」, 「flight」], 最小长度 len = 4
// i=4: target=「flow」, 「flight」[0..4]=「flig」 != 「flow」
// i=3: target=「flo」,  「flight」[0..3]=「fli」  != 「flo」
// i=2: target=「fl」,   三串前2位均为「fl」 -> 返回 「fl」
//
// 【复杂度分析】
// - 时间复杂度：O(n * m^2)，m 为最短串长，n 为字符串总数，最多枚举 m 种长度并做 O(nm) 切片比较。
// - 空间复杂度：O(m)，用于构造候选前缀字符串 target。
// ============================================================================

impl Solution {
    pub fn longest_common_prefix(strs: Vec<String>) -> String {
        // 公共前缀长度上限为所有字符串的最短长度
        let mut len = strs.iter().map(|s| s.len()).min().unwrap();
        // 从最长可能长度开始倒序枚举候选前缀
        for i in (1..=len).rev() {
            let mut is_equal = true;
            let target = strs[0][0..i].to_string();
            // 校验全部字符串的前 i 位是否均与 target 一致
            if strs.iter().all(|s| target == s[0..i]) {
                return target;
            }
        }
        String::new()
    }
}
