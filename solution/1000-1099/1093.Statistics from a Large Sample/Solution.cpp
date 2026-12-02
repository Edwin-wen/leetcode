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
public:
    vector<double> sampleStats(vector<int>& count) {
        // 辅助函数：累加频次，定位有序样本中的第 i 个元素（1-based）
        auto find = [&](int i) -> int {
            for (int k = 0, t = 0;; ++k) {
                t += count[k];
                if (t >= i) {
                    return k;
                }
            }
        };
        int mi = 1 << 30, mx = -1;
        long long s = 0;
        int cnt = 0, mode = 0;
        // 一次遍历非零频次项，同步维护最小值、最大值、总和、总数和众数
        for (int k = 0; k < count.size(); ++k) {
            if (count[k]) {
                mi = min(mi, k);
                mx = max(mx, k);
                s += 1LL * k * count[k];
                cnt += count[k];
                if (count[k] > count[mode]) {
                    mode = k;
                }
            }
        }
        // 按样本总数的奇偶性分别求单点或双点均值作为中位数
        double median = cnt % 2 == 1 ? find(cnt / 2 + 1) : (find(cnt / 2) + find(cnt / 2 + 1)) / 2.0;
        return vector<double>{(double) mi, (double) mx, s * 1.0 / cnt, median, (double) mode};
    }
};