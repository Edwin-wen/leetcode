// ============================================================================
// 3279. 活塞占据的最大总区域 - 方法一：差分事件扫描
// 【算法思路】
// 每个活塞在 [0, height] 间以速度 +1 或 -1 周期性往返（周期 2 * height），所有活塞位置之和 res 随时间 t 呈分段线性变化，斜率 diff 为当前向上活塞数减去向下活塞数。
// 斜率只在活塞撞到顶部 height 或底部 0 时发生 +-2 的跳变。将一个完整周期 (0, 2*height] 内每个活塞的两次转向时刻及斜率变化量记录到有序映射 delta 中，按时间顺序扫描所有事件点即可线性更新面积并取最大值。
// 【图示推演】
// 示例: height = 6, positions = [0,0,6,3], directions = 「UUDU」
// t=0: res=9, diff=+2 (3个U, 1个D)
// 事件: t=3(pos=3撞顶 diff-2), t=6(pos=0,0撞顶-4, pos=6撞底+2)...
// 扫到 t=3: res = 9 + (3-0)*2 = 15, 更新 diff=0 -> 当前最大 ans=15
// 后续事件面积均不超过 15，最终返回 15
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为活塞数量。
// ============================================================================

function maxArea(height: number, positions: number[], directions: string): number {
    // delta 记录每个转向事件时刻的速度变化量
    const delta = new Map<number, number>();
    let diff = 0;
    let res = 0;
    for (let i = 0; i < positions.length; i++) {
        const pos = positions[i];
        const dir = directions[i];
        res += pos;
        if (dir === 'U') {
            diff++;
            // 向上活塞在 height-pos 撞顶（-2），2*height-pos 撞底（+2）
            delta.set(height - pos, (delta.get(height - pos) ?? 0) - 2);
            delta.set(height * 2 - pos, (delta.get(height * 2 - pos) ?? 0) + 2);
        } else {
            diff--;
            // 向下活塞在 pos 撞底（+2），height+pos 撞顶（-2）
            delta.set(pos, (delta.get(pos) ?? 0) + 2);
            delta.set(height + pos, (delta.get(height + pos) ?? 0) - 2);
        }
    }
    let ans = res;
    let pre = 0;
    // 将所有事件时刻按升序排序
    const keys = [...delta.keys()].sort((a, b) => a - b);
    for (const cur of keys) {
        // 按当前恒定速度 diff 推进面积并更新最大值
        res += (cur - pre) * diff;
        pre = cur;
        diff += delta.get(cur)!;
        ans = Math.max(ans, res);
    }
    return ans;
}
