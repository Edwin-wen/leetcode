// ============================================================================
// 3481. 应用替换 - 方法一：哈希表 + 递归
// 【算法思路】
// 先将 replacements 存入哈希表 d，键为变量名，值为对应的替换模板字符串。
// 定义递归函数 dfs(s)：在 s 中定位第一对百分号的位置 i 和 j；若不存在完整占位符则直接返回 s。
// 提取中间变量名 key = s[i+1..j-1]，先递归展开 d[key]（以处理嵌套占位符），再将前缀 s[0..i-1]、展开结果与递归处理后的后缀 s[j+1..] 拼接返回。
// 【图示推演】
// 以 replacements = [[「A」,「bce」], [「B」,「ace」], [「C」,「abc%B%」]], text = 「%A%_%B%_%C%」 为例：
//   dfs(「%A%_%B%_%C%」) -> 匹配 %A%，展开 d[「A」]=「bce」，递归后缀 「_%B%_%C%」
//     dfs(「_%B%_%C%」) -> 匹配 %B%，展开 d[「B」]=「ace」，递归后缀 「_%C%」
//       dfs(「_%C%」)   -> 匹配 %C%，递归展开 d[「C」]=「abc%B%」 -> 「abc」 + dfs(「ace」) = 「abcace」
//   拼接最终结果：「bce_ace_abcace」。
// 【复杂度分析】
// 时间复杂度：O(m + |res|)，其中 m 为替换映射数量，|res| 为完全展开后字符串的总长度（无环且键数 <= 10）。
// 空间复杂度：O(m + |res|)，用于存储映射表、递归栈及拼接生成的字符串。
// ============================================================================

function applySubstitutions(replacements: string[][], text: string): string {
    // 构建替换映射字典 d
    const d: Record<string, string> = {};
    for (const [key, value] of replacements) {
        d[key] = value;
    }

    const dfs = (s: string): string => {
        // 定位第一对百分号的位置，若未找到完整占位符则返回原串
        const i = s.indexOf('%');
        if (i === -1) {
            return s;
        }
        const j = s.indexOf('%', i + 1);
        if (j === -1) {
            return s;
        }
        const key = s.slice(i + 1, j);
        // 递归展开嵌套占位符并拼接前缀与后续子串的展开结果
        const replacement = dfs(d[key] ?? '');
        return s.slice(0, i) + replacement + dfs(s.slice(j + 1));
    };

    return dfs(text);
}
