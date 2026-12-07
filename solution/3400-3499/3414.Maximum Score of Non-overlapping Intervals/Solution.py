# ============================================================================
# 3414. 不重叠区间的最大得分 - 方法一：排序 + 二分查找 + 动态规划
#
# 【算法思路】
# 将每个区间附加原始下标后按左端点升序排序，并用二分查找预处理 nxt[i]，表示第一个左端点严格大于区间 i 右端点的位置（端点重合视为重叠）。
# 定义 f[i][k] 表示从排序后第 i 个区间起最多选 k 个不重叠区间的最大权重和，g[i][k] 记录对应的字典序最小原始下标有序列表。
# 倒序转移：不选第 i 个区间继承 (f[i+1][k], g[i+1][k])；选第 i 个区间则从 (f[nxt[i]][k-1], g[nxt[i]][k-1]) 转移并有序插入当前原始下标，权重更大或同权字典序更小时更新。
#
# 【图示推演】
# 排序后区间 (l, r, w, orig_idx) 与 nxt[i] 转移示意:
#   i=0 [1,3,2,0] -> nxt[0]=2 ([4,5] 起不重叠)
#   i=1 [1,5,5,2] -> nxt[1]=3 ([6,9] 起不重叠)
#   转移 f[i][k] = max(不选: f[i+1][k], 选: f[nxt[i]][k-1] + w_i)
#   同分时比较升序原始下标序列 g[i][k]，最终返回 g[0][4]
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，排序与 n 次二分均为 O(n log n)，DP 状态数 4n 且下标列表长度不超过 4。
# 空间复杂度：O(n)，用于存储排序数组、nxt 数组及 DP 状态表。
# ============================================================================

class Solution:
    def maximumWeight(self, intervals: list[list[int]]) -> list[int]:
        n = len(intervals)
        arr = [[e[0], e[1], e[2], i] for i, e in enumerate(intervals)]
        # 附加原始下标后按左端点升序排序
        arr.sort()
        nxt = [0] * n
        for i in range(n):
            l, r = i + 1, n
            # 二分查找首个左端点严格大于当前右端点的不重叠区间 nxt[i]
            while l < r:
                mid = (l + r) >> 1
                if arr[mid][0] > arr[i][1]:
                    r = mid
                else:
                    l = mid + 1
            nxt[i] = l
        f = [[0] * 5 for _ in range(n + 1)]
        g = [[[] for _ in range(5)] for _ in range(n + 1)]
        for i in range(n - 1, -1, -1):
            for k in range(1, 5):
                s1, a1 = f[i + 1][k], g[i + 1][k]
                a2 = g[nxt[i]][k - 1][:]
                x = arr[i][3]
                j = 0
                while j < len(a2) and a2[j] < x:
                    j += 1
                # 将当前原始下标有序插入方案列表，保持升序便于字典序比较
                a2.insert(j, x)
                s2 = f[nxt[i]][k - 1] + arr[i][2]
                # 优先取权重更大者，权重相同时取下标序列字典序更小者
                if s2 > s1 or (s2 == s1 and a2 < a1):
                    f[i][k] = s2
                    g[i][k] = a2
                else:
                    f[i][k] = s1
                    g[i][k] = a1
        return g[0][4]
