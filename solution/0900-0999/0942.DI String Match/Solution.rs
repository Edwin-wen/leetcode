// ============================================================================
// 942. 增减字符串匹配 - 方法一：贪心
// 【算法思路】
// 维护当前剩余可用数字的最小值 low = 0 和最大值 high = n，从左到右遍历字符串 s。
// 若当前字符为 「I」，填入当前最小值 low 并令 low 自增，可保证它严格小于后续任意剩余数字；若为 「D」，填入当前最大值 high 并令 high 自减，可保证它严格大于后续任意剩余数字。遍历结束后 low == high，将最后剩下的数字填入末尾即可。
// 【图示推演】
// 例：s = 「IDID」，初始 low = 0，high = 4
// i=0 「I」 -> 取 low=0，ans=[0]，low=1
// i=1 「D」 -> 取 high=4，ans=[0,4]，high=3
// i=2 「I」 -> 取 low=1，ans=[0,4,1]，low=2
// i=3 「D」 -> 取 high=3，ans=[0,4,1,3]，high=2
// 末尾补上 low=2 -> ans=[0,4,1,3,2]。
// 【复杂度分析】
// 时间复杂度：O(n)，只需遍历字符串一次。空间复杂度：O(1)（不计返回值数组）。
// ============================================================================

impl Solution {
    pub fn di_string_match(s: String) -> Vec<i32> {
        // 初始化剩余区间的最小值 low 与最大值 high
        let mut low = 0;
        let mut high = s.len() as i32;
        let mut ans = Vec::with_capacity(s.len() + 1);

        for c in s.chars() {
            if c == 'I' {
                // 遇到 「I」 填入当前最小值并递增 low
                ans.push(low);
                low += 1;
            } else {
                // 遇到 「D」 填入当前最大值并递减 high
                ans.push(high);
                high -= 1;
            }
        }

        // 推入最后剩余的唯一数字
        ans.push(low);
        ans
    }
}
