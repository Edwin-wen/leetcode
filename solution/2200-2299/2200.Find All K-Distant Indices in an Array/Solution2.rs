// ============================================================================
// 2200. 找出数组中的所有 K 近邻下标 - 方法二：预处理 + 二分查找
// 【算法思路】
// 先遍历一遍数组，将所有满足 nums[i] == key 的下标按升序存入数组 idx。
// 再枚举每个下标 i，问题转化为判断有序数组 idx 中是否存在元素落在闭区间 [i - k, i + k] 内：用二分查找求第一个 >= i - k 的下标 l 和最后一个 <= i + k 的下标 r，若 l <= r 则说明区间非空，将 i 加入答案。
// 【图示推演】
// 以 nums = [3, 4, 9, 1, 3, 9, 5], key = 9, k = 1 为例：
// 预处理 idx = [2, 5]
// i=0: 查区间 [-1, 1] -> l=0(idx[0]=2), r=-1 -> l > r，不加入
// i=1: 查区间 [0, 2]  -> l=0, r=0 -> l <= r，加入 1
// 依次判断所有 i，得到 [1, 2, 3, 4, 5, 6]
// 【复杂度分析】
// 时间复杂度：O(n log n)，预处理 O(n)，对每个下标执行两次二分 O(log n)。
// 空间复杂度：O(n)，用于存储所有等于 key 的下标数组 idx。
// ============================================================================

impl Solution {
    pub fn find_k_distant_indices(nums: Vec<i32>, key: i32, k: i32) -> Vec<i32> {
        let n = nums.len();
        let mut idx = Vec::new();
        for i in 0..n {
            // 收集所有值为 key 的升序下标存入 idx
            if nums[i] == key {
                idx.push(i as i32);
            }
        }

        // 手写 lower_bound 二分查找第一个 >= x 的位置
        let search = |x: i32| -> usize {
            let (mut l, mut r) = (0, idx.len());
            while l < r {
                let mid = (l + r) >> 1;
                if idx[mid] >= x {
                    r = mid;
                } else {
                    l = mid + 1;
                }
            }
            l
        };

        let mut ans = Vec::new();
        for i in 0..n {
            let l = search(i as i32 - k);
            let r = search(i as i32 + k + 1) as i32 - 1;
            // 若 [i - k, i + k] 区间内存在下标则加入答案
            if l as i32 <= r {
                ans.push(i as i32);
            }
        }

        ans
    }
}
