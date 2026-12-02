# ============================================================================
# 1007. 行相等的最少多米诺旋转 - 方法一：贪心
# 【算法思路】
# 若最终能让某一行全部等于同一个值 x，则第一张骨牌必须能提供 x，因此 x 只能是 tops[0] 或 bottoms[0]。
# 定义 f(x) 计算将某一行全变为 x 的最少旋转次数：遍历所有骨牌，若存在某列上下均不等于 x 则无解（返回 n + 1）；否则分别统计上下行已等于 x 的数量 cnt1、cnt2，最少旋转次数为 n - max(cnt1, cnt2)。取 min(f(tops[0]), f(bottoms[0])) 即可。
# 【图示推演】
# 示例：tops = [2, 1, 2, 4, 2, 2], bottoms = [5, 2, 6, 2, 3, 2]
#   f(tops[0]=2): 每列均含 2，cnt1=4, cnt2=3 -> 6 - max(4, 3) = 2
#   f(bottoms[0]=5): 第 1 列 (1, 2) 不含 5 -> 返回无解 (7)
#   最终答案 min(2, 7) = 2
# 【复杂度分析】
# 时间复杂度：O(n)，最多扫描数组两遍。空间复杂度：O(1)。
# ============================================================================

class Solution:
    def minDominoRotations(self, tops: list[int], bottoms: list[int]) -> int:
        def f(x: int) -> int:
            cnt1 = cnt2 = 0
            for a, b in zip(tops, bottoms):
                # 任意一列上下均不含 x 时无解，返回无穷大
                if x not in (a, b):
                    return inf
                cnt1 += a == x
                cnt2 += b == x
            return len(tops) - max(cnt1, cnt2)

        # 只需检查 tops[0] 与 bottoms[0] 两个候选目标值
        ans = min(f(tops[0]), f(bottoms[0]))
        return -1 if ans == inf else ans
