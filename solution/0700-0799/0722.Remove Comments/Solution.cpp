// clang-format off
// ============================================================================
// 722. 删除注释 - 方法一：状态机模拟
//
// 【算法思路】
// 源码中存在单行注释「//」与可跨行的块注释「/* ... */」，并且块注释可以跨多行删除中间的隐式换行符（使块注释前后的同一有效代码拼接到同一行）。
// 维护两个跨行状态：布尔变量 blockComment 表示当前是否正处于块注释内部（初始 false），以及字符缓冲区 t 保存当前尚未输出的有效代码片段。
// 逐行、逐字符扫描每行源码 s：
// 1) 若处于块注释中（blockComment == true）：只寻找连续两字符「*/」，找到则关闭 blockComment 并额外跳过第二个字符（指针多进 1 位），否则忽略当前字符；
// 2) 若不在块注释中：遇到「/*」则开启 blockComment 并跳过两字符；遇到「//」则本行剩余字符全被忽略直接 break；否则将普通字符 s[i] 追加到 t。
// 每行扫描结束后，只有当「不在块注释内（!blockComment）」且「缓冲区 t 非空」时，才把 t 写入答案并清空 t（仍在块注释内时保留 t，从而自然实现跨行块注释删去换行后的代码拼接）。
//
// 【图示推演】
// 示例：source = [「a/*comment」, 「line*/b」]
// 第 1 行「a/*comment」：
//   'a' -> t=「a」; '/*' -> blockComment=true 跳过; 「comment」全部忽略
//   行末 blockComment==true -> 不输出，保留 t=「a」
// 第 2 行「line*/b」：
//   「line」忽略; '*/' -> blockComment=false 跳过; 'b' -> t=「ab」
//   行末 !blockComment 且 t 非空 -> 输出「ab」，清空 t -> 返回 [「ab」]
//
// 【复杂度分析】
// - 时间复杂度：O(L)，其中 L 为 source 中所有字符串的总字符数，每个字符至多被扫描一次。
// - 空间复杂度：O(L)，有效字符缓冲与结果列表最多占用 O(L) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> removeComments(vector<string>& source) {
        vector<string> ans;
        string t;
        bool blockComment = false;
        for (auto& s : source) {
            int m = s.size();
            for (int i = 0; i < m; ++i) {
                if (blockComment) {
                    // 在块注释内仅匹配非重叠结束符 */，命中后退出块注释并跳过两字符
                    if (i + 1 < m && s[i] == '*' && s[i + 1] == '/') {
                        blockComment = false;
                        ++i;
                    }
                } else {
                    // 非块注释下遇到 /* 则进入块注释状态
                    if (i + 1 < m && s[i] == '/' && s[i + 1] == '*') {
                        blockComment = true;
                        ++i;
                    // 非块注释下遇到 // 则整行剩余部分均为行注释，直接跳出本行
                    } else if (i + 1 < m && s[i] == '/' && s[i + 1] == '/') {
                        break;
                    } else {
                        t.push_back(s[i]);
                    }
                }
            }
            // 仅当已退出块注释且行缓冲非空时输出，跨行块注释会自动拼接前后代码
            if (!blockComment && !t.empty()) {
                ans.emplace_back(t);
                t.clear();
            }
        }
        return ans;
    }
};