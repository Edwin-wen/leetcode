# ============================================================================
# 282. 给表达式添加运算符 - 方法一：DFS 回溯与乘法优先级回退
#
# 【算法思路】
# 在字符串 num 的数字之间枚举切分位置以组成多位操作数，并在间隙插入 +、-、* 三种二元运算符。若切分出的操作数长度大于 1 且以 0 开头，则因存在前导零而非法，需立即剪枝退出。
# 由于乘法优先级高于加减法，在 DFS 状态中额外记录「上一项带符号的值 prev」与「当前表达式累计值 curr」：选择加减时直接更新 curr；选择乘法时先从 curr 中减去 prev（撤销上一加减项），再加上 prev * next，同时更新 prev 为 prev * next。
#
# 【图示推演】
# 示例：num = 「232」, target = 8
# u=0: 选「2」 -> prev=2, curr=2, path=「2」
#   u=1: 选「3」做 * -> prev=2*3=6, curr=2-2+2*3=6, path=「2*3」
#     u=2: 选「2」做 + -> prev=2, curr=6+2=8 == target -> 收录 「2*3+2」
# u=0: 选「2」 -> u=1: 选「3」做 + -> prev=3, curr=5 -> u=2: 选「2」做 * -> curr=5-3+3*2=8 -> 收录 「2+3*2」
#
# 【复杂度分析】
# - 时间复杂度：O(4^n)，每个间隙至多有 4 种决策（拼接数字或插入 +、-、*），n 为字符串长度。
# - 空间复杂度：O(n)，递归调用栈与临时路径字符串长度均为 O(n)（不计返回结果集）。
# ============================================================================

class Solution:
    def addOperators(self, num: str, target: int) -> list[str]:
        ans = []

        def dfs(u, prev, curr, path):
            # 到达字符串末尾，检查表达式计算值是否等于 target
            if u == len(num):
                if curr == target:
                    ans.append(path)
                return
            for i in range(u, len(num)):
                # 禁止多位数出现前导零，首位为 '0' 时直接跳出循环
                if i != u and num[u] == '0':
                    break
                next = int(num[u : i + 1])
                # 首段数字作为初始值，后续每段分别尝试插入 +、-、*
                if u == 0:
                    dfs(i + 1, next, next, path + str(next))
                else:
                    # 加减直接更新 curr；乘法通过 curr - prev + prev * next 修正优先级
                    dfs(i + 1, next, curr + next, path + "+" + str(next))
                    dfs(i + 1, -next, curr - next, path + "-" + str(next))
                    dfs(
                        i + 1,
                        prev * next,
                        curr - prev + prev * next,
                        path + "*" + str(next),
                    )

        dfs(0, 0, 0, "")
        return ans
