// clang-format off
// ============================================================================
// 587. 安装栅栏 - 方法一：Andrew 单调链凸包算法
//
// 【题目描述】
// 给定一个数组 trees，其中 trees[i] = [x_i, y_i] 表示树在花园中的位置。
//
// 你被要求用最短长度的绳子把整个花园围起来，因为绳子很贵。只有把 所有的树都围起来，花园才围得很好。
//
// 返回恰好位于围栏周边的树木的坐标。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: points = [[1,1],[2,2],[2,0],[2,4],[3,3],[4,2]]
// 输出: [[1,1],[2,0],[3,3],[2,4],[4,2]]
//
// 示例 2:
//
// [图示见题面]
//
// 输入: points = [[1,2],[2,2],[4,2]]
// 输出: [[4,2],[2,2],[1,2]]
//
// 注意:
//
// - 1 <= points.length <= 3000
//
// - points[i].length == 2
//
// - 0 <= x_i, y_i <= 100
//
// -
//
// 所有给定的点都是 唯一 的。
//
// 【算法思路】
// 将所有坐标按 x 升序、x 相同时按 y 升序排列。先从左到右扫描构造下凸壳，再从右到左扫描构造上凸壳。
// 由于栅栏边上的共线点也必须保留，仅当叉积 cross(栈顶, 次栈顶, 新点) < 0（发生右拐）时才弹出栈顶；并用 vis 避免重复选取下凸壳顶点。
//
// 【图示推演】
//   排序后起点 P0 必在凸包上，先正向扫下凸壳:
//     stack 压入点时若新拐向 < 0 则退栈并清除 vis
//   再逆向扫上凸壳 (跳过已用点, 起点 P0 未被 vis 标记故最终回到 P0):
//     最后剔除栈尾重复的起点 P0 即得完整凸包顶点集
//
// 【复杂度分析】
// 时间复杂度 O(n log n)（排序主导，扫描为 O(n)），空间复杂度 O(n)。
// ============================================================================
// clang-format on

class Solution {
    public int[][] outerTrees(int[][] trees) {
        int n = trees.length;
        if (n < 4) {
            return trees;
        }
        // 按 x 升序、y 升序排列全部点坐标
        Arrays.sort(trees, (a, b) -> { return a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]; });
        boolean[] vis = new boolean[n];
        int[] stk = new int[n + 10];
        int cnt = 1;
        for (int i = 1; i < n; ++i) {
            // 构造下凸壳，叉积小于 0 时弹出凹陷顶点并取消标记
            while (cnt > 1 && cross(trees[stk[cnt - 1]], trees[stk[cnt - 2]], trees[i]) < 0) {
                vis[stk[--cnt]] = false;
            }
            vis[i] = true;
            stk[cnt++] = i;
        }
        int m = cnt;
        for (int i = n - 1; i >= 0; --i) {
            if (vis[i]) {
                continue;
            }
            // 逆序扫描构建上凸壳，保持栈底 m 之前的下凸壳点不被弹出
            while (cnt > m && cross(trees[stk[cnt - 1]], trees[stk[cnt - 2]], trees[i]) < 0) {
                --cnt;
            }
            stk[cnt++] = i;
        }
        int[][] ans = new int[cnt - 1][2];
        for (int i = 0; i < ans.length; ++i) {
            ans[i] = trees[stk[i]];
        }
        return ans;
    }

    private int cross(int[] a, int[] b, int[] c) {
        return (b[0] - a[0]) * (c[1] - b[1]) - (b[1] - a[1]) * (c[0] - b[0]);
    }
}