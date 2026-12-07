// clang-format off
// ============================================================================
// 3481. 应用替换 - 方法一：哈希表 + 递归
// 【题目描述】
// 给定一个 replacements 映射和一个可能包含格式为 %var% 占位符 的字符串 text，其中每个 var 对应 replacements 中的一个键。每个替换值本身可能包含 一个或多个 此类占位符。每个 占位符 都被与其相应的替换键对应的值替换。
//
// 返回完全替换后 不 含任何 占位符 的 text 字符串。
//
// 示例 1：
//
// 输入：replacements = [["A","abc"],["B","def"]], text = "%A%_%B%"
//
// 输出："abc_def"
//
// 解释：
//
// - 映射将 "A" 与 "abc" 关联，并将 "B" 与 "def" 关联。
//
// - 用 "abc" 替换文本中的 %A%，并用 "def" 替换文本中的 %B%。
//
// - 最终文本变为 "abc_def"。
//
// 示例 2：
//
// 输入：replacements = [["A","bce"],["B","ace"],["C","abc%B%"]], text = "%A%_%B%_%C%"
//
// 输出："bce_ace_abcace"
//
// 解释：
//
// - 映射将 "A" 与 "bce" 关联，"B" 与 "ace" 关联，以及 "C" 与 "abc%B%" 关联。
//
// - 用 "bce" 替换文本中的 %A%，并用 "ace" 替换文本中的 %B%。
//
// - 接着，对于 %C%，用 "ace" 替换 "abc%B%" 中的 %B% 来得到 "abcace"。
//
// - 最终文本变为 "bce_ace_abcace"。
//
// 提示：
//
// - 1 <= replacements.length <= 10
//
// - replacements 中的每个元素是一个双值列表 [key, value]，其中：
//
// - key 是一个大写英语字母。
//
// - value 是一个最多有 8 个字符，可能包含 0 个或更多格式为 %<key>% 的占位符的非空字符串。
//
// - 所有的替换键互不相同。
//
// - text 字符串是通过从替换映射中随机串联所有 key 占位符（格式为 %<key>%）而形成的，以虚线分隔。
//
// - text.length == 4 * replacements.length - 1
//
// - text 或任何替换值中的每个占位符对应 replacements 映射中的一个键。
//
// - 替换键之间没有循环依赖。
//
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
// clang-format on

class Solution {
    private final Map<String, String> d = new HashMap<>();

    public String applySubstitutions(List<List<String>> replacements, String text) {
        for (List<String> e : replacements) {
            // 将所有替换规则存入哈希表 d
            d.put(e.get(0), e.get(1));
        }
        return dfs(text);
    }

    private String dfs(String s) {
        // 定位字符串中第一对百分号，无占位符时直接返回
        int i = s.indexOf("%");
        if (i == -1) {
            return s;
        }
        int j = s.indexOf("%", i + 1);
        if (j == -1) {
            return s;
        }
        String key = s.substring(i + 1, j);
        // 递归展开嵌套占位符，再拼接前缀与剩余后缀的展开结果
        String replacement = dfs(d.getOrDefault(key, ""));
        return s.substring(0, i) + replacement + dfs(s.substring(j + 1));
    }
}
