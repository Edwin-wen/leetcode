// clang-format off
// ============================================================================
// 1093. 大样本统计 - 方法一：模拟
//
// 【算法思路】
// 样本数值范围固定在 0..255 之间但总频次很大，不能展开原数组，直接在频次数组 count 上统计即可。
// 一趟扫描即可同步得到最小值、最大值、元素总和、总个数与众数；中位数则借助辅助函数 find(i) 按累计频次定位排序后第 i 个元素。
//
// 【图示推演】
// count = [0, 1, 3, 4, 0, ...]
// 遍历 k=0..255（仅处理 count[k] > 0）：
//   k=1 (1次): mi=1, mx=1, s=1,  cnt=1, mode=1
//   k=2 (3次): mi=1, mx=2, s=7,  cnt=4, mode=2
//   k=3 (4次): mi=1, mx=3, s=19, cnt=8, mode=3 (频次4最高)
// cnt=8 为偶数 -> median = (find(4) + find(5)) / 2 = (2 + 3) / 2 = 2.5
// 返回 [1.0, 3.0, 19/8, 2.5, 3.0]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)，其中 n = 256 为 count 数组长度。
// ============================================================================
// clang-format on

class Solution {
    private int[] count;

    public double[] sampleStats(int[] count) {
        this.count = count;
        int mi = 1 << 30, mx = -1;
        long s = 0;
        int cnt = 0;
        int mode = 0;
        // 遍历频次数组，更新最值、总和 s（防溢出用 long）、总个数及众数
        for (int k = 0; k < count.length; ++k) {
            if (count[k] > 0) {
                mi = Math.min(mi, k);
                mx = Math.max(mx, k);
                s += 1L * k * count[k];
                cnt += count[k];
                if (count[k] > count[mode]) {
                    mode = k;
                }
            }
        }
        // 根据样本总数奇偶性调用 find 定位第 cnt/2 或 cnt/2+1 个样本值
        double median
            = cnt % 2 == 1 ? find(cnt / 2 + 1) : (find(cnt / 2) + find(cnt / 2 + 1)) / 2.0;
        return new double[] {mi, mx, s * 1.0 / cnt, median, mode};
    }

    // 顺序累加频次直到累计数量 >= i，返回对应的样本值 k
    private int find(int i) {
        for (int k = 0, t = 0;; ++k) {
            t += count[k];
            if (t >= i) {
                return k;
            }
        }
    }
}