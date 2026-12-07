// ============================================================================
// 84. 柱状图中最大的矩形：单调栈
//
// 【题目描述】
// 给定 n 个非负整数，用来表示柱状图中各个柱子的高度。每个柱子彼此相邻，且宽度为 1 。
//
// 求在该柱状图中，能够勾勒出来的矩形的最大面积。
//
// 示例 1:
//
// [图示见题面]
//
// 输入：heights = [2,1,5,6,2,3]
// 输出：10
// 解释：最大的矩形为图中红色区域，面积为 10
//
// 示例 2：
//
// [图示见题面]
//
// 输入： heights = [2,4]
// 输出： 4
//
// 提示：
//
// - 1
//
// - 0
//
// 【算法思路】
// 枚举每根柱子 heights[i] 作为矩形的最低高度，矩形能向左右扩展的最大宽度由两侧「第一个严格矮于 heights[i]」的下标 left[i] 和 right[i] 决定，面积为 heights[i] * (right[i] - left[i] - 1)。
// 维护一个栈内高度单调递增的下标栈：遍历到柱子 i 时，不断弹出栈顶高度 >= heights[i] 的柱子，这些被弹出柱子的右侧首个更矮边界即为 i；弹出结束后，新的栈顶即为 i 左侧首个更矮边界。
//
// 【图示推演】
// 示例：heights = [2, 1, 5, 6, 2, 3]
// i=0(h=2): 栈空 -> left[0]=-1, 入栈 [0]
// i=1(h=1): 弹出 0 -> right[0]=1; 栈空 -> left[1]=-1, 入栈 [1]
// i=2(h=5): 5>1 -> left[2]=1, 入栈 [1,2]
// i=3(h=6): 6>5 -> left[3]=2, 入栈 [1,2,3]
// i=4(h=2): 弹出 3(right[3]=4), 弹出 2(right[2]=4); 栈顶1 -> left[4]=1, 入栈 [1,4]
// i=5(h=3): 3>2 -> left[5]=4, 入栈 [1,4,5]，未弹出元素 right 默认为 n=6
// 最大面积出现在 i=2(h=5, left=1, right=4): 5 * (4 - 1 - 1) = 10
//
// 【复杂度分析】
// 时间复杂度：O(n)，每根柱子最多入栈和出栈各一次；空间复杂度：O(n)。
//
// 【语言实现说明】
// Rust 版本分两趟独立使用单调栈：第一趟从左到右求解每根柱子的左边界 left[i]，清空栈后第二趟从右到左求解右边界 right[i]，最后再枚举计算面积。
// ============================================================================

impl Solution {
    #[allow(dead_code)]
    pub fn largest_rectangle_area(heights: Vec<i32>) -> i32 {
        let n = heights.len();
        let mut left = vec![-1; n];
        let mut right = vec![-1; n];
        let mut stack: Vec<(usize, i32)> = Vec::new();
        let mut ret = -1;

        // Build left vector
        // 第一趟正序扫描，利用单调递增栈求每根柱子左侧首个更矮下标
        for (i, h) in heights.iter().enumerate() {
            // 弹出不低于当前高度 *h 的栈顶，保证栈顶严格更矮
            while !stack.is_empty() && stack.last().unwrap().1 >= *h {
                stack.pop();
            }
            if stack.is_empty() {
                left[i] = -1;
            } else {
                left[i] = stack.last().unwrap().0 as i32;
            }
            stack.push((i, *h));
        }

        stack.clear();

        // Build right vector
        // 第二趟逆序扫描，同理求每根柱子右侧首个更矮下标
        for (i, h) in heights.iter().enumerate().rev() {
            while !stack.is_empty() && stack.last().unwrap().1 >= *h {
                stack.pop();
            }
            if stack.is_empty() {
                right[i] = n as i32;
            } else {
                right[i] = stack.last().unwrap().0 as i32;
            }
            stack.push((i, *h));
        }

        // Calculate the max area
        for (i, h) in heights.iter().enumerate() {
            // 根据已求得的左右开区间边界计算以 *h 为高的矩形面积
            ret = std::cmp::max(ret, (right[i] - left[i] - 1) * *h);
        }

        ret
    }
}
