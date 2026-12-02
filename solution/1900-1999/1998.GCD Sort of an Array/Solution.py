# ============================================================================
# 1998. 数组的最大公因数排序 - 方法一：埃氏筛质因数分解 + 并查集
# 【算法思路】
# 若两个数最大公因数大于 1，则它们共享至少一个质因子，可通过交换连通；由传递性，所有共享质因子链条的数同属一个可任意重排的连通块。
# 先用埃氏筛预处理 2..max(nums) 中每个数的所有质因子，再使用并查集将数组中的每个数与其各个质因子合并。
# 最后将原数组排序得到目标数组 s，逐位检查：若 s[i] != nums[i] 且两者不在同一连通块，则无法排序，返回 false。
# 【图示推演】
# 以 nums = [7, 21, 3] 为例，排序目标 s = [3, 7, 21]：
#   质因子：f[7]=[7], f[21]=[3,7], f[3]=[3]
#   并查集合并：7─7, 21─3, 21─7, 3─3  ==>  连通块 {3, 7, 21}
#   逐位校验：i=0(7↔3 同块), i=1(21↔7 同块), i=2(3↔21 同块) ==> true
# 【复杂度分析】
# 时间复杂度：O(M log log M + n log n + n log M * α(M))，其中 M = max(nums)，n = nums.length。
# 空间复杂度：O(M log log M + n)。
# ============================================================================

class Solution:
    def gcdSort(self, nums: list[int]) -> bool:
        n = 10**5 + 10
        # 初始化并查集父节点数组
        p = list(range(n))
        f = defaultdict(list)
        mx = max(nums)
        for i in range(2, mx + 1):
            if f[i]:
                continue
            for j in range(i, mx + 1, i):
                # 埃氏筛预处理：记录每个数 j 的全部质因子 i
                f[j].append(i)

        def find(x):
            if p[x] != x:
                p[x] = find(p[x])
            return p[x]

        for i in nums:
            for j in f[i]:
                # 将数值 i 与其每个质因子 j 合并到同一连通块
                p[find(i)] = find(j)

        s = sorted(nums)
        for i, num in enumerate(nums):
            # 若原值与目标值不同且不连通，则无法完成排序
            if s[i] != num and find(num) != find(s[i]):
                return False
        return True
