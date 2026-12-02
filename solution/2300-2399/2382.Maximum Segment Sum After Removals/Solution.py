# ============================================================================
# 2382. 删除操作后的最大子段和 - 方法一：逆向思维 + 并查集
#
# 【算法思路】
# 正向删除会不断分裂区间，难以维护最大子段和；逆向来看，从全部删除的空状态开始，倒序将 removeQueries[j] 对应的元素逐一加回，并查集维护每个连续连通块的元素和 s[root]。
# 每加回下标 i 时，令 s[i] = nums[i]，若相邻的 i - 1 或 i + 1 已存在（其所在集合和大于 0），则将其与 i 合并并累加段和；此时维护的全局最大段和 mx 恰好就是正向第 j - 1 次删除后的答案 ans[j - 1]。
#
# 【图示推演】
# 示例：nums = [1, 2, 5, 6, 1], removeQueries = [0, 3, 2, 4, 1]
#   ans[4] = 0（全删完）
#   j=4 加回 idx=1(2): 段 [2], mx=2 -> ans[3]=2
#   j=3 加回 idx=4(1): 段 [2],[1], mx=2 -> ans[2]=2
#   j=2 加回 idx=2(5): 与 idx=1 合并得 [2,5]=7, mx=7 -> ans[1]=7
#   j=1 加回 idx=3(6): 与左右合并得 [2,5,6,1]=14, mx=14 -> ans[0]=14
#
# 【复杂度分析】
# 时间复杂度：O(n * alpha(n))，逆序加回与带路径压缩的并查集合并近乎线性。
# 空间复杂度：O(n)，用于并查集父节点数组 p 与连通块和数组 s。
# ============================================================================

class Solution:
    def maximumSegmentSum(self, nums: list[int], removeQueries: list[int]) -> list[int]:
        def find(x):
            if p[x] != x:
                p[x] = find(p[x])
            return p[x]

        def merge(a, b):
            pa, pb = find(a), find(b)
            p[pa] = pb
            s[pb] += s[pa]

        n = len(nums)
        p = list(range(n))
        s = [0] * n
        ans = [0] * n
        mx = 0
        # 逆序恢复元素，将删除分裂转化为并查集合并
        for j in range(n - 1, 0, -1):
            i = removeQueries[j]
            s[i] = nums[i]
            # 若左右邻格已恢复，将其与当前位置合并并更新连通块和
            if i and s[find(i - 1)]:
                merge(i, i - 1)
            if i < n - 1 and s[find(i + 1)]:
                merge(i, i + 1)
            mx = max(mx, s[find(i)])
            # 写入正向对应查询的最大子段和
            ans[j - 1] = mx
        return ans
