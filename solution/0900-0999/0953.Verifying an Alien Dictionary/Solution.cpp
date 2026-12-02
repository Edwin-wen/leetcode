// clang-format off
// ============================================================================
// 953. 验证外星语词典 - 方法一：外星字母序映射校验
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
// ============================================================================
// clang-format on

class Solution {
public:
    bool isAlienSorted(vector<string>& words, string order) {
        vector<int> m(26);
        // 建立外星字母表顺序映射
        for (int i = 0; i < 26; ++i) m[order[i] - 'a'] = i;
        for (int i = 0; i < 20; ++i) {
            int prev = -1;
            bool valid = true;
            for (auto& x : words) {
                // 越界位置视为 -1（空字符最小），否则取外星字母序
                int curr = i >= x.size() ? -1 : m[x[i] - 'a'];
                // 当前列出现逆序直接返回 false；若全列严格递增则可提前结束
                if (prev > curr) return false;
                if (prev == curr) valid = false;
                prev = curr;
            }
            if (valid) break;
        }
        return true;
    }
};