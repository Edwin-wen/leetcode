// clang-format off
// ============================================================================
// 842. 将数组拆分成斐波那契序列 - 方法一：回溯 + 剪枝
// 【算法思路】
// 定义回溯函数 dfs(i) 表示从下标 i 开始拆分剩余字符串能否构成合法的斐波那契式序列；当 i == n 时，若已拆出至少 3 个数则成功返回 true。
// 在当前位置 i，向后枚举数字的结束下标 j，逐位累乘构造数值 x，并进行三项关键剪枝：
// 1）前导零剪枝：若 j > i 且 num[i] == '0'，不能有前导零，直接 break；2）上界与单调性剪枝：若 x 超过 32 位有符号整数上限 INT_MAX，或已有至少两项且 x 已经大于前两项之和，继续延长只会更大，直接 break；3）匹配检查：若已有少于两项，或 x 恰好等于前两项之和，则加入 ans 并递归 dfs(j + 1)，失败则回溯弹出。
// 【图示推演】
// 以 num = 「1101111」 为例：
//   尝试前两项 [1, 1] -> 下项需 2，剩余 「01111」 不匹配，回溯
//   尝试前两项 [11, 0] -> 下项需 11，匹配 「11」 得 [11, 0, 11]
//   继续下项需 0+11=11，匹配末尾 「11」 -> 到达串尾且长度 4 >= 3，返回 [11, 0, 11, 11]。
// 【复杂度分析】
// 时间复杂度：O(n * log^2 M)，其中 n 为串长，M = 2^31 - 1；前两项长度各不超过 10 位，确定前两项后后续唯一确定。
// 空间复杂度：O(n)，用于存储结果列表 ans 和递归栈。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> splitIntoFibonacci(string num) {
        int n = num.size();
        vector<int> ans;
        function<bool(int)> dfs = [&](int i) -> bool {
            if (i == n) {
                return ans.size() > 2;
            }
            long long x = 0;
            for (int j = i; j < n; ++j) {
                // 禁止多位数以 0 开头（前导零剪枝）
                if (j > i && num[i] == '0') {
                    break;
                }
                x = x * 10 + num[j] - '0';
                // 超过 32 位整数上限或已大于前两项之和时，继续延长无解直接剪枝
                if (x > INT_MAX || (ans.size() > 1 && x > (long long) ans[ans.size() - 1] + ans[ans.size() - 2])) {
                    break;
                }
                // 前两项自由枚举，第三项起必须严格等于前两项之和
                if (ans.size() < 2 || x == (long long) ans[ans.size() - 1] + ans[ans.size() - 2]) {
                    ans.push_back(x);
                    if (dfs(j + 1)) {
                        return true;
                    }
                    ans.pop_back();
                }
            }
            return false;
        };
        dfs(0);
        return ans;
    }
};