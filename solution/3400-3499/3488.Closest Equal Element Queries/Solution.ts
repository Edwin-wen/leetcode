// ============================================================================
// 3488. 距离最小相等元素查询 - 方法一：环形数组 + 哈希表
// 【算法思路】
// 为了处理环形数组首尾相连的距离，将原数组逻辑上复制一份拼成长度为 m = 2n 的线性数组（通过 i % n 取值），并用 d[i] 记录位置 i 到最近相等元素的距离（初始化为 m）。
// 从左到右扫描一遍，用哈希表 left 记录每个值上一次出现的下标，更新 d[i] = min(d[i], i - left[x])；再从右到左扫描一遍，用哈希表 right 记录下一次出现的下标，更新 d[i] = min(d[i], right[x] - i)。
// 将两份拷贝的结果合并到前 n 位：d[i] = min(d[i], d[i + n])。回答查询时，若 d[query] >= n 说明该值在原数组中仅出现一次（最近相等元素是复制后的自己），返回 -1，否则返回 d[query]。
// 【图示推演】
// 以 nums = [1, 3, 1, 4, 1, 3, 2] (n=7), queries = [0, 3, 5] 为例：
//   展开为 2n=14：[1, 3, 1, 4, 1, 3, 2 | 1, 3, 1, 4, 1, 3, 2]
//   下标 5 (值 3)：左侧最近在下标 1 (距离 4)，右侧最近在下标 8 (距离 3) -> d[5] = 3
//   下标 3 (值 4)：最近同值在下标 10 (距离 7 >= n) -> 仅出现一次 -> 返回 -1
//   下标 0 (值 1)：右侧最近在下标 2 (距离 2) -> d[0] = 2
//   最终输出 [2, -1, 3]。
// 【复杂度分析】
// 时间复杂度：O(n + q)，其中 n 为数组长度，q 为查询次数，两次线性扫描预处理后每次查询 O(1)。
// 空间复杂度：O(n)，用于存储长度为 2n 的距离数组 d 以及哈希表 left、right。
// ============================================================================

function solveQueries(nums: number[], queries: number[]): number[] {
    const n = nums.length;
    const m = n * 2;
    const d: number[] = Array(m).fill(m);

    const left = new Map<number, number>();
    // 正向扫描 2n 长度，记录每个值左侧最近出现位置并更新 d[i]
    for (let i = 0; i < m; i++) {
        const x = nums[i % n];
        if (left.has(x)) {
            d[i] = Math.min(d[i], i - left.get(x)!);
        }
        left.set(x, i);
    }

    const right = new Map<number, number>();
    // 反向扫描 2n 长度，记录每个值右侧最近出现位置并更新 d[i]
    for (let i = m - 1; i >= 0; i--) {
        const x = nums[i % n];
        if (right.has(x)) {
            d[i] = Math.min(d[i], right.get(x)! - i);
        }
        right.set(x, i);
    }

    for (let i = 0; i < n; i++) {
        // 合并原下标与镜像下标的最小距离，查询时 >= n 映射为 -1
        d[i] = Math.min(d[i], d[i + n]);
    }

    return queries.map(query => (d[query] >= n ? -1 : d[query]));
}
