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
// 公共前缀的最大可能长度受限于数组中最短字符串的长度 len，首先规约求出最小长度 len。
// 从 len 到 1 倒序枚举候选前缀长度 i，截取 strs[0].slice(0, i) 作为目标前缀 target。
// 用 every 检查所有字符串的前 i 个字符是否均等于 target，命中即返回；若全不匹配则返回空串。
//
// 【图示推演】
// 示例：strs = [「flower」, 「flow」, 「flight」], len = 4
// i=4: target=「flow」 -> 「flight」不匹配
// i=3: target=「flo」  -> 「flight」不匹配
// i=2: target=「fl」   -> 全部匹配 -> 返回 「fl」
//
// 【复杂度分析】
// - 时间复杂度：O(n * m^2)，m 为最短串长，n 为字符串数量。
// - 空间复杂度：O(m)，切片生成候选前缀字符串。
// ============================================================================

function longestCommonPrefix(strs: string[]): string {
    // 计算所有字符串中的最小长度作为前缀长度上界
    const len = strs.reduce((r, s) => Math.min(r, s.length), Infinity);
    // 从大到小枚举候选前缀长度，首个全匹配的长度即为最优解
    for (let i = len; i > 0; i--) {
        const target = strs[0].slice(0, i);
        // 验证每个字符串的前 i 个字符是否与目标前缀相同
        if (strs.every(s => s.slice(0, i) === target)) {
            return target;
        }
    }
    return '';
}
