# ============================================================================
# 2337. 移动片段得到字符串 - 方法二：双指针（O(1) 空间优化）
# 【算法思路】
# 在方法一的基础上省去额外列表：使用双指针 i、j 分别在 start 和 target 上同步跳过 '_'。
# 若两指针同时到达末尾则返回 true；若仅一方到达末尾或 start[i] != target[j] 则返回 false。
# 否则校验移动方向合法性：'L' 必须满足 i >= j，'R' 必须满足 i <= j，通过后双指针同步后移。
# 【图示推演】
# 例1: start = 「_L__R__R_」, target = 「L______RR」
#      同步跳过 '_': (1,'L')与(0,'L')合法 -> (4,'R')与(7,'R')合法 -> (7,'R')与(8,'R')合法 => true
# 例2: start = 「R_L_」, target = 「__LR」 -> i=0('R'), j=2('L') 不匹配 => false
# 【复杂度分析】
# 时间复杂度：O(n)，双指针各自最多遍历字符串一次。
# 空间复杂度：O(1)，仅使用常数级指针变量。
# ============================================================================

class Solution:
    def canChange(self, start: str, target: str) -> bool:
        n = len(start)
        i = j = 0
        while 1:
            # 双指针同步跳过两串中的 '_'
            while i < n and start[i] == '_':
                i += 1
            while j < n and target[j] == '_':
                j += 1
            if i >= n and j >= n:
                return True
            # 非空字符数量或类型不匹配直接返回 False
            if i >= n or j >= n or start[i] != target[j]:
                return False
            # 校验 L 只能左移、R 只能右移的下标约束
            if start[i] == 'L' and i < j:
                return False
            if start[i] == 'R' and i > j:
                return False
            i, j = i + 1, j + 1
