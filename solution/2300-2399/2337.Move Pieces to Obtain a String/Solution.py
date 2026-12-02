# ============================================================================
# 2337. 移动片段得到字符串 - 方法一：提取非空位序列 + 下标校验
# 【算法思路】
# 由于 'L' 只能向左移动、'R' 只能向右移动，且两者无法互相穿过，因此去掉所有 '_' 后，start 与 target 剩余字符的相对顺序必须完全一致。
# 分别提取 start 与 target 中所有 'L'/'R' 及其原始下标构成列表 a、b；若长度不同或对应字符不同则返回 false。
# 对每对对应字符：若为 'L' 且原下标 i < 目标下标 j（需右移，非法）或为 'R' 且原下标 i > 目标下标 j（需左移，非法），返回 false；否则返回 true。
# 【图示推演】
# start  = 「_L__R__R_」 -> a = [('L',1), ('R',4), ('R',7)]
# target = 「L______RR」 -> b = [('L',0), ('R',7), ('R',8)]
# 逐对校验: 'L': 1>=0(合法); 'R': 4<=7(合法); 'R': 7<=8(合法) => 返回 true
# 【复杂度分析】
# 时间复杂度：O(n)，分别扫描两串并线性校验。
# 空间复杂度：O(n)，存储非空位字符及其下标列表。
# ============================================================================

class Solution:
    def canChange(self, start: str, target: str) -> bool:
        # 分别提取两串中所有非 '_' 字符及其下标
        a = [(v, i) for i, v in enumerate(start) if v != '_']
        b = [(v, i) for i, v in enumerate(target) if v != '_']
        if len(a) != len(b):
            return False
        for (c, i), (d, j) in zip(a, b):
            if c != d:
                return False
            # 校验 L 只能左移 (i>=j)、R 只能右移 (i<=j)
            if c == 'L' and i < j:
                return False
            if c == 'R' and i > j:
                return False
        return True
