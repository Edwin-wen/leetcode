// ============================================================================
// 1640. 能否连接形成数组 - 方法二：哈希表
// 【算法思路】
// 由于 pieces 中所有元素互不相同，可先用哈希表建立「子数组首元素 -> 子数组（或其下标）」的映射，将查找时间从 O(n) 降为 O(1)。
// 用指针 i 扫描 arr，若 arr[i] 不在哈希表中直接返回 false；否则取出对应子数组逐位比对，全部匹配成功则返回 true。
// 【图示推演】
// arr = [91, 4, 64, 78], pieces = [[78], [4, 64], [91]]
// 哈希表 d = {78: [78], 4: [4, 64], 91: [91]}
// i=0: d[91]=[91] 匹配 -> i=1
// i=1: d[4]=[4,64] 匹配 -> i=3
// i=3: d[78]=[78] 匹配 -> i=4 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为 arr 的长度。
// 空间复杂度：O(n)，用于存储哈希表。
// ============================================================================

use std::collections::HashMap;
impl Solution {
    pub fn can_form_array(arr: Vec<i32>, pieces: Vec<Vec<i32>>) -> bool {
        let n = arr.len();
        // 建立子数组首元素到其在 pieces 中下标的哈希映射
        let mut map = HashMap::new();
        for (i, v) in pieces.iter().enumerate() {
            map.insert(v[0], i);
        }
        let mut i = 0;
        while i < n {
            // 通过哈希表 O(1) 查找以 arr[i] 开头的子数组
            match map.get(&arr[i]) {
                None => {
                    return false;
                }
                Some(&j) => {
                    for &item in pieces[j].iter() {
                        // 逐位校验子数组元素是否与 arr 连续一致
                        if item != arr[i] {
                            return false;
                        }
                        i += 1;
                    }
                }
            }
        }
        true
    }
}
