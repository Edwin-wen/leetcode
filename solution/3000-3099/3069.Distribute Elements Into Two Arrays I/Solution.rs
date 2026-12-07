// ============================================================================
// 3069. 将元素分配到两个数组中 I - 方法一：模拟
//
// 【算法思路】
// 1. 初始化两个数组 arr1 = [nums[0]] 和 arr2 = [nums[1]]。
// 2. 从下标 2 开始遍历 nums，每次比较 arr1 与 arr2 的最后一个元素：若 arr1 末项更大则追加到 arr1，否则追加到 arr2。
// 3. 遍历结束后将 arr2 拼接到 arr1 末尾并返回。
//
// 【图示推演】
// 以 nums = [5, 4, 3, 8] 为例：
// 初始：arr1 = [5], arr2 = [4]
// x = 3：5 > 4 -> 追加到 arr1 -> arr1 = [5, 3], arr2 = [4]
// x = 8：3 < 4 -> 追加到 arr2 -> arr1 = [5, 3], arr2 = [4, 8]
// 拼接 arr1 + arr2 = [5, 3, 4, 8]。
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组 nums 的长度。
// 空间复杂度：O(n)，用于存储 arr1 和 arr2。
// ============================================================================

impl Solution {
    pub fn result_array(nums: Vec<i32>) -> Vec<i32> {
        let n = nums.len();
        // 初始化 arr1 与 arr2，分别放入前两个元素
        let mut arr1 = vec![nums[0]];
        let mut arr2 = vec![nums[1]];
        for k in 2..n {
            // 比较两数组末尾元素决定追加方向
            if arr1[arr1.len() - 1] > arr2[arr2.len() - 1] {
                arr1.push(nums[k]);
            } else {
                arr2.push(nums[k]);
            }
        }
        // 将 arr2 扩展拼接到 arr1 末尾
        arr1.extend(arr2);
        arr1
    }
}
