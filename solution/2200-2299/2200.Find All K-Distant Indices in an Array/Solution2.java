// clang-format off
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
// clang-format on

class Solution {
    public List<Integer> findKDistantIndices(int[] nums, int key, int k) {
        List<Integer> idx = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            // 预处理收集所有等于 key 的升序下标列表 idx
            if (nums[i] == key) {
                idx.add(i);
            }
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < nums.length; ++i) {
            int l = Collections.binarySearch(idx, i - k);
            int r = Collections.binarySearch(idx, i + k + 1);
            // 将 binarySearch 返回值换算为 [i - k, i + k] 的闭区间边界
            l = l < 0 ? -l - 1 : l;
            r = r < 0 ? -r - 2 : r - 1;
            // 若 l <= r 说明存在满足条件的 key 下标
            if (l <= r) {
                ans.add(i);
            }
        }
        return ans;
    }
}