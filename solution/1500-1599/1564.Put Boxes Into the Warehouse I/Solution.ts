// ============================================================================
// 1564. 把箱子放进仓库里 I - 方法一：预处理 + 排序 + 双指针
// 【算法思路】
// 1. 箱子只能从左向右推入，房间 i 实际能通过的最大高度为前缀最小值 left[i] = min(warehouse[0..i])。
// 2. 将 boxes 升序排序，贪心地让较矮的箱子尽量放入靠右（深处）的房间，把靠左更高的房间留给大箱子。
// 3. 用指针 i 从小到大扫描箱子、指针 j 从右向左扫描房间，找到第一个 left[j] >= boxes[i] 的房间即放入并同时移动两指针。
// 【图示推演】
// 以 boxes = [4, 3, 4, 1], warehouse = [5, 3, 3, 4, 1] 为例：
//   前缀最小高度 left = [5, 3, 3, 3, 1]
//   排序后 boxes     = [1, 3, 4, 4]
//   i=0(1) 放入 j=4(1)；i=1(3) 放入 j=3(3)；i=2(4) 跳过 j=2,1 放入 j=0(5)
//   j 越界退出，共放入 i = 3 个箱子
// 【复杂度分析】
// 时间复杂度：O(m log m + n)，空间复杂度：O(n + log m)，其中 m 为箱子数，n 为房间数。
// ============================================================================

function maxBoxesInWarehouse(boxes: number[], warehouse: number[]): number {
    const n = warehouse.length;
    const left: number[] = new Array(n);
    left[0] = warehouse[0];
    for (let i = 1; i < n; ++i) {
        // 计算每个房间受左侧限制后的有效高度
        left[i] = Math.min(left[i - 1], warehouse[i]);
    }
    boxes.sort((a, b) => a - b);
    let i = 0;
    let j = n - 1;
    while (i < boxes.length) {
        // 左移房间指针直到找到可容纳当前箱子的位置
        while (j >= 0 && left[j] < boxes[i]) {
            --j;
        }
        if (j < 0) {
            break;
        }
        // 成功装箱，两指针同步移动
        ++i;
        --j;
    }
    return i;
}
