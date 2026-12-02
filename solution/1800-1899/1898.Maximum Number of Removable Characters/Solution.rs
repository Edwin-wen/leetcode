// ============================================================================
// 1898. 可移除字符的最大数目 - 方法一：二分答案 + 双指针子序列检验
//
// 【算法思路】
// 移除的字符越多，p 越难保持为 s 的子序列，因此合法的 k 具有单调性，可在 [0, removable.length] 范围内二分查找最大可行 k。
// 检验函数 check(k) 将 removable 前 k 个下标标记为已删除，然后用双指针 i、j 扫描 s 与 p，跳过已标记下标，判断能否匹配完整个 p。
//
// 【图示推演】
// 示例: s = 「abcacb」, p = 「ab」, removable = [3, 1, 0], [l=0, r=3]
// mid=2: 移除下标 3,1 得 「a_c_cb」, 双指针匹配 「ab」 成功 -> l=2, [2,3]
// mid=3: 移除下标 3,1,0 得 「__c_cb」, 无法匹配 'a' -> r=2, 结束返回 2
//
// 【复杂度分析】
// - 时间复杂度：O((|s| + |p|) * log |removable|)，每次二分检验线性扫描字符串。
// - 空间复杂度：O(|s|)，用于标记已移除字符的布尔数组。
// ============================================================================

impl Solution {
    pub fn maximum_removals(s: String, p: String, removable: Vec<i32>) -> i32 {
        let m = s.len();
        let n = p.len();
        let s: Vec<char> = s.chars().collect();
        let p: Vec<char> = p.chars().collect();
        let mut l = 0;
        let mut r = removable.len();

        let check = |k: usize| -> bool {
            let mut rem = vec![false; m];
            for i in 0..k {
                // 标记 removable 前 k 个下标为已移除
                rem[removable[i] as usize] = true;
            }
            let mut i = 0;
            let mut j = 0;
            while i < m && j < n {
                // 双指针忽略已移除位置检验子序列匹配
                if !rem[i] && s[i] == p[j] {
                    j += 1;
                }
                i += 1;
            }
            j == n
        };

        while l < r {
            // 取上中位数二分查找最大可移除数量
            let mid = (l + r + 1) / 2;
            if check(mid) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }

        l as i32
    }
}
