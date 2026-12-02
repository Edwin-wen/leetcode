// ============================================================================
// 496. 下一个更大元素 I - 方法一：单调栈 + 哈希表
//
// 【算法思路】
// nums1 是 nums2 的子集且元素互不相同，先从右向左遍历 nums2，维护一个从栈顶到栈底严格递增的单调栈 stk。
// 对于当前元素 x，弹出栈中所有小于 x 的元素后，若栈非空则栈顶即为 x 右侧首个更大元素，存入哈希表 d；随后将 x 压栈，最后遍历 nums1 查表作答。
//
// 【图示推演】
// 以 nums2 = [1, 3, 4, 2] 从右向左扫描：
// x=2：栈空 -> d[2]=-1，入栈 [2]
// x=4：弹出 2，栈空 -> d[4]=-1，入栈 [4]
// x=3：栈顶 4 > 3 -> d[3]=4，入栈 [4, 3]
// x=1：栈顶 3 > 1 -> d[1]=3，入栈 [4, 3, 1] -> 按 nums1=[4,1,2] 查表得 [-1,3,-1]
//
// 【复杂度分析】
// 时间复杂度 O(m + n)，空间复杂度 O(n)，其中 m 和 n 分别为 nums1 和 nums2 的长度。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn next_greater_element(nums1: Vec<i32>, nums2: Vec<i32>) -> Vec<i32> {
        let mut stk = Vec::new();
        let mut d = HashMap::new();
        for &x in nums2.iter().rev() {
            // 不断弹出不大于当前元素 x 的栈顶（数组元素互异），维持单调栈
            while let Some(&top) = stk.last() {
                if top <= x {
                    stk.pop();
                } else {
                    break;
                }
            }
            // 若栈顶仍有元素，则将其作为 x 的下一个更大元素记录
            if let Some(&top) = stk.last() {
                d.insert(x, top);
            }
            stk.push(x);
        }

        // 遍历 nums1 并从哈希表取出对应结果，缺省为 -1
        nums1
            .into_iter()
            .map(|x| *d.get(&x).unwrap_or(&-1))
            .collect()
    }
}
