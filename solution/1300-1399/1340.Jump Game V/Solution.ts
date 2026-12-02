// ============================================================================
// 1340. 跳跃游戏 V - 方法一：记忆化搜索
// 【算法思路】
// 从下标 i 只能跳往距离不超过 d、高度严格低于 arr[i] 且路径中间没有高度 >= arr[i] 的位置 j，跳跃关系构成有向无环图（DAG）。
// 定义记忆化搜索 dfs(i) 表示从 i 出发最多能访问的下标数：分别向左、向右扫描至多 d 步，遇到 arr[j] >= arr[i] 立即终止，取 1 + dfs(j) 的最大值并缓存到 f[i]。
// 【图示推演】
// 示例: arr = [6, 4, 14, 6, 8], d = 2
// dfs(1)=1 (左右均>=4); dfs(0): 可跳到 1 -> 1+dfs(1)=2
// dfs(3)=1 (左14>=6, 右8>=6); dfs(4): 可跳到 3 -> 1+dfs(3)=2
// dfs(2): 左跳 0(2),1(1); 右跳 3(1),4(2) -> 1+2=3 -> 全局最大为 3
// 【复杂度分析】
// 时间复杂度：O(n * d)，共 n 个状态，每个状态左右各扫描至多 d 步。
// 空间复杂度：O(n)，记忆化数组与递归栈空间。
// ============================================================================

function maxJumps(arr: number[], d: number): number {
    const n = arr.length;
    const f: number[] = new Array(n).fill(0);
    const dfs = (i: number): number => {
        // 已缓存则直接返回 f[i]
        if (f[i] !== 0) {
            return f[i];
        }
        let ans = 1;
        for (let j = i - 1; j >= 0; j--) {
            // 向左扫描遇超距或阻挡柱子时跳出
            if (i - j > d || arr[j] >= arr[i]) {
                break;
            }
            ans = Math.max(ans, 1 + dfs(j));
        }
        for (let j = i + 1; j < n; j++) {
            // 向右扫描遇超距或阻挡柱子时跳出
            if (j - i > d || arr[j] >= arr[i]) {
                break;
            }
            ans = Math.max(ans, 1 + dfs(j));
        }
        f[i] = ans;
        return ans;
    };
    let ans = 0;
    for (let i = 0; i < n; i++) {
        ans = Math.max(ans, dfs(i));
    }
    return ans;
}
