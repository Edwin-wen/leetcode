// clang-format off
// ============================================================================
// 3407. 子字符串匹配模式 - 方法一：字符串匹配
//
// 【算法思路】
// 模式串 p 中的 '*' 可匹配任意长度字符串，因此 p 能成为 s 的子串，当且仅当按 '*' 拆出的各段字面量在 s 中按顺序依次出现。
// 维护指针 i 表示当前在 s 中查找的起始位置，依次查找每一段子串 t；找到后将 i 推进至该段末尾，找不到则立即返回 false。
//
// 【图示推演】
// 示例: s = 「leetcode」, p = 「ee*e」
// 按 '*' 拆分 p -> [「ee」, 「e」]
//   段 1 「ee」: 从 i=0 查找，命中下标 1 -> i 更新为 1 + 2 = 3
//   段 2 「e」 : 从 i=3 查找，命中下标 7 -> i 更新为 7 + 1 = 8
// 所有分段均按序匹配成功 -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(nm)，其中 n、m 分别为 s 和 p 的长度。
// 空间复杂度：O(m)，用于存储拆分后的子串。
// ============================================================================
// clang-format on

class Solution {
public:
    bool hasMatch(string s, string p) {
        int i = 0;
        int pos = 0;
        int start = 0, end;
        while ((end = p.find("*", start)) != string::npos) {
            string t = p.substr(start, end - start);
            // 按 '*' 依次切出前段字面量并在 s[i..] 中查找
            pos = s.find(t, i);
            if (pos == string::npos) {
                return false;
            }
            i = pos + t.length();
            start = end + 1;
        // 匹配成功后将搜索起点 i 推进至当前段末尾
        }
        string t = p.substr(start);
        pos = s.find(t, i);
        if (pos == string::npos) {
            // 查找最后一个 '*' 之后的后缀字面量
            return false;
        }
        return true;
    }
};
