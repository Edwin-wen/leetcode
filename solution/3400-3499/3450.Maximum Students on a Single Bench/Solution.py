# ============================================================================
# 3450. 一张长椅上的最多学生 - 方法一：哈希表 + 集合去重
#
# 【算法思路】
# 同一学生可能在同一张长椅上重复出现，因此用哈希表 d 将每个 bench_id 映射到一个哈希集合，自动对学生编号去重。
# 遍历所有记录填充哈希表后，取所有集合大小的最大值即可；若无学生则返回 0。
#
# 【图示推演】
# 示例: students = [[1,2], [2,2], [3,3], [1,3], [2,3]]
#   bench 2 -> {1, 2}    (大小 2)
#   bench 3 -> {1, 2, 3} (大小 3)
# 返回 max(2, 3) = 3。
#
# 【复杂度分析】
# 时间复杂度：O(n)，其中 n 为 students 数组长度。
# 空间复杂度：O(n)，哈希表与集合最多存储 n 个元素。
# ============================================================================

class Solution:
    def maxStudentsOnBench(self, students: list[list[int]]) -> int:
        if not students:
            return 0
        d = defaultdict(set)
        for student_id, bench_id in students:
            # 按长椅编号分组，使用 set 对学生编号去重
            d[bench_id].add(student_id)
        # 返回所有长椅中不同学生集合的最大大小
        return max(map(len, d.values()))
