# ============================================================================
# 87. 扰乱字符串 - 方法一：记忆化搜索
#
# 【算法思路】
# 定义 dfs(i, j, k) 表示 s1 从下标 i 开始、长度为 k 的子串，能否通过扰乱变换为 s2 从下标 j 开始、长度为 k 的子串。
# 当 k == 1 时直接比较 s1[i] == s2[j]；当 k > 1 时枚举左侧切分长度 h（1 <= h < k），有两种合法对应：不交换两段，要求 dfs(i, j, h) 与 dfs(i+h, j+h, k-h) 同时成立；交换两段，要求 dfs(i, j+k-h, h) 与 dfs(i+h, j, k-h) 同时成立。使用三维缓存记录中间状态避免重复搜索。
#
# 【图示推演】
# 示例：s1 = 「great」, s2 = 「rgeat」(n = 5)
# dfs(0, 0, 5) 枚举切分长度 h = 2：
#   不交换情况：s1[0..2)=「gr」 vs s2[0..2)=「rg」，s1[2..5)=「eat」 vs s2[2..5)=「eat」
#   ├─ dfs(0, 0, 2) 枚举 h=1 尝试交换：
#   │    s1[0]=「g」 == s2[1]=「g」 且 s1[1]=「r」 == s2[0]=「r」 -> true
#   └─ dfs(2, 2, 3) 递归不交换匹配 「eat」 与 「eat」 -> true
# 两段均为 true，故 dfs(0, 0, 5) 返回 true
#
# 【复杂度分析】
# 时间复杂度：O(n^4)，三维状态共 O(n^3) 个，每个状态至多枚举 O(n) 个分割点；空间复杂度：O(n^3)。
# ============================================================================

class Solution:
    def isScramble(self, s1: str, s2: str) -> bool:
        # 使用 @cache 自动缓存 (i, j, k) 三元组状态，避免指数级重复递归
        @cache
        def dfs(i: int, j: int, k: int) -> bool:
            if k == 1:
                return s1[i] == s2[j]
            for h in range(1, k):
                # 情况一：左右两段保持原有顺序各自匹配
                if dfs(i, j, h) and dfs(i + h, j + h, k - h):
                    return True
                # 情况二：左右两段交换位置后交叉匹配
                if dfs(i + h, j, k - h) and dfs(i, j + k - h, h):
                    return True
            return False

        return dfs(0, 0, len(s1))
