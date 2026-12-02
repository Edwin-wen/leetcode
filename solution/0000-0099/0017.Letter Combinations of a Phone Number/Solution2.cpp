// clang-format off
// ============================================================================
// 17. 电话号码的字母组合 - 方法二：DFS
//
// 【算法思路】
// 为了避免方法一在逐层扩展时保存所有中间前缀列表，可改用深度优先搜索（回溯）按单个路径生成组合；输入为空时直接返回空列表。
// 维护当前路径字符串 t 与递归下标 i：当 i 到达 digits 末尾时，说明已为每位数字选定字母，将路径加入答案并回溯。
// 否则取出 digits[i] 对应的字母集合，依次将每个字母追加到路径 t 末尾、递归处理 i + 1，返回后再弹出末尾字母恢复现场。
//
// 【图示推演】
// 示例：digits = 「23」
// dfs(0): 选 'a' -> dfs(1): 选 'd' -> 「ad」；回溯选 'e' -> 「ae」；选 'f' -> 「af」
// 回溯至 dfs(0): 换选 'b' -> 生成 「bd」,「be」,「bf」；换选 'c' -> 生成 「cd」,「ce」,「cf」
//
// 【复杂度分析】
// - 时间复杂度：O(n * 4^n)，共有最多 4^n 个叶节点，每次到达叶节点拷贝长度为 n 的路径。
// - 空间复杂度：O(n)，仅占用深度为 n 的递归调用栈与当前路径缓冲（不计返回结果）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> letterCombinations(string digits) {
        // 空串特判直接返回空结果
        if (digits.empty()) {
            return {};
        }
        vector<string> d = {"abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        vector<string> ans;
        string t;
        function<void(int)> dfs = [&](int i) {
            // 路径长度达到输入长度时收集结果并返回
            if (i >= digits.size()) {
                ans.push_back(t);
                return;
            }
            for (auto& c : d[digits[i] - '2']) {
                // 选择字母、递归下一位并在返回后弹出撤销选择
                t.push_back(c);
                dfs(i + 1);
                t.pop_back();
            }
        };
        dfs(0);
        return ans;
    }
};