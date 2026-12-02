// ============================================================================
// 228. 汇总区间 - 方法一：双指针
//
// 【算法思路】
// 由于数组严格升序且无重复元素，任意连续整数段在数组中必定表现为相邻元素差值恒为 1 的最长子数组。
// 使用双指针 i 和 j 分别标记当前连续区间的左、右端点：每次固定左端点 i，令 j 从 i 出发只要满足 j+1 < n 且 nums[j+1] == nums[j] + 1 就不断右移；跳出循环后根据 i == j 与否格式化为 「a」 或 「a->b」，再令 i = j + 1 开启下一段。
//
// 【图示推演】
// 以 nums = [0, 1, 2, 4, 5, 7] 为例：
//   i=0: j 推进 0->1->2 (nums[3]=4 != 2+1 停止) => 输出 「0->2」，下一轮 i=3
//   i=3: j 推进 3->4    (nums[5]=7 != 5+1 停止) => 输出 「4->5」，下一轮 i=5
//   i=5: j=5 (已达末尾)                         => 输出 「7」，   下一轮 i=6 结束
//   结果列表：[「0->2」, 「4->5」, 「7」]。
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组长度，每个元素仅被双指针访问一次。
// 空间复杂度：O(1)，除返回结果外仅使用常数个指针变量。
//
// 【语言实现说明】
// Rust 版本维护当前连续段的起始值 start 与上一个值 prev，遇到断层时输出区间，并在循环结束后补全最后一段。
// ============================================================================

impl Solution {
    #[allow(dead_code)]
    pub fn summary_ranges(nums: Vec<i32>) -> Vec<String> {
        if nums.is_empty() {
            return vec![];
        }

        let mut ret = Vec::new();
        let mut start = nums[0];
        let mut prev = nums[0];
        let mut current = 0;
        let n = nums.len();

        for i in 1..n {
            current = nums[i];
            // 当前元素与 prev 不连续时，先结算上一段 [start, prev] 再开启新段
            if current != prev + 1 {
                if start == prev {
                    ret.push(start.to_string());
                } else {
                    ret.push(start.to_string() + "->" + &prev.to_string());
                }
                start = current;
                prev = current;
            } else {
                // 仍保持连续递增，仅将右端点值 prev 推进到 current
                prev = current;
            }
        }

        // 循环结束后补上最后一段尚未写入结果的连续区间
        if start == prev {
            ret.push(start.to_string());
        } else {
            ret.push(start.to_string() + "->" + &prev.to_string());
        }

        ret
    }
}
