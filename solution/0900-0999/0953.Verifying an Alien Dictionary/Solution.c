// clang-format off
// ============================================================================
// 953. 验证外星语词典 - 方法一：外星字母序映射校验
// 【题目描述】
// 某种外星语也使用英文小写字母，但可能顺序 order 不同。字母表的顺序（order）是一些小写字母的排列。
//
// 给定一组用外星语书写的单词 words，以及其字母表的顺序 order，只有当给定的单词在这种外星语中按字典序排列时，返回 true；否则，返回 false。
//
// 示例 1：
//
// 输入：words = ["hello","leetcode"], order = "hlabcdefgijkmnopqrstuvwxyz"
// 输出：true
// 解释：在该语言的字母表中，'h' 位于 'l' 之前，所以单词序列是按字典序排列的。
//
// 示例 2：
//
// 输入：words = ["word","world","row"], order = "worldabcefghijkmnpqstuvxyz"
// 输出：false
// 解释：在该语言的字母表中，'d' 位于 'l' 之后，那么 words[0] > words[1]，因此单词序列不是按字典序排列的。
//
// 示例 3：
//
// 输入：words = ["apple","app"], order = "abcdefghijklmnopqrstuvwxyz"
// 输出：false
// 解释：当前三个字符 "app" 匹配时，第二个字符串相对短一些，然后根据词典编纂规则 "apple" > "app"，因为 'l' > '∅'，其中 '∅' 是空白字符，定义为比任何其他字符都小（更多信息）。
//
// 提示：
//
// - 1
//
// - 1
//
// - order.length == 26
//
// - 在 words[i] 和 order 中的所有字符都是英文小写字母。
//
// 【算法思路】
// 先将外星字母表 order 映射为每个小写字母对应的秩（下标 0~25）。
// 按列（第 i 个字符位置）从左到右扫描所有单词，较短单词在该位视为 -1（最小）。若某列出现前一个单词的字符秩大于当前单词，说明逆序直接返回 false；若某列所有相邻单词均严格递增（valid 为 true），则后续列无需再比较，直接返回 true。
// 【图示推演】
// 例：words = [「word」, 「world」, 「row」]，order = 「world...」
// order 映射：w->0, o->1, r->2, l->3, d->4
// 比较 「word」 与 「world」：前 3 位相同，第 4 位 d(4) > l(3)
// 出现逆序，直接返回 false。
// 【复杂度分析】
// 时间复杂度：O(n * L)，n 为单词数、L 为单词最大长度。空间复杂度：O(1)，仅需长度为 26 的映射表。
//
// 【语言实现说明】
// 本文件采用逐对比较相邻单词的实现：先建立外星字母表秩映射，再依次比较 words[i-1] 与 words[i] 的首个不同字符及前缀长度关系。
// ============================================================================
// clang-format on

#define min(a, b) (((a) < (b)) ? (a) : (b))

bool isAlienSorted(char** words, int wordsSize, char* order) {
    int map[26] = {0};
    for (int i = 0; i < 26; i++) {
        // 建立外星字母到字典序下标的映射表
        map[order[i] - 'a'] = i;
    }
    for (int i = 1; i < wordsSize; i++) {
        char* s1 = words[i - 1];
        char* s2 = words[i];
        int n = strlen(s1);
        int m = strlen(s2);
        int len = min(n, m);
        int isEqual = 1;
        for (int j = 0; j < len; j++) {
            // 首个不同字符处前词大于后词，违反外星字典序
            if (map[s1[j] - 'a'] > map[s2[j] - 'a']) {
                return 0;
            }
            if (map[s1[j] - 'a'] < map[s2[j] - 'a']) {
                isEqual = 0;
                break;
            }
        }
        // 公共前缀完全相同时，前词更长则违反字典序
        if (isEqual && n > m) {
            return 0;
        }
    }
    return 1;
}