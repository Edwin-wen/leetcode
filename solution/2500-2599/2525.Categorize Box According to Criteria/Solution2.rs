// ============================================================================
// 2525. 根据规则将箱子分类 - 方法二：直接条件分支判断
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
// 先用 64 位整数计算体积 v，得到两个布尔标志 bulky 和 heavy。
// 按照「同时满足 -> Both、仅 bulky -> Bulky、仅 heavy -> Heavy、均不满足 -> Neither」的顺序直接分支返回，逻辑直观清晰。
// 【图示推演】
// 以 length=200, width=50, height=800, mass=50 为例：
//   v = 8,000,000 < 10^9 -> bulky = false
//   mass = 50 < 100      -> heavy = false
//   依次不满足前三个分支 -> 返回 「Neither」。
// 【复杂度分析】
// 时间复杂度：O(1)；空间复杂度：O(1)。
// ============================================================================

impl Solution {
    pub fn categorize_box(length: i32, width: i32, height: i32, mass: i32) -> String {
        let v = length * width * height;
        // 判断任一维度或 64 位体积是否达到 Bulky 阈值
        let bulky = length >= 10000
            || width >= 10000
            || height >= 10000
            || (length as i64) * (width as i64) * (height as i64) >= 1000000000;

        // 判断质量是否达到 Heavy 阈值
        let heavy = mass >= 100;

        // 优先判断是否同时满足 Bulky 和 Heavy
        if bulky && heavy {
            return "Both".to_string();
        }
        if bulky {
            return "Bulky".to_string();
        }
        if heavy {
            return "Heavy".to_string();
        }

        "Neither".to_string()
    }
}
