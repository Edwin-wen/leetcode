# ============================================================================
# 1629. 按键持续时间最长的键 - 方法一：一次遍历
# 【算法思路】
# 第 0 次按键持续时间为 releaseTimes[0]，第 i（i >= 1）次按键持续时间为 releaseTimes[i] - releaseTimes[i - 1]。
# 初始化最长持续时间 mx = releaseTimes[0] 与答案字符 ans = keysPressed[0]，线性遍历后续每次按键：若当前时长 d > mx，或 d == mx 且当前按键字典序更大，则更新 mx 和 ans。
# 【图示推演】
# 以 releaseTimes = [9, 29, 49, 50], keysPressed = 「cbcd」 为例：
# i=0: 'c', d=9 -> mx=9, ans='c'
# i=1: 'b', d=29-9=20 > 9 -> mx=20, ans='b'
# i=2: 'c', d=49-29=20 == 20 且 'c' > 'b' -> ans='c'；i=3: 'd', d=1 -> 最终返回 'c'
# 【复杂度分析】
# 时间复杂度：O(n)，单次线性扫描数组。
# 空间复杂度：O(1)，仅使用常数级变量。
# ============================================================================

class Solution:
    def slowestKey(self, releaseTimes: list[int], keysPressed: str) -> str:
        ans = keysPressed[0]
        mx = releaseTimes[0]
        for i in range(1, len(keysPressed)):
            # 计算当前按键持续时间
            d = releaseTimes[i] - releaseTimes[i - 1]
            # 时长更长或并列且字母序更大时更新答案
            if d > mx or (d == mx and ord(keysPressed[i]) > ord(ans)):
                mx = d
                ans = keysPressed[i]
        return ans
