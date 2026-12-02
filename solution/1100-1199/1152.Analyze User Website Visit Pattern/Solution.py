# ============================================================================
# 1152. 用户网站访问行为分析 - 方法一：哈希表 + 排序
# 【算法思路】
# 将所有访问记录按用户分组并按时间戳升序排序，得到每个用户的有序访问序列。
# 对每个访问次数 ≥ 3 的用户，三重循环枚举其所有有序三元组并用集合去重（同一用户对同一模式只计 1 分），最后汇总所有用户的模式得分，取分最高且字典序最小的模式。
# 【图示推演】
# 假设用户 joe 访问序列（按时间戳排序后）为 [home, about, career]：
#   1. 枚举三元组并去重 -> {(home, about, career)}
#   2. 累加到全局计数器 cnt[(home, about, career)] += 1
#   3. 遍历 cnt，按「得分降序、字典序升序」选出最优三元组。
# 【复杂度分析】
# 时间复杂度：O(n^3)，最坏情况下单用户访问 n 次需枚举 O(n^3) 个三元组；空间复杂度：O(n^3)。
# ============================================================================

class Solution:
    def mostVisitedPattern(
        self, username: list[str], timestamp: list[int], website: list[str]
    ) -> list[str]:
        d = defaultdict(list)
        # 先整体按时间戳升序排序，再按用户收集网站序列
        for user, _, site in sorted(
            zip(username, timestamp, website), key=lambda x: x[1]
        ):
            d[user].append(site)

        cnt = Counter()
        for sites in d.values():
            m = len(sites)
            s = set()
            if m > 2:
                for i in range(m - 2):
                    for j in range(i + 1, m - 1):
                        for k in range(j + 1, m):
                            # 枚举有序三元组并用集合去重
                            s.add((sites[i], sites[j], sites[k]))
            for t in s:
                # 将当前用户去重后的模式累加到全局计数
                cnt[t] += 1
        # 按次数降序、字典序升序排序后返回首项
        return list(sorted(cnt.items(), key=lambda x: (-x[1], x[0]))[0][0])
