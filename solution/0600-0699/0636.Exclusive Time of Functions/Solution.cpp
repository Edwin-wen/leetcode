// clang-format off
// ============================================================================
// 636. 函数的独占时间 - 方法一：栈 + 模拟
//
// 【算法思路】
// 函数调用具有后进先出的嵌套特性，用栈 stk 维护当前正在执行的函数调用链（栈顶为当前活跃函数），用 pre 记录上一次时间戳结算点（左闭边界）。
// 遇到 start（在 cur 时刻起始执行）：若栈非空，先将 [pre, cur) 这段 cur - pre 时长记入原栈顶函数，再压入新函数并将 pre 置为 cur；遇到 end（在 cur 时刻末尾结束）：将闭区间 [pre, cur] 即 cur - pre + 1 记入栈顶函数并弹栈，同时将下一段起点 pre 更新为 cur + 1。
//
// 【图示推演】
// n = 2, logs = [「0:start:0」, 「1:start:2」, 「1:end:5」, 「0:end:6」]
//   0:start:0 -> 栈空, 压入 0, pre=0,           stk=[0],   ans=[0, 0]
//   1:start:2 -> ans[0] += 2-0=2, 压 1, pre=2, stk=[0,1], ans=[2, 0]
//   1:end:5   -> ans[1] += 5-2+1=4, 弹1,pre=6, stk=[0],   ans=[2, 4]
//   0:end:6   -> ans[0] += 6-6+1=1, 弹0,pre=7, stk=[],    ans=[3, 4]
//
// 【复杂度分析】
// 时间复杂度 O(m)，空间复杂度 O(m)，其中 m 为日志条数。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> exclusiveTime(int n, vector<string>& logs) {
        vector<int> ans(n);
        stack<int> stk;
        int pre = 0;
        for (const auto& log : logs) {
            int i, cur;
            char c[10];
            // 解析单条日志中的函数编号、起止类型与时间戳
            sscanf(log.c_str(), "%d:%[^:]:%d", &i, c, &cur);
            if (c[0] == 's') {
                // 新函数启动前，结算原栈顶函数在 [pre, cur) 时段内的独占时间
                if (stk.size()) {
                    ans[stk.top()] += cur - pre;
                }
                stk.push(i);
                pre = cur;
            } else {
                // 函数在 cur 末尾结束，结算闭区间 [pre, cur] 并把下段起点置为 cur + 1
                ans[stk.top()] += cur - pre + 1;
                stk.pop();
                pre = cur + 1;
            }
        }
        return ans;
    }
};
