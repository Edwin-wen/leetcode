# ============================================================================
# 1057. 校园自行车分配 - 方法一：全对枚举 + 三元组排序
#
# 【算法思路】
# 题目要求优先分配曼哈顿距离最小的人车对；距离相同时选工人编号更小者；再相同时选自行车编号更小者。
# 枚举全部 n * m 个工人与自行车的组合，构造三元组 (dist, i, j) 并按字典序升序排列，然后依次扫描并用两个布尔数组保证每人、每车最多只被分配一次。
#
# 【图示推演】
# workers = [[0,0],[2,1]], bikes = [[1,2],[3,3]]
# 枚举全部距离三元组 (dist, worker, bike)：
#   (2, 1, 0), (3, 0, 0), (3, 1, 1), (6, 0, 1)  (排序后)
# 依次分配: (2,1,0)->工人1配车0; (3,0,0)车0已用跳过; (3,1,1)人1已配跳过; (6,0,1)->工人0配车1
# 最终返回 ans = [1, 0]
#
# 【复杂度分析】
# 时间复杂度：O(nm log(nm))，排序全部人车对占主导；空间复杂度：O(nm)。
# ============================================================================

class Solution:
    def assignBikes(
        self, workers: list[list[int]], bikes: list[list[int]]
    ) -> list[int]:
        n, m = len(workers), len(bikes)
        arr = []
        for i, j in product(range(n), range(m)):
            # 枚举全部工人与自行车组合并计算曼哈顿距离
            dist = abs(workers[i][0] - bikes[j][0]) + abs(workers[i][1] - bikes[j][1])
            arr.append((dist, i, j))
        # 按 (距离, 工人编号, 车编号) 自动字典序排序
        arr.sort()
        vis1 = [False] * n
        vis2 = [False] * m
        ans = [0] * n
        for _, i, j in arr:
            # 双方均未分配时立即配对并记录答案
            if not vis1[i] and not vis2[j]:
                vis1[i] = vis2[j] = True
                ans[i] = j
        return ans
