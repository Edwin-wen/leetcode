// clang-format off
// ============================================================================
// 458. 可怜的小猪 - 方法一：信息论进制编码
//
// 【算法思路】
// 在总测试时间 minutesToTest 内，最多可进行 rounds = minutesToTest / minutesToDie 轮完整测试。
// 每头小猪总共有 base = rounds + 1 种可区分的状态（分别在第 1, 2, ..., rounds 轮后死去，或者全部结束后仍存活）。
// 根据信息编码原理，x 头相互独立的小猪最多可以表示并区分 base^x 个不同的桶，因此只需寻找最小的非负整数 x 使得 base^x >= buckets 即可。
//
// 【图示推演】
// 以 buckets = 1000, minutesToDie = 15, minutesToTest = 60 为例：
// 总轮数 rounds = 60 / 15 = 4，单头猪可区分状态数 base = 4 + 1 = 5（5 进制）。
// p=1 (<1000) -> p=5 (res=1) -> p=25 (res=2) -> p=125 (res=3) -> p=625 (res=4) -> p=3125 (>=1000, res=5)。
// 因此至少需要 5 头小猪即可编码并定位 1000 个桶中的唯一毒药桶。
//
// 【复杂度分析】
// 时间复杂度：O(log_{base}(buckets))，循环累乘不超过对数次。
// 空间复杂度：O(1)，仅使用常数个整型变量。
// ============================================================================
// clang-format on

class Solution {
    public int poorPigs(int buckets, int minutesToDie, int minutesToTest) {
        // 每头猪对应一个 (测试轮数 + 1) 进制的数位
        int base = minutesToTest / minutesToDie + 1;
        int res = 0;
        // 累乘各头猪能区分的总状态数 p，直到不小于桶数 buckets
        for (int p = 1; p < buckets; p *= base) {
            ++res;
        }
        return res;
    }
}