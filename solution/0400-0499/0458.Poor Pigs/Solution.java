// clang-format off
// ============================================================================
// 458. 可怜的小猪 - 方法一：信息论进制编码
//
// 【题目描述】
// 有 buckets 桶液体，其中 正好有一桶 含有毒药，其余装的都是水。它们从外观看起来都一样。为了弄清楚哪只水桶含有毒药，你可以喂一些猪喝，通过观察猪是否会死进行判断。不幸的是，你只有 minutesToTest 分钟时间来确定哪桶液体是有毒的。
//
// 喂猪的规则如下：
//
// - 选择若干活猪进行喂养
//
// - 可以允许小猪同时饮用任意数量的桶中的水，并且该过程不需要时间。
//
// - 小猪喝完水后，必须有 minutesToDie 分钟的冷却时间。在这段时间里，你只能观察，而不允许继续喂猪。
//
// - 过了 minutesToDie 分钟后，所有喝到毒药的猪都会死去，其他所有猪都会活下来。
//
// - 重复这一过程，直到时间用完。
//
// 给你桶的数目 buckets ，minutesToDie 和 minutesToTest ，返回 在规定时间内判断哪个桶有毒所需的 最小 猪数 。
//
// 示例 1：
//
// 输入：buckets = 1000, minutesToDie = 15, minutesToTest = 60
// 输出：5
//
// 示例 2：
//
// 输入：buckets = 4, minutesToDie = 15, minutesToTest = 15
// 输出：2
//
// 示例 3：
//
// 输入：buckets = 4, minutesToDie = 15, minutesToTest = 30
// 输出：2
//
// 提示：
//
// - 1 <= buckets <= 1000
//
// - 1 <= minutesToDie <= minutesToTest <= 100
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