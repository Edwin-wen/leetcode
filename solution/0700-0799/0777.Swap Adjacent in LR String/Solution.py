# ============================================================================
# 777. 在 LR 字符串中交换相邻字符 - 方法一：双指针
#
# 【算法思路】
# 替换规则 「XL」->「LX」 与 「RX」->「XR」 的本质是：'L' 只能向左越过 'X' 移动，'R' 只能向右越过 'X' 移动，且 'L' 与 'R' 无法相互穿过。
# 因此两个字符串能够相互转换的充要条件为：1) 忽略所有 'X' 后，两串剩余的 'L'/'R' 相对序列完全相同；2) 对应字符的位置满足移动方向约束，即 'L' 在 start 中的下标 i >= 在 end 中的下标 j，'R' 在 start 中的下标 i <= 在 end 中的下标 j。
# 使用双指针 i、j 分别遍历 start 和 end，每轮跳过所有 'X' 后同步比对上述条件即可。
#
# 【图示推演】
# 示例：start = 「RXXLRXRXL」, end = 「XRLXXRRLX」
# 跳过 'X' 依次对齐非 'X' 字符：
# 第1对: start[0]='R', end[1]='R', i=0 <= j=1 -> 合法
# 第2对: start[3]='L', end[2]='L', i=3 >= j=2 -> 合法
# 第3对: start[4]='R', end[5]='R', i=4 <= j=5 -> 合法
# 第4对: start[6]='R', end[6]='R', i=6 <= j=6 -> 合法
# 第5对: start[8]='L', end[7]='L', i=8 >= j=7 -> 合法 -> 均抵末尾返回 true
#
# 【复杂度分析】
# - 时间复杂度：O(n)，其中 n 为字符串长度，双指针各自最多扫过字符串一次。
# - 空间复杂度：O(1)，仅使用常数个指针变量。
# ============================================================================

class Solution:
    def canTransform(self, start: str, end: str) -> bool:
        n = len(start)
        i = j = 0
        while 1:
            # 用双指针跳过所有 'X'，对齐两串的非 'X' 字符
            while i < n and start[i] == 'X':
                i += 1
            while j < n and end[j] == 'X':
                j += 1
            # 检查是否同时结束以及对应位置的 'L'/'R' 是否一致
            if i >= n and j >= n:
                return True
            if i >= n or j >= n or start[i] != end[j]:
                return False
            # 'L' 只能向左边移动（要求 i >= j），'R' 只能向右边移动（要求 i <= j）
            if start[i] == 'L' and i < j:
                return False
            if start[i] == 'R' and i > j:
                return False
            i, j = i + 1, j + 1
