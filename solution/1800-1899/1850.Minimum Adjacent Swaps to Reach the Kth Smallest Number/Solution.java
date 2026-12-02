// clang-format off
// ============================================================================
// 1850. 邻位交换的最小次数 - 方法一：求 k 次下一个排列 + 逆序对计数
//
// 【算法思路】
// 1. 对原字符串 num 连续执行 k 次「下一个字典序排列（next_permutation）」，得到第 k 个最小妙数 s。
// 2. 记录原串 num 中每个数字 0~9 出现的下标列表 d；随后遍历目标串 s，对相同数字按出现顺序贪心分配原串中对应的下标，得到目标位置映射数组 arr。
// 3. 将原串通过相邻交换变为目标串 s 的最少交换次数，等价于映射数组 arr 的逆序对总数（双重循环统计 arr[j] > arr[i] 且 j < i 的对数）。
//
// 【图示推演】
// 以 num = 「11112」, k = 4 为例：
//   4 次 next_permutation 后 s = 「21111」
//   原串下标：d[1] = [0, 1, 2, 3], d[2] = [4]
//   贪心映射 s -> arr = [4, 0, 1, 2, 3]
//   逆序对：(4,0), (4,1), (4,2), (4,3) 共 4 对 -> 返回 4
//
// 【复杂度分析】
// - 时间复杂度：O(n * (k + n))，求 k 次下一个排列需 O(nk)，双重循环统计逆序对需 O(n^2)。
// - 空间复杂度：O(n)，存储目标串 s、下标列表 d 与映射数组 arr。
// ============================================================================
// clang-format on

class Solution {
    public int getMinSwaps(String num, int k) {
        char[] s = num.toCharArray();
        for (int i = 0; i < k; ++i) {
            // 连续求 k 次下一个排列得到第 k 个妙数
            nextPermutation(s);
        }
        List<Integer>[] d = new List[10];
        Arrays.setAll(d, i -> new ArrayList<>());
        int n = s.length;
        for (int i = 0; i < n; ++i) {
            // 记录原串各数字的出现位置列表
            d[num.charAt(i) - '0'].add(i);
        }
        int[] idx = new int[10];
        int[] arr = new int[n];
        for (int i = 0; i < n; ++i) {
            // 按出现顺序贪心构造目标下标映射数组 arr
            arr[i] = d[s[i] - '0'].get(idx[s[i] - '0']++);
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < i; ++j) {
                // 双重循环统计逆序对数作为最少交换次数
                if (arr[j] > arr[i]) {
                    ++ans;
                }
            }
        }
        return ans;
    }

    private boolean nextPermutation(char[] nums) {
        int n = nums.length;
        int i = n - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            --i;
        }
        if (i < 0) {
            return false;
        }
        int j = n - 1;
        while (j >= 0 && nums[i] >= nums[j]) {
            --j;
        }
        swap(nums, i++, j);
        for (j = n - 1; i < j; ++i, --j) {
            swap(nums, i, j);
        }
        return true;
    }

    private void swap(char[] nums, int i, int j) {
        char t = nums[i];
        nums[i] = nums[j];
        nums[j] = t;
    }
}