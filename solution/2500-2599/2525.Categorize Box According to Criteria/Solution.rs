// ============================================================================
// 2525. 根据规则将箱子分类 - 方法一：位编码查表模拟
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

impl Solution {
    pub fn categorize_box(length: i32, width: i32, height: i32, mass: i32) -> String {
        // 使用 i64 计算体积防止 32 位整型溢出
        let v = (length as i64) * (width as i64) * (height as i64);
        let mut i = 0;

        if length >= 10000 || width >= 10000 || height >= 10000 || v >= 1000000000 {
            // 满足 Bulky 条件则将最低位置 1
            i |= 1;
        }

        if mass >= 100 {
            // 满足 Heavy 条件则将次低位置 1
            i |= 2;
        }

        let d = vec!["Neither", "Bulky", "Heavy", "Both"];
        d[i].to_string()
    }
}
