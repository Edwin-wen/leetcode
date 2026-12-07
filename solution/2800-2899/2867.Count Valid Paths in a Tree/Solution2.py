# ============================================================================
# 2867. 统计树中的合法路径数目 - 方法二：深度优先搜索
#
# 【算法思路】
# 使用欧拉筛（线性筛）预处理 [1, n] 内的质数表。
# 从根节点 1 做树形 DFS，每个节点返回二元组 (不含质数的向下路径数, 恰含一个质数的向下路径数)。
# 合并子树 y 到当前节点 x 时，将子树 y 与已遍历子树的「0质数 * 1质数」配对计入答案，再按 x 是否为质数更新当前节点的二元组。
#
# 【图示推演】
# 示例：n = 5, 边 (1,2),(1,3),(2,4),(2,5)，质数：2, 3, 5
# DFS(4): 非质数 => 返回 (1, 0)
# DFS(5): 质数   => 返回 (0, 1)
# DFS(2): 质数，初值 (0,1)；合并 4(1,0) 得 r+=1，v=(0,2)；合并 5(0,1) 得 r+=0，v=(0,2)
# DFS(3): 质数 => 返回 (0, 1)
# DFS(1): 非质数，初值 (1,0)；合并 2(0,2) 得 r+=2，v=(1,2)；合并 3(0,1) 得 r+=1，总计 r=4
#
# 【复杂度分析】
# - 时间复杂度 O(n)，线性筛与树形 DFS 均为线性时间。
# - 空间复杂度 O(n)，用于存储质数表、邻接表及递归栈。
# ============================================================================

class Solution:
    def countPaths(self, n: int, edges: list[list[int]]) -> int:
        def mul(x, y):
            return x * y

        def dfs(x, f, con, prime, r):
            # v[0] 为不含质数的路径数，v[1] 为恰含一个质数的路径数
            v = [1 - prime[x], prime[x]]
            for y in con[x]:
                if y == f:
                    continue
                p = dfs(y, x, con, prime, r)
                # 子树 p 与已合并部分 v 交叉配对，统计经过 x 的合法路径
                r[0] += mul(p[0], v[1]) + mul(p[1], v[0])
                if prime[x]:
                    # x 为质数时，仅能延长子树中不含质数的路径
                    v[1] += p[0]
                else:
                    v[0] += p[0]
                    v[1] += p[1]
            return v

        prime = [True] * (n + 1)
        prime[1] = False

        all_primes = []
        for i in range(2, n + 1):
            if prime[i]:
                all_primes.append(i)
            for x in all_primes:
                temp = i * x
                if temp > n:
                    break
                prime[temp] = False
                # 欧拉筛：遇到最小质因子后立即跳出
                if i % x == 0:
                    break

        con = [[] for _ in range(n + 1)]
        for e in edges:
            con[e[0]].append(e[1])
            con[e[1]].append(e[0])

        r = [0]
        dfs(1, 0, con, prime, r)
        return r[0]
