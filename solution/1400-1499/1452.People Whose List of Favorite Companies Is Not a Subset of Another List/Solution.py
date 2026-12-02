# ============================================================================
# 1452. 收藏清单 - 方法一：字符串离散化 + 集合子集判定
# 【算法思路】
# 先用哈希表将每个公司名称映射为唯一整数编号，把每个人的收藏清单转化为整数哈希集合 nums[i]，避免重复比较长字符串。
# 双重循环枚举每对用户 (i, j)（i != j），检查 nums[i] 是否为 nums[j] 的子集；若不存在任何 j 包含 i，则将下标 i 加入答案。
# 【图示推演】
# 离散化：leetcode=0, google=1, facebook=2, microsoft=3, amazon=4
# nums = [{0,1,2}, {1,3}, {1,2}, {1}, {4}]
# nums[2]={1,2} 是 nums[0] 的子集 -> 排除 2；nums[3]={1} 是 nums[0] 的子集 -> 排除 3
# 剩余下标：[0, 1, 4]
# 【复杂度分析】
# 时间复杂度 O(n * m * k + n^2 * m)，空间复杂度 O(n * m)，其中 n 为用户数，m 为清单平均长度，k 为公司名平均长度。
# ============================================================================

class Solution:
    def peopleIndexes(self, favoriteCompanies: list[list[str]]) -> list[int]:
        idx = 0
        d = {}
        n = len(favoriteCompanies)
        nums = [set() for _ in range(n)]
        for i, ss in enumerate(favoriteCompanies):
            for s in ss:
                if s not in d:
                    # 将公司名称映射为整数编号并构建集合
                    d[s] = idx
                    idx += 1
                nums[i].add(d[s])
        ans = []
        for i in range(n):
            # 判断是否存在其他人的集合包含当前用户集合
            if not any(i != j and (nums[i] & nums[j]) == nums[i] for j in range(n)):
                # 不是任何他人子集时记录下标 i
                ans.append(i)
        return ans
