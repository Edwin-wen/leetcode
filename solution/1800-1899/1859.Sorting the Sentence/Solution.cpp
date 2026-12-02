// clang-format off
// ============================================================================
// 1859. 将句子排序 - 方法一：按空格分割 + 末位索引归位
//
// 【算法思路】
// 1. 将打乱后的句子 s 按空格拆分为单词列表 ws，单词数量为 n（1 <= n <= 9）。
// 2. 开辟长度为 n 的结果数组 ans；遍历每个单词 w，其最后一个字符为 1-based 的原始位置，减去 '1' 即为 0-based 下标，将去掉末位数字的前缀写入 ans 对应位置。
// 3. 最后用单个空格将 ans 中的单词按序拼接返回。
//
// 【图示推演】
// 以 s = 「is2 sentence4 This1 a3」 为例：
//   分割：ws = [「is2」, 「sentence4」, 「This1」, 「a3」]
//   归位：ans[1]=「is」, ans[3]=「sentence」, ans[0]=「This」, ans[2]=「a」
//   拼接：ans = 「This is a sentence」
//
// 【复杂度分析】
// - 时间复杂度：O(n)，分割、归位与拼接均线性扫描字符串，其中 n 为句子长度。
// - 空间复杂度：O(n)，存储分割后的单词数组与结果字符串。
// ============================================================================
// clang-format on

class Solution {
public:
    string sortSentence(string s) {
        istringstream iss(s);
        string w;
        vector<string> ws;
        // 利用字符串流按空格切分所有单词
        while (iss >> w) {
            ws.push_back(w);
        }
        vector<string> ss(ws.size());
        for (auto& w : ws) {
            // 根据末位数字减 '1' 将去掉数字的单词放入目标位置
            ss[w.back() - '1'] = w.substr(0, w.size() - 1);
        }
        string ans;
        for (auto& w : ss) {
            ans += w + " ";
        }
        // 移除末尾多余空格
        ans.pop_back();
        return ans;
    }
};