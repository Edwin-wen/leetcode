// ============================================================================
// 290. 单词规律 - 方法二：集合基数校验 + 单向映射
//
// 【题目描述】
// 给定一种规律 pattern 和一个字符串 s ，判断 s 是否遵循相同的规律。
//
// 这里的 遵循 指完全匹配，例如， pattern 里的每个字母和字符串 s 中的每个非空单词之间存在着双向连接的对应规律。具体来说：
//
// - pattern 中的每个字母都 恰好 映射到 s 中的一个唯一单词。
//
// - s 中的每个唯一单词都 恰好 映射到 pattern 中的一个字母。
//
// - 没有两个字母映射到同一个单词，也没有两个单词映射到同一个字母。
//
// 示例1:
//
// 输入: pattern = "abba", s = "dog cat cat dog"
// 输出: true
//
// 示例 2:
//
// 输入:pattern = "abba", s = "dog cat cat fish"
// 输出: false
//
// 示例 3:
//
// 输入: pattern = "aaaa", s = "dog cat cat dog"
// 输出: false
//
// 提示:
//
// - 1 <= pattern.length <= 300
//
// - pattern 只包含小写英文字母
//
// - 1 <= s.length <= 3000
//
// - s 只包含小写英文字母和 ' '
//
// - s 不包含 任何前导或尾随对空格
//
// - s 中每个单词都被 单个空格 分隔
//
// 【算法思路】
// 若两个有限序列长度相等，且各自去重后的元素种类数（集合基数）也相等，则只要存在从 A 到 B 的满射函数（每个字符只映射到一个单词），就必然构成双射（不可能出现多对一）。
// 因此先校验 pattern.length == arr.length 且 Set(pattern).size == Set(arr).size。
// 随后只需维护一张单向映射表 hash（字符 -> 单词）：使用空值合并赋值记录首次映射，若后续同一字符遇到不同单词则返回 false。
//
// 【图示推演】
// 示例：pattern = 「abba」, s = 「dog dog dog dog」
// Set(pattern) = {'a', 'b'} (大小 2), Set(arr) = {「dog」} (大小 1)
// 集合基数不等（2 != 1） -> 必然存在多对一冲突 -> 直接返回 false
//
// 【复杂度分析】
// - 时间复杂度：O(m + n)，切分单词、统计集合大小及单次遍历均为线性时间。
// - 空间复杂度：O(m + n)，存储单词数组、集合与单向哈希表。
// ============================================================================

function wordPattern(pattern: string, s: string): boolean {
    const hash: Record<string, string> = Object.create(null);
    const arr = s.split(/\s+/);

    // 长度相等且去重后种类数相等时，单向一致性即可保证双射
    if (pattern.length !== arr.length || new Set(pattern).size !== new Set(arr).size) {
        return false;
    }

    for (let i = 0; i < pattern.length; i++) {
        // 利用空值合并运算符记录字符首次对应的单词
        hash[pattern[i]] ??= arr[i];
        // 同一字符再次出现但对应单词不同则返回 false
        if (hash[pattern[i]] !== arr[i]) {
            return false;
        }
    }

    return true;
}
