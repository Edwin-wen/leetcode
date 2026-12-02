// clang-format off
// ============================================================================
// 290. 单词规律 - 方法一：双哈希表维护双射
//
// 【算法思路】
// 将字符串 s 按空格切分为单词数组 ws，首先判断 pattern 长度与 ws 长度是否相等，不等则不可能匹配。
// 规律匹配要求字符与单词之间构成严格的双射（一一对应）：既不能一个字符对应两个不同单词，也不能两个不同字符对应同一个单词。
// 使用两张哈希表 d1（字符 -> 单词）和 d2（单词 -> 字符）同步校验：遇到冲突立即返回 false；遍历完所有位置无冲突则返回 true。
//
// 【图示推演】
// 示例：pattern = 「abba」, s = 「dog cat cat dog」
// ws = [「dog」, 「cat」, 「cat」, 「dog」], len == 4
// i=0: 'a'<->「dog」  记录 d1['a']=「dog」, d2[「dog」]='a'
// i=1: 'b'<->「cat」  记录 d1['b']=「cat」, d2[「cat」]='b'
// i=2: 'b'<->「cat」  d1['b']==「cat」 且 d2[「cat」]=='b' (一致)
// i=3: 'a'<->「dog」  d1['a']==「dog」 且 d2[「dog」]=='a' (一致) -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(m + n)，分割字符串与遍历比较均为线性时间，m、n 分别为 pattern 与 s 的长度。
// - 空间复杂度：O(m + n)，用于存储切分后的单词数组及两张映射表。
// ============================================================================
// clang-format on

class Solution {
public:
    bool wordPattern(string pattern, string s) {
        // 借助 istringstream 按空白字符切分字符串 s 为单词列表
        istringstream is(s);
        vector<string> ws;
        while (is >> s) {
            ws.push_back(s);
        }
        // 规律字符数与单词数不一致时直接返回 false
        if (pattern.size() != ws.size()) {
            return false;
        }
        unordered_map<char, string> d1;
        unordered_map<string, char> d2;
        for (int i = 0; i < ws.size(); ++i) {
            char a = pattern[i];
            string b = ws[i];
            // 双向校验：若字符已有映射不符或单词已被其他字符占用则失败
            if ((d1.count(a) && d1[a] != b) || (d2.count(b) && d2[b] != a)) {
                return false;
            }
            d1[a] = b;
            d2[b] = a;
        }
        return true;
    }
};