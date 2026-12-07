# ============================================================================
# 3321. 计算子数组的 x-sum II - 方法一：哈希表 + 有序集合
#
# 【算法思路】
# 本题与 3318 题题意相同，但数据规模扩大到 n <= 10^5 且元素值可达 10^9，需要用 64 位整数维护答案并在 O(log k) 时间内动态更新滑动窗口的 top-x 元素。
# 使用哈希表 cnt 统计窗口内各元素频次，两个按 (频次, 数值) 升序排列的有序集合 l（维护前 x 大）和 r（维护其余元素），以及 64 位整数 s 实时记录 l 中所有元素的加权和 (频次 * 数值)。
# 每次元素入窗或出窗时，先按旧频次从集合删除，更新 cnt 后再按新频次插入；窗口满 k 个元素时平衡 l 和 r 的大小至 |l| = min(x, 不同元素数)，即可直接记录 s。
#
# 【图示推演】
# 以 nums = [1,1,2,2,3,4], k = 6, x = 2 为例：
#   频次对按 (cnt, val) 排序：(1,3) < (1,4) < (2,1) < (2,2)
#   维护划分：r = {(1,3), (1,4)} | l = {(2,1), (2,2)}
#   s = 2*1 + 2*2 = 6 -> 记录 answer[0] = 6
#   窗口右移时通过 O(log k) 增删与边界迁移，在线性扫描中完成全部窗口求解。
#
# 【复杂度分析】
# 时间复杂度：O(n log k)，每个元素入窗和出窗各触发常数次有序集合操作。
# 空间复杂度：O(n)，哈希表与两个有序集合共占用 O(k) <= O(n) 空间。
# ============================================================================

class Solution:
    def findXSum(self, nums: list[int], k: int, x: int) -> list[int]:
        def add(v: int):
            if cnt[v] == 0:
                return
            p = (cnt[v], v)
            # 若新元素对大于 l 中最小元素，则加入 top-x 集合 l 并更新 s
            if l and p > l[0]:
                nonlocal s
                s += p[0] * p[1]
                l.add(p)
            else:
                r.add(p)

        def remove(v: int):
            if cnt[v] == 0:
                return
            p = (cnt[v], v)
            if p in l:
                nonlocal s
                s -= p[0] * p[1]
                l.remove(p)
            else:
                r.remove(p)

        l = SortedList()
        r = SortedList()
        cnt = Counter()
        s = 0
        n = len(nums)
        ans = [0] * (n - k + 1)
        for i, v in enumerate(nums):
            # 右端元素入窗：先删旧频次对，更新计数后再插入新频次对
            remove(v)
            cnt[v] += 1
            add(v)
            j = i - k + 1
            if j < 0:
                continue
            # l 数量不足 x 时，从 r 尾部弹出最大元素对补入 l
            while r and len(l) < x:
                p = r.pop()
                l.add(p)
                s += p[0] * p[1]
            # l 数量超过 x 时，将 l 头部最小元素对移出到 r
            while len(l) > x:
                p = l.pop(0)
                s -= p[0] * p[1]
                r.add(p)
            ans[j] = s

            remove(nums[j])
            cnt[nums[j]] -= 1
            add(nums[j])
        return ans
