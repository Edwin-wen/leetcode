// clang-format off
// ============================================================================
// 2525. 根据规则将箱子分类 - 方法一：位编码查表模拟
// 【题目描述】
// 给你四个整数 length ，width ，height 和 mass ，分别表示一个箱子的三个维度和质量，请你返回一个表示箱子 类别 的字符串。
//
// - 如果满足以下条件，那么箱子是 "Bulky" 的：
//
// - 箱子 至少有一个 维度大于等于 10^4 。
//
// - 或者箱子的 体积 大于等于 10^9 。
//
// - 如果箱子的质量大于等于 100 ，那么箱子是 "Heavy" 的。
//
// - 如果箱子同时是 "Bulky" 和 "Heavy" ，那么返回类别为 "Both" 。
//
// - 如果箱子既不是 "Bulky" ，也不是 "Heavy" ，那么返回类别为 "Neither" 。
//
// - 如果箱子是 "Bulky" 但不是 "Heavy" ，那么返回类别为 "Bulky" 。
//
// - 如果箱子是 "Heavy" 但不是 "Bulky" ，那么返回类别为 "Heavy" 。
//
// 注意，箱子的体积等于箱子的长度、宽度和高度的乘积。
//
// 示例 1：
//
// 输入：length = 1000, width = 35, height = 700, mass = 300
// 输出："Heavy"
// 解释：
// 箱子没有任何维度大于等于 10^4 。
// 体积为 24500000 <= 10^9 。所以不能归类为 "Bulky" 。
// 但是质量 >= 100 ，所以箱子是 "Heavy" 的。
// 由于箱子不是 "Bulky" 但是是 "Heavy" ，所以我们返回 "Heavy" 。
//
// 示例 2：
//
// 输入：length = 200, width = 50, height = 800, mass = 50
// 输出："Neither"
// 解释：
// 箱子没有任何维度大于等于 10^4 。
// 体积为 8 * 10^6 <= 10^9 。所以不能归类为 "Bulky" 。
// 质量小于 100 ，所以不能归类为 "Heavy" 。
// 由于不属于上述两者任何一类，所以我们返回 "Neither" 。
//
// 提示：
//
// - 1 <= length, width, height <= 10^5
//
// - 1 <= mass <= 10^3
//
// 【算法思路】
// 计算箱子体积 v = length * width * height（注意使用 64 位整数防止溢出），分别判断箱子是否满足 Bulky（任一维度 >= 10^4 或体积 >= 10^9）和 Heavy（质量 >= 100）。
// 将两个布尔结果编码为一个 2 位二进制索引 i = (heavy << 1) | bulky，直接映射到表 [「Neither」, 「Bulky」, 「Heavy」, 「Both」] 返回，避免多层条件分支。
// 【图示推演】
// 以 length=1000, width=35, height=700, mass=300 为例：
//   v = 24,500,000 < 10^9 且各维度 < 10^4 -> bulky = 0
//   mass = 300 >= 100                     -> heavy = 1
//   索引 i = (1 << 1) | 0 = 2 -> d[2] = 「Heavy」。
// 【复杂度分析】
// 时间复杂度：O(1)；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    string categorizeBox(int length, int width, int height, int mass) {
        // 使用 long 计算体积防止 32 位整型溢出
        long v = (long) length * width * height;
        int bulky = length >= 10000 || width >= 10000 || height >= 10000 || v >= 1000000000 ? 1 : 0;
        int heavy = mass >= 100 ? 1 : 0;
        string d[4] = {"Neither", "Bulky", "Heavy", "Both"};
        // 将 heavy 与 bulky 组合为 0..3 的下标查表返回
        int i = heavy << 1 | bulky;
        return d[i];
    }
};