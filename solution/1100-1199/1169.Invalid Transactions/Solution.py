# ============================================================================
# 1169. 查询无效交易 - 方法一：哈希表 + 模拟
#
# 【算法思路】
# 按顺序解析每笔交易的姓名、时间、金额和城市，并以姓名为键将 (time, city, index) 三元组存入哈希表。
# 若当前交易金额大于 1000，则直接标记其下标为无效；同时遍历同名历史交易，若城市不同且时间差 <= 60，则将双方下标都加入无效集合。
# 最后遍历去重后的无效下标集合，返回对应的原始交易字符串。
#
# 【图示推演】
# transactions = [「alice,20,800,mtv」, 「alice,50,100,beijing」]
# i=0: d[「alice」]=[(20,mtv,0)], amount=800<=1000, 同组无冲突 -> idx={}
# i=1: d[「alice」]=[(20,mtv,0),(50,beijing,1)]
#      与 (20,mtv,0) 对比: beijing!=mtv 且 |50-20|=30<=60 -> idx={0, 1}
# 输出 transactions[0], transactions[1]
#
# 【复杂度分析】
# 时间复杂度 O(n^2)，最坏情况下所有交易同名且逐一两两比对；空间复杂度 O(n)，用于哈希表与下标集合。
# ============================================================================

class Solution:
    def invalidTransactions(self, transactions: list[str]) -> list[str]:
        # d 按姓名聚合 (时间, 城市, 下标)，idx 集合去重记录无效交易下标
        d = defaultdict(list)
        idx = set()
        for i, x in enumerate(transactions):
            name, time, amount, city = x.split(",")
            time, amount = int(time), int(amount)
            d[name].append((time, city, i))
            # 规则 1：交易金额大于 1000 直接标记无效
            if amount > 1000:
                idx.add(i)
            # 规则 2：与同名历史交易比对，若城市不同且时间差 <= 60 则双向标记
            for t, c, j in d[name]:
                if c != city and abs(time - t) <= 60:
                    idx.add(i)
                    idx.add(j)
        return [transactions[i] for i in idx]
