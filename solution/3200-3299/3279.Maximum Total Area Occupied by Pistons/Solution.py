# ============================================================================
# 3279. 活塞占据的最大总区域 - 方法一：差分事件扫描
# 【算法思路】
# 每个活塞在 [0, height] 间以速度 +1 或 -1 周期性往返（周期 2 * height），所有活塞位置之和 res 随时间 t 呈分段线性变化，斜率 diff 为当前向上活塞数减去向下活塞数。
# 斜率只在活塞撞到顶部 height 或底部 0 时发生 +-2 的跳变。将一个完整周期 (0, 2*height] 内每个活塞的两次转向时刻及斜率变化量记录到有序映射 delta 中，按时间顺序扫描所有事件点即可线性更新面积并取最大值。
# 【图示推演】
# 示例: height = 6, positions = [0,0,6,3], directions = 「UUDU」
# t=0: res=9, diff=+2 (3个U, 1个D)
# 事件: t=3(pos=3撞顶 diff-2), t=6(pos=0,0撞顶-4, pos=6撞底+2)...
# 扫到 t=3: res = 9 + (3-0)*2 = 15, 更新 diff=0 -> 当前最大 ans=15
# 后续事件面积均不超过 15，最终返回 15
# 【复杂度分析】
# 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为活塞数量。
# ============================================================================

class Solution:
    def maxArea(self, height: int, positions: list[int], directions: str) -> int:
        # delta[t] 记录时刻 t 的总速度变化量
        delta = defaultdict(int)
        diff = res = 0
        for pos, dir in zip(positions, directions):
            res += pos
            if dir == "U":
                diff += 1
                # 向上活塞在 height-pos 撞顶（-2），2*height-pos 撞底（+2）
                delta[height - pos] -= 2
                delta[height * 2 - pos] += 2
            else:
                diff -= 1
                # 向下活塞在 pos 撞底（+2），height+pos 撞顶（-2）
                delta[pos] += 2
                delta[height + pos] -= 2
        ans = res
        pre = 0
        for cur, d in sorted(delta.items()):
            # 相邻事件点间匀速变化，直接累加面积增量
            res += (cur - pre) * diff
            pre = cur
            # 更新事件点后的总速度并记录最大面积
            diff += d
            ans = max(ans, res)
        return ans
