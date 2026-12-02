# ============================================================================
# 1914. 循环轮转矩阵 - 方法一：逐层模拟
#
# 【算法思路】
# 矩阵由 min(m, n) / 2 个互不相交的同心环组成，每一层的循环轮转相互独立。
# 对第 p 层按顺时针顺序依次收集上、右、下、左四条边的元素存入一维数组 nums，记环长为 l。
# 逆时针轮转 k 次等价于将顺时针数组循环左移 k % l 位，因此只需从下标 k % l 开始依次写回四条边即可。
#
# 【图示推演】
# 以 grid = [[40,10],[30,20]], k = 1 为例（仅第 0 层）：
# 顺时针收集四边：上[40] → 右[10] → 下[20] → 左[30]，得 nums = [40, 10, 20, 30]，l = 4
# k % l = 1，从 nums[1] 开始循环写回四边：
#   上: 10  右: 20  下: 30  左: 40  =>  [[10,20],[40,30]]
#
# 【复杂度分析】
# 时间复杂度：O(mn)，矩阵中每个元素被收集和写回各一次。
# 空间复杂度：O(m + n)，临时数组 nums 最多存储最外层的 2(m + n - 2) 个元素。
# ============================================================================

class Solution:
    def rotateGrid(self, grid: list[list[int]], k: int) -> list[list[int]]:
        def rotate(p: int, k: int):
            nums = []
            # 按顺时针依次收集第 p 层的上、右、下、左四条边元素
            for j in range(p, n - p - 1):
                nums.append(grid[p][j])
            for i in range(p, m - p - 1):
                nums.append(grid[i][n - p - 1])
            for j in range(n - p - 1, p, -1):
                nums.append(grid[m - p - 1][j])
            for i in range(m - p - 1, p, -1):
                nums.append(grid[i][p])
            # 对环长取模，若余数为 0 则当前层无需旋转
            k %= len(nums)
            if k == 0:
                return
            # 切片拼接实现循环左移 k 位，对应逆时针旋转 k 次
            nums = nums[k:] + nums[:k]
            k = 0
            for j in range(p, n - p - 1):
                grid[p][j] = nums[k]
                k += 1
            for i in range(p, m - p - 1):
                grid[i][n - p - 1] = nums[k]
                k += 1
            for j in range(n - p - 1, p, -1):
                grid[m - p - 1][j] = nums[k]
                k += 1
            for i in range(m - p - 1, p, -1):
                grid[i][p] = nums[k]
                k += 1

        m, n = len(grid), len(grid[0])
        # 从外到内逐层调用 rotate 处理每个同心环
        for p in range(min(m, n) >> 1):
            rotate(p, k)
        return grid
