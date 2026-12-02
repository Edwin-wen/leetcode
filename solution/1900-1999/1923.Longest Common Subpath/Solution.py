# ============================================================================
# 1923. 最长公共子路径 - 方法一：二分答案 + 字符串滚动哈希
#
# 【算法思路】
# 若存在长度为 k 的公共子路径，则必存在长度小于 k 的公共子路径，答案具有单调性，可在 [0, min(len(path))] 上二分。
# 判定函数 check(mid) 计算每条路径中所有长度为 mid 的子路径哈希值；为避免同一条路径内重复子路径被多次计数，每条路径内部需去重。
# 统计每个哈希值出现在多少条不同路径中，若存在哈希值的出现次数等于路径总数 m，则说明长度 mid 可行。
#
# 【图示推演】
# 以 paths = [[0,1,2,3,4], [2,3,4], [4,0,1,2,3]] 为例，二分范围 [0, 3]：
#   mid = 2：各路径长度为 2 的子路径哈希集合均包含 [2,3]，计数 == 3 → 可行，l = 2
#   mid = 3：路径 1 仅有 [2,3,4]，路径 2 无 [2,3,4]，最大计数 < 3 → 不可行，r = 2
# 循环结束，返回最长公共子路径长度 2。
#
# 【复杂度分析】
# 时间复杂度：O(L log(min_len))，其中 L 为所有路径长度之和，每次二分判定扫描全部路径一次。
# 空间复杂度：O(L)，用于存储前缀哈希数组及哈希表计数。
# ============================================================================

class Solution:
    def longestCommonSubpath(self, n: int, paths: list[list[int]]) -> int:
        def check(k: int) -> bool:
            cnt = Counter()
            for h in hh:
                vis = set()
                for i in range(1, len(h) - k + 1):
                    j = i + k - 1
                    # 利用前缀哈希与预处理的 base 幂次 O(1) 计算长度 k 的子路径哈希
                    x = (h[j] - h[i - 1] * p[j - i + 1]) % mod
                    # vis 集合保证同一条路径中重复出现的子路径只计数一次
                    if x not in vis:
                        vis.add(x)
                        cnt[x] += 1
            return max(cnt.values()) == m

        m = len(paths)
        mx = max(len(path) for path in paths)
        base = 133331
        mod = 2**64 + 1
        p = [0] * (mx + 1)
        p[0] = 1
        for i in range(1, len(p)):
            p[i] = p[i - 1] * base % mod
        hh = []
        for path in paths:
            k = len(path)
            h = [0] * (k + 1)
            for i, x in enumerate(path, 1):
                h[i] = h[i - 1] * base % mod + x
            hh.append(h)
        l, r = 0, min(len(path) for path in paths)
        while l < r:
            # 向上取整二分最大公共子路径长度
            mid = (l + r + 1) >> 1
            if check(mid):
                l = mid
            else:
                r = mid - 1
        return l
