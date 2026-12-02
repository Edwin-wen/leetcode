// clang-format off
// ============================================================================
// 497. 非重叠矩形中的随机点 - 方法一：前缀和 + 二分查找
//
// 【算法思路】
// 各矩形互不重叠且边长按包含整数点数 (x2 - x1 + 1) * (y2 - y1 + 1) 计算权重，先构造整数点个数的前缀和数组 s，保证矩形被抽中的概率严格正比于其包含的整点数。
// 每次调用 pick() 时在 [1, total] 内等概率随机取整数 v，二分查找第一个前缀和大于等于 v 的矩形，再在该矩形的 [x1, x2] 与 [y1, y2] 范围内分别独立均匀随机生成坐标。
//
// 【图示推演】
// 假设矩形 0 含 4 个整点、矩形 1 含 6 个整点：
// 前缀和 s = [0, 4, 10]，总整点数 = 10
// 随机抽 v in [1, 10]：若 v in [1..4] 二分落入矩形 0；若 v in [5..10] 落入矩形 1
// 再在选中矩形的横纵整点区间内分别随机抽样 x、y 即可保证全局所有整点等概率
//
// 【复杂度分析】
// 初始化时间复杂度 O(n)，单次 pick() 时间复杂度 O(log n)，空间复杂度 O(n)。
// ============================================================================
// clang-format on

class Solution {
    private int[] s;
    private int[][] rects;
    private Random random = new Random();

    public Solution(int[][] rects) {
        int n = rects.length;
        s = new int[n + 1];
        for (int i = 0; i < n; ++i) {
            // 累加矩形覆盖的整数格点总数得到前缀和数组
            s[i + 1] = s[i] + (rects[i][2] - rects[i][0] + 1) * (rects[i][3] - rects[i][1] + 1);
        }
        this.rects = rects;
    }

    public int[] pick() {
        int n = rects.length;
        // 随机抽取 [1, s[n]] 中的编号并二分查找所属矩形
        int v = 1 + random.nextInt(s[n]);
        int left = 0, right = n;
        while (left < right) {
            int mid = (left + right) >> 1;
            if (s[mid] >= v) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        int[] rect = rects[left - 1];
        // 在对应矩形的 x、y 整数区间内等概率取点
        return new int[] {rect[0] + random.nextInt(rect[2] - rect[0] + 1),
            rect[1] + random.nextInt(rect[3] - rect[1] + 1)};
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(rects);
 * int[] param_1 = obj.pick();
 */