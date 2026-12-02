// clang-format off
// ============================================================================
// 756. 金字塔转换矩阵 - 方法一：记忆化搜索
// 【算法思路】
// 将 allowed 中的所有三元组预处理为映射关系：任意相邻两块 (a, b) 对应其上方可放置的候选字符集合。从底层 bottom 开始自底向上递归构建上一层，当当前层长度缩减至 1 时说明成功到达金字塔顶，返回 true。
// 由于不同构建路径可能生成相同的中间层字符串或中间构造状态，使用记忆化哈希表缓存已搜索过的状态结果，避免重复递归同一子问题。
// 【图示推演】
// 以 bottom = 「BCD」, allowed = [「BCC」, 「CDE」, 「CEA」, 「FFF」] 为例：
//   底层 「BCD」：相邻对 (B,C)->{C}, (C,D)->{E}，生成下一层 「CE」
//   二层 「CE」 ：相邻对 (C,E)->{A}，生成顶层 「A」
//   顶层 「A」 长度为 1，递归返回 true。
// 【复杂度分析】
// 时间复杂度：O(A^n)，其中 A <= 7 为字符集大小，n 为 bottom 长度（n <= 6），记忆化剪枝后实际状态远少于上界。
// 空间复杂度：O(A^n)，用于存储记忆化缓存与递归调用栈。
//
// 【语言实现说明】
// 使用 7x7 位掩码数组 d[a][b] 压缩存储候选顶部字符，并通过 dfs(s, t) 逐字符构造上一层字符串 t，以 「s.t」 作为记忆化键。
// ============================================================================
// clang-format on

class Solution {
public:
    int d[7][7];
    unordered_map<string, bool> f;

    bool pyramidTransition(string bottom, vector<string>& allowed) {
        memset(d, 0, sizeof(d));
        for (auto& s : allowed) {
            int a = s[0] - 'A', b = s[1] - 'A';
            // 用位掩码记录底部对 (a, b) 允许放置的所有顶部字符
            d[a][b] |= 1 << (s[2] - 'A');
        }
        return dfs(bottom, "");
    }

    bool dfs(string& s, string t) {
        if (s.size() == 1) {
            return true;
        }
        // 当前上一层 t 已构造完成，递归进入下一层
        if (t.size() + 1 == s.size()) {
            return dfs(t, "");
        }
        // 以 「当前层.已构造上一层前缀」 作为记忆化状态键
        string k = s + "." + t;
        if (f.contains(k)) {
            return f[k];
        }
        int a = s[t.size()] - 'A', b = s[t.size() + 1] - 'A';
        int cs = d[a][b];
        for (int i = 0; i < 7; ++i) {
            // 枚举位掩码中所有合法的顶部字符
            if (cs >> i & 1) {
                if (dfs(s, t + (char) (i + 'A'))) {
                    f[k] = true;
                    return true;
                }
            }
        }
        f[k] = false;
        return false;
    }
};
