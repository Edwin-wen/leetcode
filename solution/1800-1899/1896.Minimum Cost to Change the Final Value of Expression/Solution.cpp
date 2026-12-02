// clang-format off
// ============================================================================
// 1896. 反转表达式值的最少操作次数 - 方法一：双栈表达式求值 + 动态规划
//
// 【算法思路】
// 将每个子表达式表示为二元组 (val, cost)：当前布尔值 val，以及将其反转成 1 - val 所需的最少操作次数 cost。单个数字 '0'/'1' 对应 (0/1, 1)。
// 由于 '&' 与 '|' 优先级相同且左结合、括号优先，使用操作数栈 nums 和运算符栈 ops 解析：遇到 '&'/'|' 时先归约栈顶已有的同级运算符，遇到 ')' 时一直归约到对应的 '('。
// 归约 (v1, c1) op (v2, c2) 时按 op 与 (v1, v2) 分类转移：例如 '&' 下 (1,1) 改任一侧代价 min(c1,c2)；(0,0) 可两侧都改 c1+c2 或改运算符加改一侧 1+min(c1,c2)；一 0 一 1 可改 0 侧或改运算符代价 min(c_zero, 1)。'|' 情况完全对偶。
//
// 【图示推演】
// 示例: expression = 「1&(0|1)」
// 解析 '1' -> nums=[(1,1)], 遇 '&' -> ops=['&'], 遇 '(' -> ops=['&','(']
// 括号内 (0,1) | (1,1): 一0一1且为'|' -> val=1, cost=min(c2=1, 1)=1 -> nums=[(1,1),(1,1)]
// 归约 '&': (1,1) & (1,1) -> val=1, cost=min(1,1)=1 -> 最终返回 1
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个字符入栈和出栈各最多一次，n 为表达式长度。
// - 空间复杂度：O(n)，操作数栈与运算符栈的空间开销。
// ============================================================================
// clang-format on

class Solution {
public:
    int minOperationsToFlip(string expression) {
        vector<pair<int, int>> nums;
        vector<char> ops;
        auto merge = [&](char op) {
            auto b = nums.back();
            nums.pop_back();
            auto a = nums.back();
            nums.pop_back();
            int v1 = a.first, c1 = a.second, v2 = b.first, c2 = b.second;
            int val, cost;
            // 归约 '&' 运算：按 (v1, v2) 三种组合计算新值与最小反转代价
            if (op == '&') {
                val = v1 & v2;
                if (v1 == 1 && v2 == 1) {
                    cost = min(c1, c2);
                } else if (v1 == 0 && v2 == 0) {
                    cost = min(c1 + c2, 1 + min(c1, c2));
                } else {
                    cost = min(v1 == 0 ? c1 : c2, 1);
                }
            } else {
                // 归约 '|' 运算：与 '&' 完全对偶的三种组合转移
                val = v1 | v2;
                if (v1 == 0 && v2 == 0) {
                    cost = min(c1, c2);
                } else if (v1 == 1 && v2 == 1) {
                    cost = min(c1 + c2, 1 + min(c1, c2));
                } else {
                    cost = min(v1 == 1 ? c1 : c2, 1);
                }
            }
            nums.emplace_back(val, cost);
        };
        for (char c : expression) {
            if (c == '(') {
                ops.push_back(c);
            } else if (c == '0' || c == '1') {
                nums.emplace_back(c - '0', 1);
            } else if (c == '&' || c == '|') {
                // '&' 与 '|' 同优先级且左结合，先归约栈顶已有运算符
                while (!ops.empty() && (ops.back() == '&' || ops.back() == '|')) {
                    merge(ops.back());
                    ops.pop_back();
                }
                ops.push_back(c);
            } else {
                while (ops.back() != '(') {
                    merge(ops.back());
                    ops.pop_back();
                }
                ops.pop_back();
            }
        }
        while (!ops.empty()) {
            merge(ops.back());
            ops.pop_back();
        }
        return nums[0].second;
    }
};
