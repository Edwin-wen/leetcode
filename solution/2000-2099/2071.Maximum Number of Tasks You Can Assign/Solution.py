# ============================================================================
# 2071. 你可以安排的最多任务数目 - 方法一：贪心 + 二分查找
# 【算法思路】
# 可完成的任务数 x 具有单调性，因此可以二分答案 x ∈ [0, min(n, m)]。
# 检验能否完成 x 个任务时，贪心地选择最容易的 x 个任务与力量最大的 x 个工人进行匹配。
# 从弱到强遍历这 x 个工人，用双端队列 q 维护当前工人吃药后能完成的所有未分配任务（按难度升序）：
# 若队首最容易的任务无需吃药即可完成，则直接分配队首；否则必须消耗一片药丸，并贪心地完成队尾最难的任务以留给后续工人更易的任务。
# 【图示推演】
# 示例: tasks = [1, 2, 3], workers = [0, 3, 3], pills = 1, strength = 1
# 检验 x = 3 (全部 3 个工人与 3 个任务):
# j=0 (力量 0): 吃药可达 1 -> 入队 [1] -> 队首 1 > 0 -> 吃药完成队尾 1, p=0
# j=1 (力量 3): 吃药可达 4 -> 入队 [2, 3] -> 队首 2 <= 3 -> 不吃药完成队首 2
# j=2 (力量 3): 队首 3 <= 3 -> 不吃药完成队首 3 -> 全部完成，返回 true
# 【复杂度分析】
# 时间复杂度：O(n log n + m log m + min(n, m) log(min(n, m)))，排序与二分检验。
# 空间复杂度：O(min(n, m))，双端队列最多存储 min(n, m) 个任务。
# ============================================================================

class Solution:
    def maxTaskAssign(
        self, tasks: list[int], workers: list[int], pills: int, strength: int
    ) -> int:
        def check(x):
            i = 0
            q = deque()
            p = pills
            # 从弱到强遍历力量最大的 x 个工人
            for j in range(m - x, m):
                # 将当前工人吃药后可胜任的任务加入双端队列
                while i < x and tasks[i] <= workers[j] + strength:
                    q.append(tasks[i])
                    i += 1
                if not q:
                    return False
                # 能不吃药则弹出队首最易任务，否则消耗一片药丸弹出队尾最难任务
                if q[0] <= workers[j]:
                    q.popleft()
                elif p == 0:
                    return False
                else:
                    p -= 1
                    q.pop()
            return True

        n, m = len(tasks), len(workers)
        tasks.sort()
        workers.sort()
        left, right = 0, min(n, m)
        # 二分答案寻找最大可完成任务数
        while left < right:
            mid = (left + right + 1) >> 1
            if check(mid):
                left = mid
            else:
                right = mid - 1
        return left
