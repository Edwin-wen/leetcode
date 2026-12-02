// ============================================================================
// 2515. 到目标字符串的最短距离 - 方法一：一次遍历
// 【算法思路】
// 在长度为 n 的环形数组中，从 startIndex 走到下标 i 有两个方向：直接走距离为 t = |i - startIndex|，绕过数组边界走距离为 n - t，因此两者的环形最短距离为 min(t, n - t)。
// 初始化 ans = n，一次遍历数组 words，每当遇到 words[i] == target 时，用 min(t, n - t) 更新 ans；遍历结束后若 ans 仍为 n，说明不存在 target，返回 -1。
// 【图示推演】
// 以 words = [「hello」,「i」,「am」,「leetcode」,「hello」], target = 「hello」, startIndex = 1 为例（n = 5）：
//   i=0: 匹配「hello」，t=|0-1|=1，n-t=4 -> min(1, 4)=1 -> ans=1
//   i=4: 匹配「hello」，t=|4-1|=3，n-t=2 -> min(3, 2)=2 -> ans=min(1, 2)=1
//   遍历结束，返回 ans = 1。
// 【复杂度分析】
// 时间复杂度：O(n * L)，n 为数组长度，L 为字符串平均长度；空间复杂度：O(1)。
// ============================================================================

impl Solution {
    pub fn closest_target(words: Vec<String>, target: String, start_index: i32) -> i32 {
        let n = words.len() as i32;
        let mut ans = n;
        for (i, w) in words.iter().enumerate() {
            if w == &target {
                // 计算下标 i 与起点的直线距离 t
                let t = (i as i32 - start_index).abs();
                // 取直线距离 t 与绕环距离 n - t 中的最小值更新答案
                ans = ans.min(t.min(n - t));
            }
        }
        // 若 ans 未被更新，说明数组中不存在 target，返回 -1
        if ans == n {
            -1
        } else {
            ans
        }
    }
}
