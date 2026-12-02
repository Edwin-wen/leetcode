// ============================================================================
// 2191. 将杂乱无章的数字排序 - 方法一：自定义排序
// 【算法思路】
// 按规则将每个原数 x 逐位替换得到映射值 y（注意 x == 0 时直接返回 mapping[0]，避免循环不执行）。从低位向高位遍历时用十进制位权 k 累加 y = k * mapping[x % 10] + y。
// 由于映射值相同时需保持原数组中的相对顺序，将每个元素表示为二元组 (映射值 y, 原下标 i) 存入数组 arr，按字典序升序排序后再按原下标 i 还原原数组元素即可。
// 【图示推演】
// 以 mapping = [8,9,4,0,2,1,3,5,7,6], nums = [991, 338, 38] 为例：
// f(991) = 669 -> (669, 0)
// f(338) = 007 = 7 -> (7, 1)
// f(38)  = 07  = 7 -> (7, 2)
// 排序 arr：[(7, 1), (7, 2), (669, 0)] -> 还原原值：[338, 38, 991]
// 【复杂度分析】
// 时间复杂度：O(n * (log n + log U))，其中 n 为 nums 长度，U 为元素最大值。
// 空间复杂度：O(n)，用于存储二元组数组 arr。
// ============================================================================

impl Solution {
    pub fn sort_jumbled(mapping: Vec<i32>, nums: Vec<i32>) -> Vec<i32> {
        let f = |x: i32| -> i32 {
            // 特判 0，直接返回 mapping[0]
            if x == 0 {
                return mapping[0];
            }
            let mut y = 0;
            let mut k = 1;
            let mut num = x;
            // 逐位映射十进制数字并按位权 k 累加
            while num != 0 {
                let v = mapping[(num % 10) as usize];
                y = k * v + y;
                k *= 10;
                num /= 10;
            }
            y
        };

        let n = nums.len();
        let mut arr: Vec<(i32, usize)> = Vec::with_capacity(n);
        for i in 0..n {
            // 构造 (映射值, 原下标) 元组用于稳定排序
            arr.push((f(nums[i]), i));
        }
        // 排序后按原下标还原结果数组
        arr.sort();

        let mut ans: Vec<i32> = Vec::with_capacity(n);
        for (_, i) in arr {
            ans.push(nums[i]);
        }
        ans
    }
}
