# ============================================================================
# 3003. 执行操作后的最大分割数量 - 方法二：可达状态预处理 + 逆向动态规划
# 【算法思路】
# 为避免 n <= 10^4 时深度递归引发栈溢出，将记忆化搜索改为迭代 DP：先从左到右前推每个下标 i 实际可达的压缩状态 key = (cur << 1) | t。
# 再按 i 从 n - 1 到 0 逆向计算每个可达状态的最大分割数 f[i][key]，边界 i = n 返回 1，最终答案为 f[0][(0 << 1) | 1]。
# 【图示推演】
# 两阶段迭代流程：
#   阶段 1（正向 0 -> n-1）：由 reach[0] = {(0, 1)} 逐层扩展不修改与修改 26 字母后的可达状态 reach[i+1]
#   阶段 2（逆向 n-1 -> 0）：对每个 key in reach[i]，查表 get(i+1, next_key) 转移最大段数
#   最终从 f[0] 读取初始状态 (cur=0, t=1) 的结果。
# 【复杂度分析】
# 时间复杂度 O(n * |Sigma| * k)；空间复杂度 O(n * |Sigma| * k)，消除递归调用栈开销。
# ============================================================================

class Solution:
    def maxPartitionsAfterOperations(self, s: str, k: int) -> int:
        n = len(s)
        masks = [1 << (ord(c) - ord("a")) for c in s]
        reach = [set() for _ in range(n + 1)]
        reach[0].add((0, 1))
        # 阶段一：从左到右收集每个下标所有可达的 (cur, t) 状态
        for i, v in enumerate(masks):
            for cur, t in reach[i]:
                nxt = cur | v
                if nxt.bit_count() > k:
                    reach[i + 1].add((v, t))
                else:
                    reach[i + 1].add((nxt, t))
                if t:
                    for j in range(26):
                        bit = 1 << j
                        nxt = cur | bit
                        if nxt.bit_count() > k:
                            reach[i + 1].add((bit, 0))
                        else:
                            reach[i + 1].add((nxt, 0))

        def get(i: int, cur: int, t: int) -> int:
            if i == n:
                return 1
            return f[i][(cur, t)]

        f = [dict() for _ in range(n + 1)]
        # 阶段二：从右到左基于可达状态逆向递推最大分割数
        for i in range(n - 1, -1, -1):
            v = masks[i]
            for cur, t in reach[i]:
                nxt = cur | v
                if nxt.bit_count() > k:
                    ans = get(i + 1, v, t) + 1
                else:
                    ans = get(i + 1, nxt, t)
                # 若仍有修改额度，枚举替换 26 个字母并取最大段数
                if t:
                    for j in range(26):
                        bit = 1 << j
                        nxt = cur | bit
                        if nxt.bit_count() > k:
                            ans = max(ans, get(i + 1, bit, 0) + 1)
                        else:
                            ans = max(ans, get(i + 1, nxt, 0))
                f[i][(cur, t)] = ans
        return f[0][(0, 1)]
