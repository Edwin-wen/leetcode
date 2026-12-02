// ============================================================================
// 1441. 用栈操作构建数组 - 方法一：模拟
// 【算法思路】
// 整数流严格按 1, 2, ..., n 递增，且 target 也严格递增。用 cur 表示下一个从流中读入的整数（初始为 1）。
// 遍历 target 中的每个目标值 x：对所有满足 cur < x 的缺失数字，必须先 Push 再 Pop；遇到 cur == x 时只需 Push 保留，然后 cur 加 1。
// 【图示推演】
// target = [1, 3], n = 3, 初始 cur = 1
// x = 1: cur == 1 -> Push 1, cur = 2
// x = 3: cur = 2 < 3 -> Push 2, Pop 2, cur = 3
//        cur == 3 -> Push 3, cur = 4 -> 结束，返回 [「Push」,「Push」,「Pop」,「Push」]
// 【复杂度分析】
// 时间复杂度 O(target[-1]) <= O(n)，空间复杂度 O(1)（不计返回值空间）。
// ============================================================================

impl Solution {
    pub fn build_array(target: Vec<i32>, n: i32) -> Vec<String> {
        let mut ans = Vec::new();
        let mut cur = 1;
        for &x in &target {
            // 对小于目标值 x 的流数字执行 Push 与 Pop
            while cur < x {
                ans.push("Push".to_string());
                ans.push("Pop".to_string());
                cur += 1;
            }
            // 目标数字 x 执行 Push 保留
            ans.push("Push".to_string());
            // 流指针 cur 递增
            cur += 1;
        }
        ans
    }
}
