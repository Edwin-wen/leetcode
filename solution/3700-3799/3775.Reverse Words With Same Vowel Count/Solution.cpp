// clang-format off
// ============================================================================
// 3775. 反转元音数相同的单词 - 方法一：模拟
// 【算法思路】
// 按空格将字符串 s 拆分为单词序列，先统计第一个单词中元音字母（a, e, i, o, u）的个数作为基准 cnt。
// 随后依次遍历其余每个单词，若其元音字母数与 cnt 相等，则将该单词反转，否则保持原样。
// 最后用单个空格将处理后的所有单词重新拼接返回。
// 【图示推演】
// 以 s = 「cat and mice」 为例：
// 首词 「cat」 -> 元音数 cnt = 1（保持不变）
// 单词 「and」 -> 元音数 = 1 == cnt -> 反转为 「dna」
// 单词 「mice」 -> 元音数 = 2 != cnt -> 保持 「mice」
// 拼接结果: 「cat dna mice」
// 【复杂度分析】
// 时间复杂度：O(n)，每个字符在统计元音、反转和拼接中均只处理常数次，其中 n 为字符串长度。
// 空间复杂度：O(n)，用于存储拆分后的单词及结果字符串。
// ============================================================================
// clang-format on

class Solution {
public:
    string reverseWords(string s) {
        stringstream ss(s);
        string w;
        ss >> w;
        // 计算第一个单词的元音数量作为基准
        int cnt = calc(w);

        string ans = w;

        while (ss >> w) {
            ans.push_back(' ');
            // 若当前单词元音数与首词相同，则原地反转
            if (calc(w) == cnt) {
                reverse(w.begin(), w.end());
            }
            ans += w;
        }

        return ans;
    }

private:
    int calc(const string& w) {
        // 统计单个单词中元音字母的个数
        return count_if(w.begin(), w.end(), [](char c) {
            return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
        });
    }
};
